package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;
import java.util.List;

import com.huawei.bme.cbsinterface.bcservices.QueryOfferingRentCycleRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.QueryOfferingRentCycleResult.OfferingRentCycle;
import com.huawei.bme.cbsinterface.bcservices.QueryOfferingRentCycleResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the QueryOfferingRentCycle
 * operation is executed in the CBSInterface_BC_Services.wsdl file. This
 * interface will be used for query a offering rental status.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:39:36 AM 2018
 */
public class QueryOfferingOperation extends AbstractDriver<QueryOfferingRentCycleResultMsg> {

	/** Attribute that determine request. */
	private final QueryOfferingRentCycleRequestMsg request;

	/**
	 * Instantiates a new query offering operation.
	 *
	 * @param request
	 *            the request
	 */
	public QueryOfferingOperation(final QueryOfferingRentCycleRequestMsg request) {
		this.request = request;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		TaskResponseType responseDriver = null;
		final ParameterArray paramArray = new ParameterArray();

		try {
			final String requestStr = crearRequestHttp(request);
			final String result = cbsBc.invoke(requestStr, StandardCharsets.UTF_8);
			final QueryOfferingRentCycleResultMsg responseService = this.getResult(result,
					QueryOfferingRentCycleResultMsg.class);

			if (responseService.getQueryOfferingRentCycleResult() != null) {
				final List<OfferingRentCycle> offeringOwner = responseService.getQueryOfferingRentCycleResult()
						.getOfferingRentCycle();

				for (int i = 0; i < offeringOwner.size(); i++) {
					final OfferingRentCycle offeringRentCycle = offeringOwner.get(i);
					paramArray.getParameter().add(buildNewParameter(CbsDriverConstants.PRIMARY_IDENTITY + "_" + i,
							offeringRentCycle.getOfferingOwner().getSubAccessCode().getPrimaryIdentity()));
					paramArray.getParameter().add(buildNewParameter(CbsDriverConstants.OFFERING_ID_PARAM + "_" + i,
							String.valueOf(offeringRentCycle.getOfferingKey().getOfferingID())));
					paramArray.getParameter().add(buildNewParameter(CbsDriverConstants.PUCHASE_SEQ + "_" + i,
							String.valueOf(offeringRentCycle.getOfferingKey().getPurchaseSeq())));
					if (offeringRentCycle.getOpenDay() != null) {
						paramArray.getParameter().add(buildNewParameter(CbsDriverConstants.OPEN_DAY + "_" + i,
								offeringRentCycle.getOpenDay()));
					}
					if (offeringRentCycle.getEndDay() != null) {
						paramArray.getParameter().add(
								buildNewParameter(CbsDriverConstants.END_DAY + "_" + i, offeringRentCycle.getEndDay()));
					}
					if (offeringRentCycle.getRentAmount() != null) {
						paramArray.getParameter().add(buildNewParameter(CbsDriverConstants.RENT_AMOUNT + "_" + i,
								String.valueOf(offeringRentCycle.getRentAmount())));
					}
					if (offeringRentCycle.getCurrencyID() != null) {
						paramArray.getParameter().add(buildNewParameter(CbsDriverConstants.CURRENCY_ID + "_" + i,
								String.valueOf(offeringRentCycle.getCurrencyID())));
					}
					if (offeringRentCycle.getProcessedCycleNum() != null) {
						paramArray.getParameter()
								.add(buildNewParameter(CbsDriverConstants.PROCESSED_CYCLE_NUM + "_" + i,
										String.valueOf(offeringRentCycle.getProcessedCycleNum())));
					}
					if (offeringRentCycle.getSuccessCycleNum() != null) {
						paramArray.getParameter().add(buildNewParameter(CbsDriverConstants.SUCESS_CYCLE_NUM + "_" + i,
								String.valueOf(offeringRentCycle.getSuccessCycleNum())));
					}
				}
			}

			responseDriver = createDriverToAdapterResponse(responseService.getResultHeader().getResultCode(),
					responseService.getResultHeader().getResultDesc(), paramArray);

		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, CbsDriverConstants.ERROR_MESSAGE);

		}

		validateResponse(responseDriver);
		return responseDriver;
	}

}
