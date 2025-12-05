package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response;

import org.json.JSONArray;
import org.json.JSONObject;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Attribute;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Message;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Parameter;

/**
 * GetPaidLoansChargesResponse This class is used to construct the response for
 * the GetPaidLoansChargesOperation.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 29/05/2018
 */
public class GetPaidLoansChargesResponse extends AbstractResponse {

	/**
	 * Constructor for GetPaidLoansChargesResponse.
	 *
	 * @param response            The service response.
	 * @throws AdapterException             If response code or response status are null or empty.
	 */
	public GetPaidLoansChargesResponse(String response) throws AdapterException {
		super(response, Attribute.GET_PAID_LOAN_DETAILS_BY_CLIENT);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.Response#generate()
	 */
	@Override
	public TaskResponseType generate() throws AdapterException {
		final TaskResponseType responseType = new TaskResponseType();
		if (jsonResponse == null) {
			if ((jsonObject.get(Parameter.RESPONSE_CODE.getValue()).toString()).equals("0")) {
				
				final ParameterArray parameterArray = new ParameterArray();
				parameterArray.getParameter().add(
						super.getParameterType("MESSAGE", jsonObject.getString(Parameter.RESPONSE_MESSAGE.getValue())));
				responseType.setResponseCode(Message.SUCCESS.getCode());
				responseType.setResponseDescription(Message.SUCCESS.getMessage());
				responseType.setParameters(parameterArray);
				
			} else {
				final String message = jsonObject.getString(Parameter.RESPONSE_MESSAGE.getValue());
				LOGGER.error(message);
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
			}
		} else if (jsonResponse.has(Parameter.LOANS.getValue())) {
			final JSONArray loansArray = jsonResponse.getJSONArray(Parameter.LOANS.getValue());
			StringBuffer idBuffer = new StringBuffer();
			StringBuffer recoverIdBuffer = new StringBuffer();
			StringBuffer recoveryDateBuffer = new StringBuffer();
			StringBuffer recoveryTypeBuffer = new StringBuffer();
			StringBuffer recoveryAmountBuffer = new StringBuffer();

			for (Object loan : loansArray) {
				final JSONObject loanObj = (JSONObject) loan;
				if (loanObj.has(Parameter.ID_LOAN.getValue()) && loanObj.has(Parameter.RECOVERIES.getValue())) {
					final JSONArray recoveriesArray = (JSONArray) loanObj.get(Parameter.RECOVERIES.getValue());
					for (Object recovery : recoveriesArray) {
						final JSONObject recoveryObj = (JSONObject) recovery;
						if (recoveryObj.has(Parameter.RECOVERY_ID.getValue())
								&& recoveryObj.has(Parameter.RECOVERY_DATE.getValue())
								&& recoveryObj.has(Parameter.RECOVERY_TYPE.getValue())
								&& recoveryObj.has(Parameter.RECOVERY_AMOUNT.getValue())) {
							idBuffer = bufferAppend(idBuffer, loanObj.get(Parameter.ID_LOAN.getValue()).toString());
							recoverIdBuffer = bufferAppend(recoverIdBuffer,
									recoveryObj.get(Parameter.RECOVERY_ID.getValue()).toString());
							recoveryDateBuffer = bufferAppend(recoveryDateBuffer,
									recoveryObj.get(Parameter.RECOVERY_DATE.getValue()).toString());
							recoveryTypeBuffer = bufferAppend(recoveryTypeBuffer,
									recoveryObj.get(Parameter.RECOVERY_TYPE.getValue()).toString());
							recoveryAmountBuffer = bufferAppend(recoveryAmountBuffer,
									recoveryObj.get(Parameter.RECOVERY_AMOUNT.getValue()).toString());
						} else {
							final String message = String.format(Message.METHOD_ERROR.getMessage(),
									Parameter.RECOVERY_ID.getValue() + " || " + Parameter.RECOVERY_DATE.getValue()
											+ " || " + Parameter.RECOVERY_TYPE.getValue() + " || "
											+ Parameter.RECOVERY_AMOUNT.getValue(),
									Attribute.GET_PAID_LOAN_DETAILS_BY_CLIENT.getType());
							LOGGER.error(message);
							throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
						}
					}
				} else {
					final String message = String.format(Message.MISSING_PARAM.getMessage(),
							Parameter.ID_LOAN.getValue() + " || " + Parameter.RECOVERIES.getValue(),
							Attribute.GET_PAID_LOAN_DETAILS_BY_CLIENT.getType());
					LOGGER.error(message);
					throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
				}
			}

			final ParameterArray parameterArray = new ParameterArray();
			parameterArray.getParameter()
					.add(super.getParameterType(Parameter.ID_LOAN.getValue(), idBuffer.toString()));
			parameterArray.getParameter()
					.add(super.getParameterType(Parameter.RECOVERY_ID.getName(), recoverIdBuffer.toString()));
			parameterArray.getParameter()
					.add(super.getParameterType(Parameter.RECOVERY_DATE.getName(), recoveryDateBuffer.toString()));
			parameterArray.getParameter()
					.add(super.getParameterType(Parameter.RECOVERY_TYPE.getName(), recoveryTypeBuffer.toString()));
			parameterArray.getParameter()
					.add(super.getParameterType(Parameter.RECOVERY_AMOUNT.getName(), recoveryAmountBuffer.toString()));

			responseType.setResponseCode(Message.SUCCESS.getCode());
			responseType.setResponseDescription(Message.SUCCESS.getMessage());
			responseType.setParameters(parameterArray);
		} else {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.LOANS.getValue(),
					Attribute.GET_PAID_LOAN_DETAILS_BY_CLIENT.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, message);
		}
		return responseType;
	}

}
