/**
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Attribute;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Message;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Parameter;

/**
 * This class has the operations number change response, using parameters old number and new number.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 31/05/2018 04:29:22 PM
 */
public class ChangeNumberResponse extends AbstractResponse {

	/**
	 * Instantiates a new change number response.
	 *
	 * @param response
	 *            the response of the service
	 * @throws AdapterException
	 *             if response code or response status are null or empty
	 */
	public ChangeNumberResponse(String response) throws AdapterException {
		super(response, Attribute.CHANGE_NUMBER);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.Response#generate()
	 */
	@Override
	public TaskResponseType generate() throws AdapterException {
		final TaskResponseType responseType = new TaskResponseType();
		if(jsonResponse == null) {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.RESPONSE.getValue(),Attribute.CHANGE_NUMBER.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		else if (jsonResponse.has(Parameter.LOANS_UPDATED.getValue())) {
			final ParameterArray parameterArray = new ParameterArray();
			if (jsonResponse.get(Parameter.LOANS_UPDATED.getValue()).toString().equals(Parameter.FAILURE.getValue())) {
				parameterArray.getParameter().add(super.getParameterType(Parameter.VALUE.getValue(), Parameter.FALSE.getValue()));
				responseType.setResponseCode(Message.SUCCESS.getCode());
				responseType.setResponseDescription(Message.SUCCESS.getMessage());
				responseType.setParameters(parameterArray);
			} else {
				if (jsonResponse.has(Parameter.NUMBER_OF_LOANS_UPDATED.getValue())) {
					parameterArray.getParameter().add(super.getParameterType(Parameter.VALUE.getValue(), Parameter.TRUE.getValue()));
					parameterArray.getParameter().add(super.getParameterType(Parameter.UPDATED.getValue(), jsonResponse.get(Parameter.NUMBER_OF_LOANS_UPDATED.getValue()).toString()));
					responseType.setResponseCode(Message.SUCCESS.getCode());
					responseType.setResponseDescription(Message.SUCCESS.getMessage());
					responseType.setParameters(parameterArray);
				} else {
					final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.NUMBER_OF_LOANS_UPDATED.getValue(), Attribute.CHANGE_NUMBER.getType());
					LOGGER.error(message);
					throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
				}
			}
		} else {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.LOANS_UPDATED.getValue(), Attribute.CHANGE_NUMBER.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		
		return responseType;
	}

}
