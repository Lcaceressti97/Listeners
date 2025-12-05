package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response;

import org.apache.log4j.Logger;
import org.json.JSONException;
import org.json.JSONObject;

import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Attribute;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Message;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Parameter;

/**
 * AbstractResponse. This class provides the necessary auxiliar methods to
 * create the responses of the driver operations.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 28/05/2018
 */
public abstract class AbstractResponse implements Response {
	
	/** Attribute that determine a Constant of LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractResponse.class);

	/** Attribute that determine jsonObject. */
	protected JSONObject jsonObject;

	/** Attribute that determine jsonResponse. */
	protected JSONObject jsonResponse;

	/**
	 * Constructor for AbstractResponse This method initializes the property
	 * jsonResponse by turning the service response into a JSON response.
	 *
	 * @param response            The service response.
	 * @param attribute the attribute
	 * @throws AdapterException the adapter exception
	 */
	public AbstractResponse(final String response, final Attribute attribute) throws AdapterException {
		try {
			if (response == null) {
				final String message = String.format(Message.SERVICE_ERROR.getMessage(), Attribute.CANCEL_LOAN.getType());
				LOGGER.error(message);
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
			} else {
				this.jsonObject = new JSONObject(response);
			}

		} catch (JSONException e) {
			LOGGER.error(e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, Message.JSON_INVALID.getMessage());
		}
		if(jsonObject == null || !jsonObject.has(Parameter.RESPONSE_STATUS.getValue())) {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.RESPONSE.getValue(), attribute.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		else if(!jsonObject.getString(Parameter.RESPONSE_STATUS.getValue()).equals(Parameter.RESPONSE_OK.getValue())){
			if(jsonObject.has(Parameter.RESPONSE_ERROR.getValue())) {
				final String message = ((JSONObject)jsonObject.get(Parameter.RESPONSE_ERROR.getValue())).get(Parameter.DESCRIPTION.getValue()).toString();
				LOGGER.error(message);
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
			}else {
				final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.RESPONSE_ERROR.getValue(), attribute.getType());
				LOGGER.error(message);
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
			}		
		} else if (!jsonObject.has(Parameter.RESPONSE_CODE.getValue())) {
			final String message = String.format(Message.METHOD_ERROR.getMessage(), Parameter.RESPONSE_CODE.getValue(),
					attribute.getType());
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		this.jsonResponse = jsonObject.optJSONObject(Parameter.RESPONSE.getValue());
	}

	/**
	 * Method that builds a parameter for the ParameterArray class.
	 *
	 * @param name
	 *            Name for the new parameter.
	 * @param value
	 *            Value for the new parameter.
	 * @return ParameterType Parameter with the properties received in the method.
	 */
	protected ParameterType getParameterType(final String name, final String value) {
		final ParameterType parameter = new ParameterType();
		parameter.setName(name);
		parameter.setValue(value);
		return parameter;
	}

	/**
	 * Method that appends String to bufferString and appends a "," if the
	 * bufferString is not empty.
	 *
	 * @param buffer
	 *            BufferString to append to.
	 * @param appendString
	 *            String to append to the buffer.
	 * @return StringBuffer Constructed buffer with initial buffer and appendString.
	 */
	protected StringBuffer bufferAppend(StringBuffer buffer, String appendString) {
		if (buffer.length() == 0) {
			buffer.append(appendString);
		} else {
			buffer.append(",");
			buffer.append(appendString);
		}
		return buffer;
	}

}
