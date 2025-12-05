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
 * GetFamiliesResponse This class is used to construct the response for the GetFamiliesOperation.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 31/05/2018
 */
public class GetFamiliesResponse extends AbstractResponse{
	
	/**
	 * Constructor for GetFamiliesResponse
	 * @param response
	 * 			The service response.
	 * @throws AdapterException 
	 * 			  If response code or response status are null or empty.
	 */
	public GetFamiliesResponse(String response) throws AdapterException {
		super(response, Attribute.GET_FAMILIES);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.Response#generate()
	 */
	@Override
	public TaskResponseType generate() throws AdapterException {
		final TaskResponseType responseType = new TaskResponseType();
		if(jsonResponse == null) {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.RESPONSE.getValue(),Attribute.GET_FAMILIES.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		else if (jsonResponse.has(Parameter.FAMILIES.getValue())) {
			StringBuffer familyIdBuffer = new StringBuffer();
			StringBuffer familyNameBuffer = new StringBuffer();
			StringBuffer familyDescriptionBuffer = new StringBuffer();
			StringBuffer familyTypeBuffer = new StringBuffer();
			StringBuffer familyCategoryBuffer = new StringBuffer();
			
			final JSONArray familiesArray = jsonResponse.getJSONArray(Parameter.FAMILIES.getValue());
			for (Object fam : familiesArray) {
				JSONObject familyObj = (JSONObject) fam;
				if (familyObj.has(Parameter.FAMILY_ID.getValue()) && familyObj.has(Parameter.FAMILY_NAME.getValue()) && familyObj.has(Parameter.FAMILY_DESCRIPTION.getValue()) 
						&& familyObj.has(Parameter.FAMILY_TYPE.getValue()) && familyObj.has(Parameter.FAMILY_CATEGORY.getValue())) {
					familyIdBuffer = bufferAppend(familyIdBuffer, familyObj.get(Parameter.FAMILY_ID.getValue()).toString());
					familyNameBuffer = bufferAppend(familyNameBuffer, familyObj.get(Parameter.FAMILY_NAME.getValue()).toString());
					familyDescriptionBuffer = bufferAppend(familyDescriptionBuffer, familyObj.get(Parameter.FAMILY_DESCRIPTION.getValue()).toString());
					familyTypeBuffer = bufferAppend(familyTypeBuffer, familyObj.get(Parameter.FAMILY_TYPE.getValue()).toString());
					familyCategoryBuffer = bufferAppend(familyCategoryBuffer, familyObj.get(Parameter.FAMILY_CATEGORY.getValue()).toString());
				} 
				else {
					final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.FAMILY_ID.getValue() + " || " 
						+ Parameter.FAMILY_NAME.getValue() + " || " + Parameter.FAMILY_DESCRIPTION.getValue() + " || " + Parameter.FAMILY_TYPE.getValue() 
						+ " || " + Parameter.FAMILY_CATEGORY.getValue() , Attribute.GET_FAMILIES.getType());
					LOGGER.error(message);
					throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
				}
			}
			final ParameterArray parameterArray = new ParameterArray();
			parameterArray.getParameter().add(super.getParameterType(Parameter.FAMILY_ID.getName(), familyIdBuffer.toString()));
			parameterArray.getParameter().add(super.getParameterType(Parameter.FAMILY_NAME.getName(), familyNameBuffer.toString()));
			parameterArray.getParameter().add(super.getParameterType(Parameter.FAMILY_DESCRIPTION.getName(), familyDescriptionBuffer.toString()));
			parameterArray.getParameter().add(super.getParameterType(Parameter.FAMILY_TYPE.getName(), familyTypeBuffer.toString()));
			parameterArray.getParameter().add(super.getParameterType(Parameter.FAMILY_CATEGORY.getName(), familyCategoryBuffer.toString()));
					
			responseType.setResponseCode(Message.SUCCESS.getCode());
			responseType.setResponseDescription(Message.SUCCESS.getMessage());
			responseType.setParameters(parameterArray);
		} else {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.FAMILIES.getValue(),Attribute.GET_FAMILIES.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		return responseType;
	}

}
