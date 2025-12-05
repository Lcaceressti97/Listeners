package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Attribute;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Message;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Parameter;

/**
 * RegisterLoanRecoveryResponse This class is used to construct the response for the RegisterLoanRecoveryOperation.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 31/05/2018
 */
public class RegisterLoanRecoveryResponse extends AbstractResponse{
	
	/**
	 * Constructor for RegisterLoanRecoveryResponse
	 * @param response
	 * 			The service response.
	 * @throws AdapterException 
	 * 			  If response code or response status are null or empty.
	 */
	public RegisterLoanRecoveryResponse(String response) throws AdapterException {
		super(response, Attribute.REGISTER_LOAN_RECOVERY);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.Response#generate()
	 */
	@Override
	public TaskResponseType generate() throws AdapterException {
		final TaskResponseType responseType = new TaskResponseType();
		if(jsonResponse == null) {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.RESPONSE.getValue(),Attribute.REGISTER_LOAN_RECOVERY.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		else if (jsonResponse.has(Parameter.RECOVERY_ID.getValue())) {
			final ParameterArray parameterArray = new ParameterArray();
			final String recovery = jsonResponse.get(Parameter.RECOVERY_ID.getValue()).toString(); 
			if (recovery != null && !recovery.equals("0")) {
				parameterArray.getParameter().add(super.getParameterType(Parameter.VALUE.getValue(), Parameter.TRUE.getValue()));
				parameterArray.getParameter().add(super.getParameterType(Parameter.RECOVERY_ID.getName(), jsonResponse.get(Parameter.RECOVERY_ID.getValue()).toString()));
			} else {
				parameterArray.getParameter().add(super.getParameterType(Parameter.VALUE.getValue(), Parameter.FALSE.getValue()));
			}
			responseType.setResponseCode(Message.SUCCESS.getCode());
			responseType.setResponseDescription(Message.SUCCESS.getMessage());
			responseType.setParameters(parameterArray);
		} 
		else {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.RECOVERY_ID.getValue(),Attribute.REGISTER_LOAN_RECOVERY.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		return responseType;
	}
		
}
