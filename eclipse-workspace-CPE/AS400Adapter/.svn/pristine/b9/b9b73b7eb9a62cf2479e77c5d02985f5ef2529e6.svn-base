/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.orchestrator.adapter.as400.utils;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The Class TaskUtils is used to get and set values to create response object
 * type {@link TaskResponseType}.
 * 
 * @author Pedro Galdámez
 * @version 1.0
 * @since 31/03/2015 12:25:03 PM 2015
 */
public class TaskUtils {

	/** The Constant USER_NAME. */
	public static final String USER_NAME = "QUEUE_USER";

	/** The Constant USER_PASSWORD. */
	public static final String USER_PASSWORD = "QUEUE_PASSWORD";

	/** The Constant PROPERTIESFILE. */
	public static final String PROPERTIESFILE = "exchangeAS400.properties";

	/** The Constant INVALID_NUMBER_PARAMETERS. */
	private static final String INVALID_NUMBER_PARAMETERS = "Invalid number of params";

	/** The Constant GENERIC_ERROR_CODE. */
	private static final int GENERIC_ERROR_CODE = -1;

	/** The Constant GENERIC_ERROR_CODE. */
	private static final int GENERIC_VALUES = 2;

	/**
	 * Instantiates a new task utils.
	 */
	private TaskUtils() {

	}

	/**
	 * Gets the values which are contained in a {@link ParameterArray} object.
	 * 
	 * @param params
	 *            the params
	 * @return the values
	 */
	public static Map<String, Object> getValues(final ParameterArray params) {
		final Map<String, Object> values = new HashMap<>();
		if (params != null) {
			final List<ParameterType> list = params.getParameter();
			for (ParameterType param : list) {
				values.put(param.getName(), param.getValue());
			}
		}
		return values;
	}

	/**
	 * Gets the generic error for response description.
	 * 
	 * @param e
	 *            the e
	 * @param keyValues
	 *            the key values
	 * @return the generic error
	 */
	public static TaskResponseType getGenericError(final Throwable e, final String... keyValues) {
		final TaskResponseType response;
		response = createResponse(GENERIC_ERROR_CODE, e.getLocalizedMessage(), keyValues);
		return response;
	}

	/**
	 * Gets the generic result .
	 * 
	 * @param resultCode
	 *            the result code as an integer value.
	 * @param resultMessage
	 *            the result message is a description object.
	 * @param keyValues
	 *            the key values is an string array with pair values.
	 * @return the generic result
	 */
	public static TaskResponseType getGenericResult(final int resultCode, final String resultMessage,
			final String... keyValues) {

		final TaskResponseType response;
		response = createResponse(resultCode, resultMessage, keyValues);
		return response;
	}

	/**
	 * Creates the response object with a description and code value.
	 * 
	 * @param resultCode
	 *            the result code
	 * @param resultMessage
	 *            the result message
	 * @param keyValues
	 *            the key values
	 * @return the task response type
	 */
	private static TaskResponseType createResponse(final int resultCode, final String resultMessage,
			final String... keyValues) {
		final TaskResponseType response = new TaskResponseType();

		response.setResponseCode(resultCode);
		response.setResponseDescription(resultMessage);
		if (keyValues.length % GENERIC_VALUES == 0) {
			final ParameterArray params = new ParameterArray();
			for (int i = 0; i < keyValues.length; i += GENERIC_VALUES) {
				final ParameterType param = new ParameterType();
				param.setName(keyValues[i]);
				param.setValue(keyValues[i + 1]);
				params.getParameter().add(param);
			}
			if (!params.getParameter().isEmpty()) {
				response.setParameters(params);
			}
		} else {
			throw new IndexOutOfBoundsException(INVALID_NUMBER_PARAMETERS);
		}

		return response;
	}

	/**
	 * Builds the parameter array with a description and code value.
	 * 
	 * @param name
	 *            the name
	 * @param value
	 *            the value
	 * @return the parameter array
	 */
	public static synchronized ParameterArray buildParameterArray(final String name, final String value) {
		final ParameterArray parameterArray = new ParameterArray();
		final ParameterType parameterType = new ParameterType();
		parameterType.setName(name);
		parameterType.setValue(value);
		parameterArray.getParameter().add(parameterType);

		return parameterArray;
	}

	/**
	 * Builds the task response type with a description and code value.
	 * 
	 * @param responseCode
	 *            the response code
	 * @param description
	 *            the description
	 * @param parameterArray
	 *            the parameter array
	 * @return the task response type
	 */
	public static synchronized TaskResponseType buildTaskResponseType(final int responseCode,
			final String description, final ParameterArray parameterArray) {

		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(responseCode);
		response.setResponseDescription(description);
		response.setParameters(parameterArray);

		return response;

	}
}
