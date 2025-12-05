package hn.com.tigo.josm.gateway.services.rest.util;

import java.io.IOException;

import org.apache.log4j.Logger;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.fge.jackson.JsonLoader;
import com.github.fge.jsonschema.core.exceptions.ProcessingException;
import com.github.fge.jsonschema.core.report.LogLevel;
import com.github.fge.jsonschema.core.report.ProcessingMessage;
import com.github.fge.jsonschema.core.report.ProcessingReport;
import com.github.fge.jsonschema.main.JsonSchema;
import com.github.fge.jsonschema.main.JsonSchemaFactory;

/**
 * The ValidationUtils is a class that contains functions for management Json nodes and Json schemas.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 2/06/2019
 */
public class ValidationUtils {

	private static final String JSON_V4_SCHEMA_IDENTIFIER = "http://json-schema.org/draft-04/schema#";
	private static final String JSON_SCHEMA_IDENTIFIER_ELEMENT = "$schema";
	private static final Logger LOGGER = Logger.getLogger(ValidationUtils.class);
	
	/**
	 * Construct method responsible to create the ValidationUtils.java object.
	 *
	 */
	private ValidationUtils() {
		LOGGER.info("Init ValidationUtils instance");
	}
	
	
	/**
	 * Method responsible to gets JsonNode from a Json Text.
	 * 
	 * @param jsonText
	 * @return JsonNode
	 * @throws ProcessingException 
	 */
	public static JsonNode getJsonNode(String jsonText) throws ProcessingException {
		try {
			return JsonLoader.fromString(jsonText);
		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new ProcessingException(e.getMessage(), e);
		}
	}

	/**
	 * Method responsible to gets JsonSchemaNode from a json schema text.
	 * 
	 * @param schemaText
	 * @return JsonSchema
	 * @throws IOException
	 * @throws ProcessingException
	 */
	public static JsonSchema getSchemaNode(String schemaText) throws ProcessingException {
		final JsonNode schemaNode = getJsonNode(schemaText);
		return getJsonSchemaNode(schemaNode);
	} 

	/**
	 * Method responsible to validate JsonNode from JsonSchemaNode.
	 * 
	 * @param jsonSchemaNode
	 * @param jsonNode
	 * @throws ProcessingException
	 */
	public static void validateJson(JsonSchema jsonSchemaNode, JsonNode jsonNode) throws ProcessingException {
		ProcessingReport report = jsonSchemaNode.validate(jsonNode);
		if (!report.isSuccess()) {
			for (ProcessingMessage processingMessage : report) {
				if(LogLevel.ERROR.equals(processingMessage.getLogLevel())) {
					throw new ProcessingException(processingMessage);
				}
				LOGGER.warn(processingMessage.getMessage());
			}
		}
	} 

	/**
	 * Method responsible to validates the Json Text from JsonSchema definition.
	 * 
	 * @param schemaText
	 * @param jsonText
	 * @throws ProcessingException
	 * @throws IOException
	 */
	public static void isJsonValidSchema(String schemaText, String jsonText) throws ProcessingException {
		final JsonSchema schemaNode = getSchemaNode(schemaText);
		final JsonNode jsonNode = getJsonNode(jsonText);
		validateJson(schemaNode, jsonNode);
	}
	
	/**
	 * Method responsible to gets JsonSchme from Json node.
	 * 
	 * @param jsonNode
	 * @return JsonSchema
	 * @throws ProcessingException
	 */
	private static JsonSchema getJsonSchemaNode(JsonNode jsonNode) throws ProcessingException {
		final JsonNode schemaIdentifier = jsonNode.get(JSON_SCHEMA_IDENTIFIER_ELEMENT);
		if (null == schemaIdentifier) {
			((ObjectNode) jsonNode).put(JSON_SCHEMA_IDENTIFIER_ELEMENT, JSON_V4_SCHEMA_IDENTIFIER);
		}

		final JsonSchemaFactory factory = JsonSchemaFactory.byDefault();
		return factory.getJsonSchema(jsonNode);
	} 
}
