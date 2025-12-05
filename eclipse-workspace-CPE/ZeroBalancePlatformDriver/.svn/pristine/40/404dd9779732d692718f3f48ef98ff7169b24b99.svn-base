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
 * GetActiveLoansResponse This class is used to construct the response for the
 * GetActiveLoansOperation.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 29/05/2018
 */
public class GetActiveLoansResponse extends AbstractResponse {

	/**
	 * Constructor for GetActiveLoansResponse.
	 *
	 * @param response
	 *            The service response.
	 * @throws AdapterException
	 *             If response code or response status are null or empty.
	 */
	public GetActiveLoansResponse(String response) throws AdapterException {
		super(response, Attribute.GET_ACTIVE_LOAN_BY_CLIENT);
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
			StringBuffer idBuffer = new StringBuffer();
			StringBuffer dueAmountBuffer = new StringBuffer();
			StringBuffer loanDateBuffer = new StringBuffer();
			StringBuffer productIdBuffer = new StringBuffer();
			StringBuffer loanAmountBuffer = new StringBuffer();
			StringBuffer loanComissionBuffer = new StringBuffer();
			StringBuffer familyIdBuffer = new StringBuffer();
			StringBuffer idOldLoanBuffer = new StringBuffer();

			final JSONArray loansArray = jsonResponse.getJSONArray(Parameter.LOANS.getValue());
			for (Object loan : loansArray) {
				final JSONObject loanObj = (JSONObject) loan;
				if (loanObj.has(Parameter.ID_LOAN.getValue()) && loanObj.has(Parameter.DUE_AMOUNT.getValue())
						&& loanObj.has(Parameter.LOAN_DATE.getValue()) && loanObj.has(Parameter.PRODUCT_ID.getValue())
						&& loanObj.has(Parameter.LOAN_AMOUNT.getValue())
						&& loanObj.has(Parameter.LOAN_COMISSION.getValue())
						&& loanObj.has(Parameter.ID_OLD_LOAN.getValue())
						&& loanObj.has(Parameter.FAMILY_ID.getValue())) {
					idBuffer = bufferAppend(idBuffer, loanObj.get(Parameter.ID_LOAN.getValue()).toString());
					dueAmountBuffer = bufferAppend(dueAmountBuffer,
							loanObj.get(Parameter.DUE_AMOUNT.getValue()).toString());
					loanDateBuffer = bufferAppend(loanDateBuffer,
							loanObj.get(Parameter.LOAN_DATE.getValue()).toString());
					productIdBuffer = bufferAppend(productIdBuffer,
							loanObj.get(Parameter.PRODUCT_ID.getValue()).toString());
					loanAmountBuffer = bufferAppend(loanAmountBuffer,
							loanObj.get(Parameter.LOAN_AMOUNT.getValue()).toString());
					loanComissionBuffer = bufferAppend(loanComissionBuffer,
							loanObj.get(Parameter.LOAN_COMISSION.getValue()).toString());
					familyIdBuffer = bufferAppend(familyIdBuffer,
							loanObj.get(Parameter.FAMILY_ID.getValue()).toString());
					idOldLoanBuffer = bufferAppend(idOldLoanBuffer,
							loanObj.get(Parameter.ID_OLD_LOAN.getValue()).toString());
				} else {
					final String message = String.format(Message.METHOD_ERROR.getMessage(),
							Parameter.ID_LOAN.getValue() + " || " + Parameter.DUE_AMOUNT.getValue() + " || "
									+ Parameter.LOAN_DATE.getValue() + " || " + Parameter.PRODUCT_ID.getValue() + " || "
									+ Parameter.LOAN_AMOUNT.getValue() + " || " + Parameter.LOAN_COMISSION.getValue()
									+ " || " + Parameter.FAMILY_ID.getValue() + " || "
									+ Parameter.ID_OLD_LOAN.getValue(),
							Attribute.GET_ACTIVE_LOAN_BY_CLIENT.getType());
					LOGGER.error(message);
					throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, message);
				}
			}
			final ParameterArray parameterArray = new ParameterArray();
			parameterArray.getParameter().add(super.getParameterType(Parameter.INTERNAL_CODE.getName(), "0"));
			parameterArray.getParameter()
					.add(super.getParameterType(Parameter.ID_LOAN.getSpanishName(), idBuffer.toString()));
			parameterArray.getParameter()
					.add(super.getParameterType(Parameter.DUE_AMOUNT.getSpanishName(), dueAmountBuffer.toString()));
			parameterArray.getParameter()
					.add(super.getParameterType(Parameter.LOAN_DATE.getSpanishName(), loanDateBuffer.toString()));
			parameterArray.getParameter()
					.add(super.getParameterType(Parameter.PRODUCT_ID.getSpanishName(), productIdBuffer.toString()));
			parameterArray.getParameter()
					.add(super.getParameterType(Parameter.LOAN_AMOUNT.getSpanishName(), loanAmountBuffer.toString()));
			parameterArray.getParameter().add(
					super.getParameterType(Parameter.LOAN_COMISSION.getSpanishName(), loanComissionBuffer.toString()));
			parameterArray.getParameter()
					.add(super.getParameterType(Parameter.FAMILY_ID.getSpanishName(), familyIdBuffer.toString()));
			parameterArray.getParameter()
					.add(super.getParameterType(Parameter.ID_OLD_LOAN.getSpanishName(), idOldLoanBuffer.toString()));

			responseType.setResponseCode(Message.SUCCESS.getCode());
			responseType.setResponseDescription(Message.SUCCESS.getMessage());
			responseType.setParameters(parameterArray);
		} else {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.LOANS.getValue(),
					Attribute.GET_ACTIVE_LOAN_BY_CLIENT.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		return responseType;
	}

}
