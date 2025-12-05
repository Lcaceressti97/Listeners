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
 * GetAllScoringResponse This class is used to construct the response for the
 * GetAllScoringOperation.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 29/05/2018
 */
public class GetAllScoringResponse extends AbstractResponse {

	/**
	 * Constructor for GetAllScoringResponse.
	 *
	 * @param response            The service response.
	 * @throws AdapterException             If response code or response status are null or empty.
	 */
	public GetAllScoringResponse(String response) throws AdapterException {
		super(response, Attribute.GET_SCORING);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.Response#generate()
	 */
	@Override
	public TaskResponseType generate() throws AdapterException {
		final TaskResponseType responseType = new TaskResponseType();
		if (jsonResponse == null) {
			if ((jsonObject.get(Parameter.RESPONSE_CODE.getValue()).toString()).equals("0")) {

				responseType.setResponseCode(Message.SUCCESS.getCode());
				responseType.setResponseDescription(jsonObject.getString(Parameter.RESPONSE_MESSAGE.getValue()));

			} else {
				final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.RESPONSE.getValue(),
						Attribute.GET_SCORING.getType());
				LOGGER.error(message);
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
			}
		} else if (jsonResponse.has(Parameter.GLOBAL_SCORING.getValue())) {
			final ParameterArray parameterArray = new ParameterArray();
			parameterArray.getParameter().add(super.getParameterType(Parameter.GLOBAL.getValue(),
					jsonResponse.get(Parameter.GLOBAL_SCORING.getValue()).toString()));
			if (jsonResponse.has(Parameter.FAMILY_SCORING.getValue())) {
				final JSONArray familiesArray = jsonResponse.getJSONArray(Parameter.FAMILY_SCORING.getValue());
				for (Object fam : familiesArray) {
					final JSONObject familyObj = (JSONObject) fam;
					if (familyObj.has(Parameter.FAMILY_ID.getValue()) && familyObj.has(Parameter.SCORING.getValue())) {
						final String familia = Parameter.FAMILY.getSpanishName()
								+ familyObj.get(Parameter.FAMILY_ID.getValue()).toString();
						parameterArray.getParameter().add(super.getParameterType(familia,
								familyObj.get(Parameter.SCORING.getValue()).toString()));
					} else {
						final String message = String.format(Message.METHOD_ERROR.getMessage(),
								Parameter.FAMILY_ID.getValue() + " || " + Parameter.SCORING.getValue(),
								Attribute.GET_SCORING.getType());
						LOGGER.error(message);
						throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
					}
				}
			}
			responseType.setResponseCode(Message.SUCCESS.getCode());
			responseType.setResponseDescription(Message.SUCCESS.getMessage());
			responseType.setParameters(parameterArray);
		} else {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.GLOBAL_SCORING.getValue(),
					Attribute.GET_SCORING.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		return responseType;
	}

}
