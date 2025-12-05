package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import org.json.JSONObject;

import com.huawei.bme.cbsinterface.bbservices.QueryUnbilledAmountRequestMsg;
import com.huawei.bme.cbsinterface.bbservices.QueryUnbilledAmountResultMsg;

import hn.com.tigo.josm.cbs.driver.common.ResponseParameter;
import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the QueryUnbilledAmount
 * operation is executed in the CBSInterface_BB_Services.wsdl file. This
 * interface is used for query the unbilled amount.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:39:50 AM 2018
 */
public class QueryUnbilledAmountOperation extends AbstractDriver<QueryUnbilledAmountResultMsg> {

	/** Attribute that determine request. */
	private final QueryUnbilledAmountRequestMsg request;

	/**
	 * Instantiates a new query unbilled amount operation.
	 *
	 * @param request
	 *            the request
	 */
	public QueryUnbilledAmountOperation(final QueryUnbilledAmountRequestMsg request) {
		this.request = request;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		TaskResponseType response = null;
		final ParameterArray parameterArray = new ParameterArray();

		try {
			String resultCode = null, resultDescription = null, version = null;
			final String requestStr = this.crearRequestHttp(request);
			final String result = cbsBb.invoke(requestStr, StandardCharsets.UTF_8);
			final JSONObject jsonResponse = getJsonResponse(result);
			final JSONObject queryUnbilledAmountResultMsg = jsonResponse
					.getJSONObject(ResponseParameter.QUERYUNBILLEDAMOUNTRESULTMSG.getValue());

			if (queryUnbilledAmountResultMsg.has(ResponseParameter.RESULTHEADER.getValue())) {
				final JSONObject resultHeader = queryUnbilledAmountResultMsg
						.getJSONObject(ResponseParameter.RESULTHEADER.getValue());
				resultCode = resultHeader.get(ResponseParameter.RESULTCODE.getValue()).toString();
				resultDescription = resultHeader.getString(ResponseParameter.RESULTDESC.getValue());
				version = resultHeader.get(ResponseParameter.VERSION.getValue()).toString();
				parameterArray.getParameter().add(buildNewParameter(CbsDriverConstants.VERSION.toUpperCase(), version));
				parameterArray.getParameter().add(buildNewParameter(CbsDriverConstants.PARAM_JSON_RESPONSE, result));

			} else {
				resultCode = CbsDriverConstants.ERROR_CODE_NO_DATA_FOUNT;
				resultDescription = CbsDriverConstants.ERROR_MESSAGE_NO_VALID;
			}

			response = createDriverToAdapterResponse(resultCode, resultDescription, parameterArray);

		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, CbsDriverConstants.ERROR_MESSAGE);

		}

		validateResponse(response);

		return response;

	}

}
