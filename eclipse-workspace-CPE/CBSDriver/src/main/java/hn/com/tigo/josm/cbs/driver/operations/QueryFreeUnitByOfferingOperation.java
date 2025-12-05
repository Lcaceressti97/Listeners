package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequestMsg;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitResult.FreeUnitItem;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the QueryFreeUnit operation
 * is executed in the CBSInterface_BB_Services.wsdl file. This interface is used
 * for customer,subscriber or subscriber group’s current free resources.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:39:19 AM 2018
 */
public class QueryFreeUnitByOfferingOperation extends AbstractDriver<QueryFreeUnitResultMsg> {

	/** Attribute that determine request. */
	private final QueryFreeUnitRequestMsg request;

	/** Attribute that determine offeringId. */
	private final String offeringId;

	/** Attribute that determine purchaseSeq. */
	private final String purchaseSeq;

	/**
	 * Instantiates a new query free unit by offering operation.
	 *
	 * @param request
	 *            the request
	 * @param offeringId
	 *            the offering id
	 * @param purchaseSeq
	 *            the purchase seq
	 */
	public QueryFreeUnitByOfferingOperation(final QueryFreeUnitRequestMsg request, final String offeringId,
			final String purchaseSeq) {
		this.request = request;
		this.offeringId = offeringId;
		this.purchaseSeq = purchaseSeq;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		TaskResponseType responseDriver = new TaskResponseType();

		try {
			final ParameterArray parameterArray = new ParameterArray();
			final String requestStr = crearRequestHttp(request);
			final String result = cbsBb.invoke(requestStr, StandardCharsets.UTF_8);
			final QueryFreeUnitResultMsg responseService = this.getResult(result, QueryFreeUnitResultMsg.class);
			boolean founded = false;

			if (responseService != null && responseService.getQueryFreeUnitResult() != null
					&& responseService.getQueryFreeUnitResult().getFreeUnitItem() != null) {
				FreeUnitItem: for (FreeUnitItem item : responseService.getQueryFreeUnitResult().getFreeUnitItem()) {
					for (FreeUnitItemDetail detail : item.getFreeUnitItemDetail()) {
						final FreeUnitOrigin freeUnitOrigin = detail.getFreeUnitOrigin();
						if (freeUnitOrigin != null && freeUnitOrigin.getOfferingKey() != null
								&& offeringId
										.equals(freeUnitOrigin.getOfferingKey().getOfferingID().getValue().toString())
								&& purchaseSeq.equals(detail.getFreeUnitOrigin().getOfferingKey().getPurchaseSeq())) {
							parameterArray.getParameter().add(buildNewParameter(
									concatParam(CbsDriverConstants.FREE_UNIT_TYPE_PARAM), item.getFreeUnitType()));
							parameterArray.getParameter()
									.add(buildNewParameter(concatParam(CbsDriverConstants.FREE_UNIT_INSTANCE_ID_PARAM),
											String.valueOf(detail.getFreeUnitInstanceID())));
							parameterArray.getParameter()
									.add(buildNewParameter(
											concatParam(CbsDriverConstants.FREE_UNIT_EFFECTIVE_TIME_PARAM),
											detail.getEffectiveTime()));
							parameterArray.getParameter()
									.add(buildNewParameter(concatParam(CbsDriverConstants.FREE_UNIT_EXPIRE_TIME_PARAM),
											detail.getExpireTime()));
							founded = true;
							responseDriver = createDriverToAdapterResponse(
									responseService.getResultHeader().getResultCode(),
									responseService.getResultHeader().getResultDesc(), parameterArray);
							break FreeUnitItem;
						}
					}
				}
			}
			if (!founded) {
				responseDriver = createDriverToAdapterResponse(CbsDriverConstants.ERROR_CODE_NO_DATA_FOUNT,
						CbsDriverConstants.ERROR_MESSAGE_NO_DATA_FOUNT, parameterArray);
			}
		} catch (HttpClientException e) {
			LOGGER.error(CbsDriverConstants.QUERY_FREE_UNIT_OFFERING_METHOD + CbsDriverConstants.ERROR_TOKEN
					+ e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

		validateResponse(responseDriver);
		return responseDriver;
	}

}
