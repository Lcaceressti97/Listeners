package hn.com.tigo.josm.gateway.services.rest.util;

import org.apache.log4j.Logger;

import com.github.fge.jsonschema.core.exceptions.ProcessingException;

import hn.com.tigo.josm.common.exceptions.GatewayException;
import hn.com.tigo.josm.gateway.services.rest.cache.JsonSchemaLoader;
import hn.com.tigo.josm.gateway.services.rest.dto.JsonSchemaDTO;

/**
 * The JsonValidatorUtils is a util class responsible to validate the json request.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 31/05/2019
 */
public final class JsonValidatorUtils {

	/**
	 * Attribute that determine the value of LOGGER.
	 */
	private static final Logger LOGGER = Logger.getLogger(JsonValidatorUtils.class);
	
	/**
	 * Construct method responsible to create the JsonValidatorUtils.java object.
	 *
	 */
	private  JsonValidatorUtils() {
	}

	/**
	 * Method responsible to validate the json request.
	 * 
	 * @param jsonData
	 * @param isComplex
	 * @throws GatewayException
	 */
	public static void validateJsonInput(final String jsonData, final boolean isComplex) throws GatewayException {
		try {
			final JsonSchemaDTO jsonSchemaDTO = JsonSchemaLoader.getInstance().retrieve();
			String schema = jsonSchemaDTO.getSimpleSchema();
			if(isComplex) {
				schema = jsonSchemaDTO.getComplexSchema();
			} 
			
			ValidationUtils.isJsonValidSchema(schema, jsonData);
		} catch (ProcessingException e) {
			LOGGER.error(e.getMessage(), e);
			throw new GatewayException(e.getMessage(), e);
		}
	}
}
