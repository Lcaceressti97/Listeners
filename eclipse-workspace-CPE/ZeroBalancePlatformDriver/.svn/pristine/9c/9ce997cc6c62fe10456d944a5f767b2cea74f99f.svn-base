package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Attribute;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Message;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Parameter;

/**
 * RegisterDefaultScoringResponse This class is used to construct the response
 * for the RegisterDefaultScoringOperation.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 31/05/2018
 */
public class RegisterDefaultScoringResponse extends AbstractResponse {

	/**
	 * Constructor for RegisterDefaultScoringResponse.
	 *
	 * @param response            The service response.
	 * @throws AdapterException             If response code or response status are null or empty.
	 */
	public RegisterDefaultScoringResponse(String response) throws AdapterException {
		super(response, Attribute.REGISTER_DEFAULT_SCORING);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.Response#generate()
	 */
	@Override
	public TaskResponseType generate() throws AdapterException {
		final TaskResponseType responseType = new TaskResponseType();
		if ("0".equals(jsonObject.get(Parameter.RESPONSE_CODE.getValue()).toString())) {
			responseType.setResponseCode(Message.SUCCESS.getCode());
			responseType.setResponseDescription(jsonObject.get(Parameter.RESPONSE_MESSAGE.getValue()).toString());
		} else {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.RESPONSE.getValue(),Attribute.REGISTER_DEFAULT_SCORING.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		return responseType;
	}
}
