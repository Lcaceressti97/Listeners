package hn.com.tigo.josm.tigomoneyconfiguration.utils;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.tigomoneyconfiguration.core.TigoMoneyConfigurationConstants;
import hn.com.tigo.josm.tigomoneyconfiguration.core.TigoMoneyConfigurationRequest;

/**
 * The class ServiceUtils contains the Utilities methods for TigoMoneyConfigurationDriver project.
 *
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.0
 * @since Apr 5, 2016
 */
public class ServiceUtils {

	/**
	 * Instantiates a new service utils.
	 */
	private ServiceUtils(){
	}

	/**
	 * Method responsible to add the parameters on the query string to execute.
	 * @param query the Original query string statement.
	 * @param request the request values from Adapter.
	 * @return the result query string.
	 */
	public static String replaceParamsInString(final String query, final TigoMoneyConfigurationRequest request) {
		String result = query;
		if (request != null) {
			if(request.getParameters() != null){
				for (ParameterType param : request.getParameters().getParameter()) {
					result = result.replaceAll("<" + param.getName() + ">", param.getValue());
				}
			}
			result = result.replaceAll("<" + TigoMoneyConfigurationConstants.PARAM_MSISDN + ">", String.valueOf(request.getMsisdn()));
			result = result.replaceAll("<" + TigoMoneyConfigurationConstants.PARAM_PRODUCTID + ">", String.valueOf(request.getProductID()));
			result = result.replaceAll("<" + TigoMoneyConfigurationConstants.PARAM_KEYWORD + ">", request.getKeyword());
		}
		return result;
	}

	/**
	 * Method responsible to create the response to TigoMoneyConfigurationDriver.
	 * @param responseCode The code to the Adapter Response.
	 * @param responseDescription The description to the Adapter Response.
	 * @param param The Parameters for the Adapter Response.
	 * @return TaskResponseType
	 */
	public static TaskResponseType createResponse(final int responseCode, final String responseDescription, final ParameterArray param) {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(responseCode);
		response.setResponseDescription(responseDescription);
		response.setParameters(param);
		return response;
	}

	/**
	 * Checks if a parameter is empty (Evaluates if is null or empty).
	 * @param parameter the parameter to evaluate.
	 * @return true, if the parameter is empty.
	 */
	public static boolean isEmptyParameter(final String parameter){
		return parameter == null || parameter.equals(TigoMoneyConfigurationConstants.EMPTY_STRING);
	}
}