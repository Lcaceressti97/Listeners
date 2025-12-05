package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Attribute;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Message;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Parameter;

/**
 * CheckDefaultResponse This class is used to construct the response for the CheckDefaultOperation.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 29/05/2018
 */
public class CheckDefaultResponse extends AbstractResponse{
	
	/**
	 * Constructor for CheckDefaultResponse
	 * @param response
	 * 			The service response.
	 * @throws AdapterException 
	 * 			  If response code or response status are null or empty. 
	 */
	public CheckDefaultResponse(String response) throws AdapterException {
		super(response,Attribute.CHECK_DEFAULT);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.Response#generate()
	 */
	@Override
	public TaskResponseType generate() throws AdapterException {
		final TaskResponseType responseType = new TaskResponseType();
		if(jsonResponse == null) {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.RESPONSE.getValue(),Attribute.CHECK_DEFAULT.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		else if (jsonResponse.has(Parameter.IS_DEFAULT.getValue()) && jsonResponse.has(Parameter.DEBT_AGE.getValue()) && jsonResponse.has(Parameter.DEBT_DATE.getValue())) {
			final ParameterArray parameterArray = new ParameterArray();
			parameterArray.getParameter().add(super.getParameterType(Parameter.VALUE.getValue(),jsonResponse.get(Parameter.IS_DEFAULT.getValue()).toString()));
			parameterArray.getParameter().add(super.getParameterType(Parameter.DEBT_AGE.getName(), jsonResponse.get(Parameter.DEBT_AGE.getValue()).toString()));
			parameterArray.getParameter().add(super.getParameterType(Parameter.DEBT_DATE.getName(), jsonResponse.get(Parameter.DEBT_DATE.getValue()).toString()));
			parameterArray.getParameter().add(super.getParameterType(Parameter.DEBT_AMOUNT.getName(), jsonResponse.get(Parameter.DEBT_AMOUNT.getValue()).toString()));
			responseType.setResponseCode(Message.SUCCESS.getCode());
			responseType.setResponseDescription(Message.SUCCESS.getMessage());
			responseType.setParameters(parameterArray);
		} else {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), 
					Parameter.IS_DEFAULT.getValue() + " || " + Parameter.DEBT_AGE.getValue() + " || " + Parameter.DEBT_DATE.getValue(), 
					Attribute.CHECK_DEFAULT.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		return responseType;
	}
	

}
