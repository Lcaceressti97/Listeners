package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import org.json.JSONObject;

import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionResultMsg;

import hn.com.tigo.josm.cbs.driver.common.ResponseParameter;
import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * *  * When an external system invokes this interface, the FeeDeductionJson operation
 * is executed in the CBSInterface_BC_Services.wsdl file. This interface is used to 
 * generate a charge to the subscriber.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version
 * @see
 * @since 10-22-2018 11:19:30 AM 2018
 */
public class FeeDeductionJsonOperation extends AbstractDriver<FeeDeductionResultMsg> {

	/** Attribute that determine request. */
	private final FeeDeductionRequestMsg request;

	/**
	 * Instantiates a new change sub payment mode operation.
	 *
	 * @param request
	 *            the request
	 */
	public FeeDeductionJsonOperation(final FeeDeductionRequestMsg request) {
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
		final ParameterArray parameterArray = new ParameterArray();
		try {
			String resultCode = null, resultDescription = null;
			final String requestStr = crearRequestHttp(request);
			final String result = cbsBc.invoke(requestStr, StandardCharsets.UTF_8);
			final JSONObject jsonResponse = getJsonResponse(result);
			final JSONObject feeDeductionResultMsg = jsonResponse
					.getJSONObject(ResponseParameter.FEEDEDUCTIONRESULTMSG.getValue());

			if (feeDeductionResultMsg.has(ResponseParameter.RESULTHEADER.getValue())) {
				final JSONObject resultHeader = feeDeductionResultMsg
						.getJSONObject(ResponseParameter.RESULTHEADER.getValue());
				resultCode = resultHeader.get(ResponseParameter.RESULTCODE.getValue()).toString();
				resultDescription = resultHeader.getString(ResponseParameter.RESULTDESC.getValue());
			} else {
				resultCode = CbsDriverConstants.ERROR_CODE_NO_DATA_FOUNT;
				resultDescription = CbsDriverConstants.ERROR_MESSAGE_NO_VALID;
			}

			if (feeDeductionResultMsg.has("FeeDeductionResult")) {
				final String feeDeductionResult = feeDeductionResultMsg.get("FeeDeductionResult").toString();
				parameterArray.getParameter()
						.add(buildNewParameter(CbsDriverConstants.PARAM_JSON_RESPONSE, feeDeductionResult));
			}
			
			responseDriver = createDriverToAdapterResponse(resultCode, resultDescription, parameterArray);

		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, CbsDriverConstants.ERROR_MESSAGE);
		}

		return validateResponse(responseDriver);
	}

}
