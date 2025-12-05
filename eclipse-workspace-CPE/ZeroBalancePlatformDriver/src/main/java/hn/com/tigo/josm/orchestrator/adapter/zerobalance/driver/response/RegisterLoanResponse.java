package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Attribute;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Message;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Parameter;

/**
 * RegisterLoanResponse This class is used to construct the response for the RegisterLoanOperation.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 30/05/2018
 */
public class RegisterLoanResponse extends AbstractResponse{
	
	/**
	 * Constructor for RegisterLoanResponse
	 * @param response
	 * 			The service response.
	 * @throws AdapterException 
	 * 			  If response code or response status are null or empty.
	 */
	public RegisterLoanResponse(String response) throws AdapterException {
		super(response, Attribute.REGISTER_LOAN);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.Response#generate()
	 */
	@Override
	public TaskResponseType generate() throws AdapterException {
		final TaskResponseType responseType = new TaskResponseType();
		if(jsonResponse == null) {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.RESPONSE.getValue(),Attribute.REGISTER_LOAN.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		else if (jsonResponse.has(Parameter.LOAN_ID.getValue())) {
			final ParameterArray parameterArray = new ParameterArray();
			parameterArray.getParameter().add(super.getParameterType(Parameter.ID_LOAN.getSpanishName(), jsonResponse.get(Parameter.LOAN_ID.getValue()).toString()));
			responseType.setResponseCode(Message.SUCCESS.getCode());
			responseType.setResponseDescription(Message.SUCCESS.getMessage());
			responseType.setParameters(parameterArray);
		} else {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.LOAN_ID.getValue(),Attribute.REGISTER_LOAN.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		return responseType;
	}

}
