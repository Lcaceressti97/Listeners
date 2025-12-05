package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoResult.Subscriber.SupplementaryOffering;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.core.OrderedOffering;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the QueryCustomerInfo
 * operation is executed in the CBSInterface_BC_Services.wsdl file. This
 * interface will be used for query a customer’s information.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:38:56 AM 2018
 */
public class QueryCustomerInfoByOfferingOperation extends AbstractDriver<QueryCustomerInfoResultMsg> {

	/** Attribute that determine request. */
	private final QueryCustomerInfoRequestMsg request;

	/** Attribute that determine offeringId. */
	private final String offeringId;

	/** Attribute that determine purchaseSeq. */
	private final String purchaseSeq;

	/** Attribute that determine offerings. */
	private final String offerings;

	/**
	 * Instantiates a new query customer info by offering operation.
	 *
	 * @param request
	 *            the request
	 * @param offeringId
	 *            the offering id
	 * @param purchaseSeq
	 *            the purchase seq
	 * @param offerings
	 *            the offerings
	 */
	public QueryCustomerInfoByOfferingOperation(final QueryCustomerInfoRequestMsg request, final String offeringId,
			final String purchaseSeq, final String offerings) {
		this.request = request;
		this.offeringId = offeringId;
		this.purchaseSeq = purchaseSeq;
		this.offerings = offerings;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		TaskResponseType responseDriver = null;

		try {
			final ParameterArray parameterArray = new ParameterArray();
			final String requestStr = crearRequestHttp(request);
			LOGGER.info(requestStr);
			final String result = cbsBc.invoke(requestStr, StandardCharsets.UTF_8);
			final QueryCustomerInfoResultMsg responseService = this.getResult(result, QueryCustomerInfoResultMsg.class);
			final List<OrderedOffering> offers = new ArrayList<OrderedOffering>();

			if (responseService != null && responseService.getQueryCustomerInfoResult() != null
					&& responseService.getQueryCustomerInfoResult().getSubscriber() != null && responseService
							.getQueryCustomerInfoResult().getSubscriber().getSupplementaryOffering() != null) {
				final Map<String, String> offeringsValidos = obtenerOfferingsValidos(offerings);
				for (SupplementaryOffering info : responseService.getQueryCustomerInfoResult().getSubscriber()
						.getSupplementaryOffering()) {
					if (offeringsValidos
							.get(String.valueOf(info.getOfferingKey().getOfferingID().longValue())) != null) {
						// EXISTE EL OFFERING EN LA LISTA DE VALIDOS
						if (!offeringId.equals(String.valueOf(info.getOfferingKey().getOfferingID().longValue()))
								|| !purchaseSeq.equals(info.getOfferingKey().getPurchaseSeq())) {
							// OFFERINGID DISTINTO AL RECIBIDO COMO PARAMETRO
							// DEL METODO Y PURCHASE_SEQ DISTINTO AL RECIBIDO
							// COMO PARAMETRO DEL METODO
							final OrderedOffering orderedOffering = new OrderedOffering();
							orderedOffering
									.setOfferingId(String.valueOf(info.getOfferingKey().getOfferingID().longValue()));
							orderedOffering.setPurchaseSeq(info.getOfferingKey().getPurchaseSeq());
							orderedOffering.setEffectiveTime(info.getEffectiveTime());
							offers.add(orderedOffering);
						}
					}
				}
			}
			responseDriver = validateOffering(parameterArray, responseService, offers);
		} catch (HttpClientException e) {
			LOGGER.error(CbsDriverConstants.QUERY_CUSTOMER_INFO_OFFERING_METHOD + CbsDriverConstants.ERROR_TOKEN
					+ e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}
		validateResponse(responseDriver);
		return responseDriver;
	}

	/**
	 * Validate offering.
	 *
	 * @param parameterArray the parameter array
	 * @param responseService the response service
	 * @param offers the offers
	 * @return the task response type
	 */
	private TaskResponseType validateOffering(final ParameterArray parameterArray,
			final QueryCustomerInfoResultMsg responseService, final List<OrderedOffering> offers) {
		
		TaskResponseType responseDriver;
		if (!offers.isEmpty()) {
			Collections.sort(offers);
			parameterArray.getParameter().add(buildNewParameter(concatParam(CbsDriverConstants.OFFERING_ID_NEXT_PARAM),
					offers.get(0).getOfferingId()));
			parameterArray.getParameter().add(buildNewParameter(concatParam(CbsDriverConstants.PURCHASE_SEQ_NEXT_PARAM),
					offers.get(0).getPurchaseSeq()));
			responseDriver = createDriverToAdapterResponse(responseService.getResultHeader().getResultCode(),
					responseService.getResultHeader().getResultDesc(), parameterArray);
		} else {
			responseDriver = createDriverToAdapterResponse(CbsDriverConstants.ERROR_CODE_NO_DATA_FOUNT,
					CbsDriverConstants.ERROR_MESSAGE_NO_DATA_FOUNT, parameterArray);
		}
		return responseDriver;
	}

}
