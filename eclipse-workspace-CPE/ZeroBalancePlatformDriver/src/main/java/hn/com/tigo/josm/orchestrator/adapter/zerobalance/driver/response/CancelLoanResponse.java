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
 * This class has the operations response of cancel loan.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 31/05/2018 04:29:13 PM
 */
public class CancelLoanResponse extends AbstractResponse {

	/**
	 * Instantiates a new cancel loan response.
	 *
	 * @param response
	 *            the response of the service
	 * @throws AdapterException
	 *             if response code or response status are null or empty
	 */
	public CancelLoanResponse(String response) throws AdapterException {
		super(response, Attribute.CANCEL_LOAN);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.Response#generate()
	 */
	@Override
	public TaskResponseType generate() throws AdapterException {
		final TaskResponseType responseType = new TaskResponseType();
		if (jsonResponse == null) {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.RESPONSE.getValue(),
					Attribute.CANCEL_LOAN.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
			
		} else if (jsonResponse.has(Parameter.LOAN_CANCELLED.getValue())) {
			final ParameterArray parameterArray = new ParameterArray();
			if (jsonResponse.get(Parameter.LOAN_CANCELLED.getValue()).toString().equals(Parameter.SUCCESS.getValue())) {
				
				parameterArray.getParameter().add(super.getParameterType(Parameter.VALUE.getValue(), Parameter.TRUE.getValue()));
				responseType.setResponseCode(Message.SUCCESS.getCode());
				responseType.setResponseDescription(Message.SUCCESS.getMessage());
				responseType.setParameters(parameterArray);
			} else {
				final String message = Message.FAILURE.getMessage();
				LOGGER.error(message);
				throw new AdapterException(AdapterErrorCode.UNKNOWN_ERROR, message);
			}
		} else {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.LOAN_CANCELLED.getValue(),
					Attribute.CANCEL_LOAN.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}

		return responseType;
	}

}
