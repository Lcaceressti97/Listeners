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
 * This class has the operations response of cancel loan recovery.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 31/05/2018 04:23:02 PM
 */
class CancelLoanRecoveryResponse extends AbstractResponse {

	/**
	 * Instantiates a new cancel loan recovery response.
	 *
	 * @param response
	 *            the response
	 * @throws AdapterException
	 *             if response code or response status are null or empty
	 */
	public CancelLoanRecoveryResponse(String response) throws AdapterException {
		super(response, Attribute.CANCEL_LOAN_RECOVERY);
	}

	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.Response#generate()
	 */
	@Override
	public TaskResponseType generate() throws AdapterException {

		final TaskResponseType responseType = new TaskResponseType();
		if (jsonResponse == null) {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.RESPONSE.getValue(),
					Attribute.CANCEL_LOAN_RECOVERY.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
			
		} else if (jsonResponse.has(Parameter.LOAN_RECOVERY_CANCELLED.getValue())) {
			final ParameterArray parameterArray = new ParameterArray();
			if (jsonResponse.get(Parameter.LOAN_RECOVERY_CANCELLED.getValue()).toString().equals(Parameter.SUCCESS.getValue())) {
				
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
			final String message = String.format(Message.METHOD_ERROR.getMessage(),
					Attribute.CANCEL_LOAN_RECOVERY.getMethod(), Attribute.CANCEL_LOAN_RECOVERY.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}

		return responseType;
	}

}
