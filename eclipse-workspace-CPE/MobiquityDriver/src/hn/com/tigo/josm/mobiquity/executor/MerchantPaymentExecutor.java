package hn.com.tigo.josm.mobiquity.executor;

import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.CODIGO_ERROR;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.ERROR_NO_RESPUESTA;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.LOGGER_MERCHANT_TAG;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_ADAPTER_CODE_OK;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_ADAPTER_MESSAGE_ERROR;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_ADAPTER_MESSAGE_OK;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_CODE;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_CODETYPE;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_CORRELATION_ID;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_DESCRIPTION;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_MESSAGE;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_RESPONSE_STATUS_ERROR;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_STATUS;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_TNXID;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_TRANSACTION_STATUS;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_TRANSACTION_STATUS_ERROR;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_TRANSACTION_STATUS_OK;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.STRING_EMPTY;

import java.nio.charset.StandardCharsets;

import org.apache.log4j.Logger;

import com.tigo.xmlns.mfs.merchantpaymentrequest.v1.schema.MerchantPaymentRequest;
import com.tigo.xmlns.mfs.merchantpaymentresponse.v1.schema.MerchantPaymentResponse;
import com.tigo.xmlns.mfs.merchantpaymentresponse.v1.schema.MerchantPaymentResponse.ResponseBody;
import com.tigo.xmlns.responseheader.v3.GeneralResponseType;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.mobiquity.driver.MerchantPaymentAbstractDriver;

/**
 * Class responsible for executing the MerchantPayment operation invoking the web service.
 *
 * @author Joseph Cooper (kcooper@hngsystems.com)
 * @version 1.0.0
 * @since Sep 8, 2017
 */
public class MerchantPaymentExecutor extends MerchantPaymentAbstractDriver<MerchantPaymentRequest> {
	/** The logger. */
	private static final Logger LOGGER = Logger.getLogger(MerchantPaymentExecutor.class);


	/**
	 * Instantiates a new merchant payment executor.
	 *
	 * @param request the request
	 */
	public MerchantPaymentExecutor(final MerchantPaymentRequest request) {
		super(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.mobiquity.driver.AbstractDriverBase#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		TaskResponseType response = new TaskResponseType();
		ParameterArray arrayParam = new ParameterArray();
		try {
			String requestStr = crearRequestHttp(request);
			String resultStr = httpService.invoke(requestStr, StandardCharsets.UTF_8);
			MerchantPaymentResponse respuesta = getServiceResponse(resultStr);
			String adapterCode = STRING_EMPTY;
			String adapterMessage = STRING_EMPTY;
			String status = STRING_EMPTY;
			if(respuesta.getResponseHeader() == null || respuesta.getResponseHeader().getGeneralResponse()==null){
				//NO HAY UNA RESPUESTA
				throw new Exception(ERROR_NO_RESPUESTA);
			}else{
				//SE ENCONTRARON LOS DATOS DE RESPUESTA
				GeneralResponseType responseHeader = respuesta.getResponseHeader().getGeneralResponse();
				ResponseBody responseBody = respuesta.getResponseBody();
				status = responseHeader.getStatus().getValue();
				String transactionStatus;
				adapterCode = MERCHANT_ADAPTER_CODE_OK;
				if(status.equals(MERCHANT_RESPONSE_STATUS_ERROR)){
					//ERROR
					transactionStatus = MERCHANT_TRANSACTION_STATUS_ERROR;
					adapterMessage = MERCHANT_ADAPTER_MESSAGE_ERROR;
				}else{
					//EXITO
					transactionStatus = MERCHANT_TRANSACTION_STATUS_OK;
					adapterMessage = MERCHANT_ADAPTER_MESSAGE_OK;
				}
				arrayParam.getParameter().add(buildNewParameter(MERCHANT_TRANSACTION_STATUS, transactionStatus));
				if(status != null){
					arrayParam.getParameter().add(buildNewParameter(MERCHANT_STATUS, status));
				}
				if(responseHeader.getCorrelationID() != null){
					arrayParam.getParameter().add(buildNewParameter(MERCHANT_CORRELATION_ID, responseHeader.getCorrelationID().getValue()));
				}
				if(responseHeader.getCode() != null){
					arrayParam.getParameter().add(buildNewParameter(MERCHANT_CODE, responseHeader.getCode().getValue()));
				}
				if(responseHeader.getCodeType() != null){
					arrayParam.getParameter().add(buildNewParameter(MERCHANT_CODETYPE, responseHeader.getCodeType().getValue()));
				}
				if(responseHeader.getDescription() != null){
					arrayParam.getParameter().add(buildNewParameter(MERCHANT_DESCRIPTION, responseHeader.getDescription().getValue()));
				}
				if(responseBody != null){
					if(responseBody.getTxnId() != null){
						arrayParam.getParameter().add(buildNewParameter(MERCHANT_TNXID, responseBody.getTxnId()));
					}
					if(responseBody.getMessage() != null){
						arrayParam.getParameter().add(buildNewParameter(MERCHANT_MESSAGE, responseBody.getMessage()));
					}
				}
				response = createDriverToAdapterResponse(adapterCode, adapterMessage, arrayParam);
			}
		} catch (Exception e) {
			LOGGER.error(LOGGER_MERCHANT_TAG + " Error obteniendo response: " + e.getMessage(), e);
			response.setResponseCode(CODIGO_ERROR);
			String mensaje = e.getMessage();
			if(mensaje == null){
				if(e.getCause()==null || e.getCause().getMessage() == null){
					mensaje = e.toString();
				}else{
					mensaje = e.getCause().getMessage();
				}
			}
			response.setResponseDescription(mensaje);
		}
		if(response.getResponseCode() != 0){
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, response.getResponseDescription(), String.valueOf(response.getResponseCode()), null);
		}
		return response;
	}
}
