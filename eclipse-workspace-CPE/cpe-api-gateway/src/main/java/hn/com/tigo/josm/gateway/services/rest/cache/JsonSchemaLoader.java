package hn.com.tigo.josm.gateway.services.rest.cache;

import java.io.IOException;
import java.nio.charset.Charset;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.cache.Cache;
import hn.com.tigo.josm.common.exceptions.ConfigurationException;
import hn.com.tigo.josm.common.exceptions.GatewayException;
import hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.gateway.services.rest.dto.JsonSchemaDTO;

/**
 * The class JsonSchemaCache is a cache component that contains the json schema
 * definitions.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 31/05/2019
 */
public class JsonSchemaLoader extends Cache<JsonSchemaDTO, GatewayException> {
	
	/**
	 * Attribute that determine the value of LOGGER.
	 */
	private static final Logger LOGGER = Logger.getLogger(JsonSchemaLoader.class);
	
	private static final int EXPIRATION_TIME = 84000000;
	
	private static JsonSchemaLoader jsonSchemaLoader;
	
	/**
	 * Attribute that determine the value of PATH.
	 */
	private static final String JOSN_SCHEMA_PATH = "./properties/api-gateway/schemas/";
	
	/**
	 * Attribute that determine the value of JSON_COMPLEX_FILE.
	 */
	private static final String JSON_COMPLEX_FILE = "ComplexOrderRequest.json";
	
	/**
	 * Attribute that determine the value of JSON_SIMPLE_FILE.
	 */
	private static final String JSON_SIMPLE_FILE = "SimpleOrderRequest.json";
	
	/**
	 * Construct method responsible to create the JsonSchemaLoader.java object.
	 *
	 */
	private JsonSchemaLoader() {
		super(EXPIRATION_TIME, "");
	}
	
	/**
	 * Method responsible to gets a unique instance of JsonSchemaLoader.
	 * 
	 * @return JsonSchemaLoader
	 */
	public static JsonSchemaLoader getInstance() {
		if(jsonSchemaLoader == null) {
			jsonSchemaLoader = new JsonSchemaLoader();
		}
		return jsonSchemaLoader;
	}
	
	/**
	 * Loads the data of the current cache.
	 *
	 * @return JsonSchemaDTO
	 */
	@Override
	protected JsonSchemaDTO loadData() throws GatewayException {
		final JsonSchemaDTO jsonSchemaDTO = new JsonSchemaDTO();
		try {
			jsonSchemaDTO.setComplexSchema(getFileResouces(JSON_COMPLEX_FILE));
			jsonSchemaDTO.setSimpleSchema(getFileResouces(JSON_SIMPLE_FILE));
		} catch (ConfigurationException e) {
			LOGGER.error(e.getMessage(), e);
		}
		
		return jsonSchemaDTO;
	}
	
	/**
	 * Method responsible to gets file definition from JsonSchema path.
	 * 
	 * @param fileName
	 * @return JsonSchema definition as string.
	 * @throws IOException
	 * @throws ConfigurationException 
	 */
	private static String getFileResouces(final String fileName) throws ConfigurationException {
		
		String jsonResult = null;

		try {
			final ServiceLocator serviceLocator = ServiceLocator.getInstance();
			final ConfigurationJosmRemote config = serviceLocator.getService(InterfaceFactory.COMMON_CONFIGURATION_REMOTE);
			final byte[] content = config.getFileFromSystem(JOSN_SCHEMA_PATH + fileName);
			jsonResult = new String(content, Charset.forName("ISO-8859-1"));
			LOGGER.info("JsonObject loadData :::::::: " + jsonResult);
		} catch (ServiceLocatorException e1) {
			throw new ConfigurationException("Load configuration error",
					"Failed to load the configuration for the path ".concat(JOSN_SCHEMA_PATH + fileName));
		}
		return jsonResult;
	}

}
