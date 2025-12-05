package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import org.json.JSONObject;

import com.huawei.bme.cbsinterface.bcservices.SubDeactivationRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.SubDeactivationResultMsg;

import hn.com.tigo.josm.cbs.driver.common.ResponseParameter;
import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the SubDeactivation operation
 * is executed in the CBSInterface_BC_Services.wsdl file. This interface will be
 * used for delete a subscriber.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 12/04/2018 12:07:09 PM 2018
 */
public class SubDeactivationOperation extends AbstractDriver<SubDeactivationResultMsg> {

	/** Attribute that determine request. */
	private final SubDeactivationRequestMsg request;

	/**
	 * Instantiates a new sub deactivation operation.
	 *
	 * @param request
	 *            the request
	 */
	public SubDeactivationOperation(final SubDeactivationRequestMsg request) {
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
			String resultCode = null, resultDescription = null;
			final String requestStr = this.crearRequestHttp(request);
			final String result = cbsBc.invoke(requestStr, StandardCharsets.UTF_8);
			final JSONObject jsonResponse = getJsonResponse(result);
			final JSONObject subDeactivationResultMsg = jsonResponse
					.getJSONObject(ResponseParameter.SUBDEACTIVATIONRESULTMSG.getValue());

			if (subDeactivationResultMsg.has(ResponseParameter.RESULTHEADER.getValue())) {
				final JSONObject resultHeader = subDeactivationResultMsg
						.getJSONObject(ResponseParameter.RESULTHEADER.getValue());
				resultCode = resultHeader.get(ResponseParameter.RESULTCODE.getValue()).toString();
				resultDescription = resultHeader.getString(ResponseParameter.RESULTDESC.getValue());

				if (subDeactivationResultMsg.has(ResponseParameter.SUBDEACTIVATIONRESULT.getValue())) {
					final String subDeactivationResult = subDeactivationResultMsg
							.get(ResponseParameter.SUBDEACTIVATIONRESULT.getValue()).toString();
					parameterArray.getParameter()
							.add(buildNewParameter(CbsDriverConstants.PARAM_JSON_RESPONSE, subDeactivationResult));
				}

			} else {
				resultCode = CbsDriverConstants.ERROR_CODE_NO_DATA_FOUNT;
				resultDescription = CbsDriverConstants.ERROR_MESSAGE_NO_VALID;
			}

			response = createDriverToAdapterResponse(resultCode, resultDescription, parameterArray);

		} catch (HttpClientException e) {
			LOGGER.error(CbsDriverConstants.ERROR_MESSAGE);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR,
					ResponseParameter.SUBDEACTIVATIONRESULTMSG.name() + CbsDriverConstants.ERROR_MESSAGE);

		}

		this.validateResponse(response);
		return response;
	}

}
