package hn.com.tigo.josm.tigoapi.util;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.constans.ConstansGetUserDetails;
import hn.com.tigo.josm.constans.TigoApiDriverConstants;
import hn.com.tigo.josm.tigoapi.xmlns.mfs.getuserdetailsresponse.v1.schema.GetUserDetailsResponse;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;


/**
 * The class TigoApiUtil contains the utility for the functioning of the
 * components for TigoApiDriver project.
 *
 * @author Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public class TigoApiUtil {

	/**
	 * Instantiates a new tigo api util.
	 */
	private TigoApiUtil(){
	}

	/**
	 * Overloaded method responsible to task response where it is mapped
	 * customer information.
	 *
	 * @param response
	 *            the response
	 * @return the task response type
	 */
	public static TaskResponseType toTaskResponse( final GetUserDetailsResponse response) {
		boolean isOK = response.getResponseHeader().getGeneralResponse().getStatus().getValue().equalsIgnoreCase("OK");
		TaskResponseType responseTask = new TaskResponseType();
		responseTask.setResponseDescription(response.getResponseHeader().getGeneralResponse().getDescription().getValue());
		responseTask.setResponseCode(isOK ? 0 : -1);
		Map<String, String> map = new LinkedHashMap<>();
		map.put(ConstansGetUserDetails.RESPONSE_PARAM, String.valueOf(isOK));
		if (isOK) {
			map.put("USER_ID", response.getResponseBody().getId());
			map.put("FIRST_NAME", assignValue(response.getResponseBody().getFirstName()));
			map.put("LAST_NAME", assignValue(response.getResponseBody().getLastName()));
			map.put("BIRTH_DATE", assignValue(response.getResponseBody().getBirthDate()));
			map.put("MSISDN", assignValue(response.getResponseBody().getMsisdn()));
			map.put("REFERENCE", assignValue(response.getResponseBody().getReference()));
			map.put("STATUS", assignValue(response.getResponseBody().getStatus()));
			map.put("CATEGORY", assignValue(response.getResponseBody().getCategory()));
			map.put("CREATED_ON", assignValue(response.getResponseBody().getCreatedDate()));
			responseTask.setParameters(buildParams(map));
		}
		return responseTask;
	}


	/**
	 * Error to task response.
	 *
	 * @param description the description
	 * @return the task response type
	 */
	public static TaskResponseType errorToTaskResponse(final String description) {
		TaskResponseType responseTask = new TaskResponseType();
		responseTask.setResponseDescription(description);
		responseTask.setResponseCode(TigoApiDriverConstants.GENERIC_ERROR_CODE);
		Map<String, String> map = new LinkedHashMap<>();
		map.put(ConstansGetUserDetails.RESPONSE_PARAM,ConstansGetUserDetails.RESPONSE_PARAM_VALUE);
		responseTask.setParameters(buildParams(map));
		return responseTask;
	}

	/**
	 * Method responsible to Assign value returning a string without spaces.
	 *
	 * @param value
	 *            the value
	 * @return the string
	 */
	private static String assignValue(Object value) {
		return value != null ? value.toString().trim() : "";
	}


	/**
	 * Overloaded method with two parameters responsible to Builds the params.
	 *
	 * @param values
	 *            the values
	 * @return the parameter array
	 */
	public static ParameterArray buildParams(Map<String, String> values) {

		ParameterArray params = new ParameterArray();
		Iterator it = values.entrySet().iterator();
		while (it.hasNext()) {
			//
			Map.Entry<String, String> pair = (Map.Entry) it.next();
			//
			ParameterType param = new ParameterType();
			param.setName(pair.getKey());
			param.setValue(pair.getValue());
			params.getParameter().add(param);
		}
		return params;
	}

}
