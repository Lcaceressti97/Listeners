package hn.com.tigo.amsys.operations;

import java.nio.charset.StandardCharsets;

import org.json.JSONObject;

import com.tigo.enterprise.amsyslowprocess.lowprocessservice.v1.schema.BasicAmsyslowProcessRequestType;

import hn.com.tigo.amsys.common.AmsysParameters;
import hn.com.tigo.amsys.core.AbstractHttpDriver;
import hn.com.tigo.amsys.util.AmsysConstantsDriver;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * This class execute an HTTP post to AmsysLowProcess platform.
 *
 * @author Yuny Rene Rodriguez Perez <mailto:yunirene@hotmail.com />
 * @version 1.0.1
 * @see 
 * @since 05-14-2018 10:21:31 AM 2018
 */
public class AmsysLowProcessOperation extends AbstractHttpDriver<BasicAmsyslowProcessRequestType> {

	/** Attribute that determine request. */
	private final BasicAmsyslowProcessRequestType request;

	/**
	 * Instantiates a new amsys low process operation.
	 *
	 * @param request
	 *            the request
	 */
	public AmsysLowProcessOperation(final BasicAmsyslowProcessRequestType request) {
		this.request = request;
	}

	/* (non-Javadoc)
	 * @see {@link hn.com.tigo.amsys.core.AbstractHttpDriver#execute()}
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		TaskResponseType response = null;
		try {

			final ParameterArray arrayParam = new ParameterArray();
			String requestStr = createHttpRequest(this.request, BasicAmsyslowProcessRequestType.class,
					AmsysParameters.NAMESPACE_URI_LOW_PROCESS.getValue(),
					AmsysParameters.BASIC_AMSYS_LOW_PROCESS_REQUEST.getValue());
			requestStr = this.replaceHeader(requestStr);
			final String result = this.amsysLowProcess.invoke(requestStr, StandardCharsets.UTF_8);

			final JSONObject jsonResponse = getJsonResponse(result);
			final JSONObject basicAmsyslowProcessResponse = jsonResponse
					.getJSONObject(AmsysParameters.BASIC_AMSYS_LOW_PROCESS_RESPONSE.getValue());
			final JSONObject generalResponse = basicAmsyslowProcessResponse
					.getJSONObject(AmsysParameters.GENERAL_RESPONSE_LOW_PROCESS.getValue());

			final String code = generalResponse.getString(AmsysParameters.CODE.getValue());
			final String uti = generalResponse.getString(AmsysParameters.UTI.getValue());
			final String status = generalResponse.getString(AmsysParameters.STATUS.getValue());
			final String message = generalResponse.getString(AmsysParameters.MESSAGE.getValue());

			if (AmsysConstantsDriver.CODE_EXITO.equals(code)) {
				arrayParam.getParameter().add(buildNewParameter(AmsysConstantsDriver.PARAM_UTIL, uti));
				arrayParam.getParameter().add(buildNewParameter(AmsysConstantsDriver.PARAM_CODE, code));
				arrayParam.getParameter().add(buildNewParameter(AmsysConstantsDriver.PARAM_MESSAGE, message));
				arrayParam.getParameter().add(buildNewParameter(AmsysConstantsDriver.PARAM_STATUS, status));
				response = createResponse(AmsysConstantsDriver.CODE_SUCCESSFUL, AmsysConstantsDriver.TITLE_SUCCESSFUL,
						arrayParam);
			} else {
				LOGGER.error(message);
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message, code, null);
			}

		} catch (HttpClientException e) {
			final String message = super.getFaultMessage(e.getMessage());
			LOGGER.error(AmsysConstantsDriver.LOW_PROCESS_METHOD + AmsysConstantsDriver.ERROR_TOKEN + AmsysConstantsDriver.ERROR_TOKEN + message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message, e.getMessage(), null);
		}
		this.validateResponse(response);
		return response;
	}

	/**
	 * Replace header.
	 *
	 * @param requestJax
	 *            the request jax
	 * @return the string
	 */
	protected String replaceHeader(String requestJax) {
		String requestHeader = null;
		requestHeader = requestJax.replace("<env:Header/>",
				"<env:Header><wsse:Security xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\" xmlns:wsu=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd\" env:mustUnderstand=\"1\"><wsse:UsernameToken wsu:Id=\"UsernameToken-59ED5278C6E0EB25EA14540097661342\"><wsse:Username><USERNAME></wsse:Username><wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\"><PASSW0RD></wsse:Password></wsse:UsernameToken></wsse:Security></env:Header>");
		requestHeader = requestHeader.replace("<USERNAME>",
				this.connections.get(AmsysParameters.AMSYS_LOW_PROCESS.getValue()).getParameters()
						.get(AmsysParameters.USER.getValue()));
		requestHeader = requestHeader.replace("<PASSW0RD>",
				this.connections.get(AmsysParameters.AMSYS_LOW_PROCESS.getValue()).getParameters()
						.get(AmsysParameters.PASS.getValue()));
		return requestHeader;
	}

}
