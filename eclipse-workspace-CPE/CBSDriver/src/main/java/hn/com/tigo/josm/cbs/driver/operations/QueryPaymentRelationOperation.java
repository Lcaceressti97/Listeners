package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import org.json.JSONObject;
import com.huawei.bme.cbsinterface.bcservices.QueryPaymentRelationRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.QueryPaymentRelationResultMsg;

import hn.com.tigo.josm.cbs.driver.common.ResponseParameter;
import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

public class QueryPaymentRelationOperation extends AbstractDriver<QueryPaymentRelationResultMsg> {

	private final QueryPaymentRelationRequestMsg request;
	
	public QueryPaymentRelationOperation(final QueryPaymentRelationRequestMsg request) {
		this.request = request;
	}
	
	/* (non-Javadoc)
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
			final JSONObject queryPaymentRelationMsg = jsonResponse
					.getJSONObject(ResponseParameter.QUERYPAYMENTRELATIONRESULTMSG.getValue());
			
			if (queryPaymentRelationMsg.has(ResponseParameter.RESULTHEADER.getValue())) {
				final JSONObject resultHeader = queryPaymentRelationMsg
						.getJSONObject(ResponseParameter.RESULTHEADER.getValue());
				resultCode = resultHeader.get(ResponseParameter.RESULTCODE.getValue()).toString();
				resultDescription = resultHeader.getString(ResponseParameter.RESULTDESC.getValue());
			} else {
				resultCode = CbsDriverConstants.ERROR_CODE_NO_DATA_FOUNT;
				resultDescription = CbsDriverConstants.ERROR_MESSAGE_NO_VALID;
			}
			if (queryPaymentRelationMsg.has("QueryPaymentRelationResult")) {
				final String queryPaymentRelationResult = queryPaymentRelationMsg.get("QueryPaymentRelationResult").toString();
				parameterArray.getParameter()
						.add(buildNewParameter(CbsDriverConstants.PARAM_JSON_RESPONSE, queryPaymentRelationResult));
			}
			
			responseDriver = createDriverToAdapterResponse(resultCode, resultDescription, parameterArray);		
			
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, CbsDriverConstants.ERROR_MESSAGE);
		}

		return validateResponse(responseDriver);
	}

}
