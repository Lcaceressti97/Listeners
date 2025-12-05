package hn.com.tigo.josm.orchestrator.adapter.mobiquity.utils;

import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.EMPTY_STRING;
import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.MERCHANT_INSERT_TRANSACTION;
import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.MERCHANT_INSERT_TRANSACTION_ERROR;
import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.getDATASOURCE;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.*;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.apache.log4j.Logger;

import com.tigo.xmlns.mfs.merchantpaymentrequest.v1.schema.MerchantPaymentRequest;

/**
 * The class PaymentTransactionEntity contains the <Usage of this class> for MobiquityAdapter project.
 *
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.0
 * @since 23-sep-2016
 */
public class PaymentTransactionEntity {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(PaymentTransactionEntity.class);

	/** The Constant TAG. */
	private static final String TAG = "MerchantPaymentTask";

	/**
	 * Insert on payment transaction table from database.
	 *
	 * @param response the response object
	 * @param error the error
	 * @param productId the product id on request.
	 * @param request the request object.
	 * @param serviceSession the service session
	 * @param isError true if is an error.
	 */
	public void savePaymentTransactionLog(final TaskResponseType response, final AdapterException error, String productId,
			MerchantPaymentRequest request, ServiceSession serviceSession, boolean isError){
		PaymentTransactionDto dto = fillRequestValues(request, new PaymentTransactionDto());
		boolean insertTransaction = false;
		if(validResponse(response)){
			dto = fillResponseValues(response, dto);
			insertTransaction = true;
		}else if (isError){
			dto.setResponseCode(error.getErrorCode());
			dto.setResponseDescription(error.getMessage());
			insertTransaction = true;
		}
		if(insertTransaction){
			insertPaymentTransactionLog(productId, dto, serviceSession, isError);
		}
	}

	/**
	 * Insert payment transaction log.
	 *
	 * @param productId the product id
	 * @param dto the dto
	 * @param serviceSession the service session
	 * @param isError the is error
	 */
	private void insertPaymentTransactionLog(final String productId, final PaymentTransactionDto dto,
			final ServiceSession serviceSession, final boolean isError){
		SessionBase ssBase = null;
		try{
			ssBase = serviceSession.getSessionDataSource(getDATASOURCE(), null);
			GenericEntity genericEntity = new GenericEntity(ssBase);
			if(isError){
				genericEntity.executeInsertStatement(MERCHANT_INSERT_TRANSACTION_ERROR, dto.getId(), dto.getMerchantId(), dto.getSubscriberId(), productId, dto.getBusinessId(),
						dto.getTerminalId(), dto.getExternalId(), dto.getCorrelationId(), dto.getAmount(), dto.getResponseType(), dto.getResponseCode(),
						dto.getResponseStatus(), dto.getResponseDescription(), dto.getStatus());
			}else{
				genericEntity.executeInsertStatement(MERCHANT_INSERT_TRANSACTION, dto.getId(), dto.getMerchantId(), dto.getSubscriberId(), productId, dto.getBusinessId(),
						dto.getTerminalId(), dto.getExternalId(), dto.getCorrelationId(),dto.getTransactionId(), dto.getAmount(), dto.getResponseType(), 
						dto.getResponseCode(), dto.getResponseStatus(), dto.getResponseMessage(), dto.getResponseDescription(), dto.getStatus());
			}
		}catch(Exception ex){
			LOGGER.error(TAG+" Error on Insert Payment Transaction (exception): "+ex.getMessage(), ex);
		} finally {
			closeSession(ssBase);
		}
	}

	/**
	 * Close session.
	 *
	 * @param ssBase the ss base
	 */
	private void closeSession(SessionBase ssBase){
		if (ssBase != null) {
			try {
				ssBase.close();
			} catch (Exception ex) {
				LOGGER.error(TAG+" Error on closing connection for Error insert Payment Transaction: "+ex.getMessage(), ex);
			}
		}
	}

	/**
	 * Fill request values.
	 *
	 * @param request the request
	 * @param original the original
	 * @return the payment transaction dto
	 */
	private PaymentTransactionDto fillRequestValues(final MerchantPaymentRequest request, PaymentTransactionDto original){
		PaymentTransactionDto dto = original;
		dto.setId(UUID.randomUUID().toString());
		dto.setMerchantId(Long.parseLong(request.getRequestBody().getMerchantMsisdn()));
		dto.setSubscriberId(Long.parseLong(request.getRequestBody().getSubscriberMsisdn()));
		dto.setBusinessId(request.getRequestBody().getBusinessId());
		dto.setTerminalId(request.getRequestBody().getTerminalId());
		dto.setExternalId(request.getRequestBody().getBusinessReference());
		dto.setAmount(request.getRequestBody().getAmount());
		return dto;
	}

	/**
	 * Fill response values.
	 *
	 * @param response the response
	 * @param original the original
	 * @return the payment transaction dto
	 */
	private PaymentTransactionDto fillResponseValues(final TaskResponseType response, PaymentTransactionDto original){
		PaymentTransactionDto dto = original;
		Map<String, String> params = getParametersMap(response.getParameters().getParameter());
		dto.setCorrelationId(params.get(MERCHANT_CORRELATION_ID));
		dto.setTransactionId(params.get(MERCHANT_TNXID));
		dto.setResponseType(params.get(MERCHANT_CODETYPE));
		dto.setResponseCodeStr(params.get(MERCHANT_CODE));
		dto.setResponseCode(obtainCodeFromString(dto.getResponseCodeStr(), DEFAULT_INT));
		dto.setResponseStatus(params.get(MERCHANT_STATUS));
		dto.setResponseMessage(params.get(MERCHANT_MESSAGE));
		dto.setResponseDescription(params.get(MERCHANT_DESCRIPTION));
		dto.setStatusStr(params.get(MERCHANT_TRANSACTION_STATUS));
		dto.setStatus(obtainCodeFromString(dto.getStatusStr(), DEFAULT_INT));

		return dto;
	}

	/**
	 * Valid response.
	 *
	 * @param response the response
	 * @return true, if successful
	 */
	private boolean validResponse(final TaskResponseType response){
		return response != null && response.getParameters() != null && !response.getParameters().getParameter().isEmpty();
	}

	/**
	 * Obtain code from string.
	 *
	 * @param value the value
	 * @param defaultInt the default int
	 * @return the int
	 */
	private int obtainCodeFromString(final String value, final int defaultInt){
		int intCode = defaultInt;
		if(value != null && !EMPTY_STRING.equals(value)){
			intCode = Integer.parseInt(value);
		}
		return intCode;
	}

	/**
	 * Gets the parameters map.
	 *
	 * @param parameters the parameters
	 * @return the parameters map
	 */
	private Map<String, String> getParametersMap(List<ParameterType> parameters) {
		Map<String, String> paramtersMap = new HashMap<String, String>();
		for (ParameterType parameter : parameters) {
			paramtersMap.put(parameter.getName(), parameter.getValue());
		}
		return paramtersMap;
	}
}
