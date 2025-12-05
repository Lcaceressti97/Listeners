package hn.com.tigo.josm.monitor.test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Hashtable;
import java.util.Map;

import javax.json.Json;
import javax.json.JsonArray;
import javax.json.JsonObject;
import javax.json.JsonReader;

import org.apache.log4j.Logger;
import org.junit.Test;

import hn.com.tigo.josm.common.dto.ConfigurationListener;

/**
 * The JsonArrayTest is responsible to execute test for Json Collections.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com /> -
 *         Harold Castillo <mailto:harold.castillo@tigo.com.hn>
 * @version 1.0.0
 * @since 21/11/2016 04:43:14 PM
 */
public class JsonArrayTest extends AbstractTest {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(JsonArrayTest.class);

	/** Attribute that determine configurationMap. */
	private static Map<String, ConfigurationListener> configurationMap;

	/**
	 * Construct method that instantiates a new json array test.
	 */
	public JsonArrayTest() throws Exception {
		super();
	}

	/**
	 * Test.
	 */
	@Test
	public void test() {
		configurationMap = new Hashtable<String, ConfigurationListener>();
		final String objectName = "hn.tigo.com.josm.bpmn.product:type=Product_21_PURCHASE";
		final String jsonString = "{\"config\":[{\"hn.tigo.com.josm.bpmn.product:type=Product_21_PURCHASE\":{\"threshold\":5,\"deltaTimeMillis\":60000,\"productId\":21,\"orderType\":\"PURCHASE\"}},{\"hn.tigo.com.josm.bpmn.product:type=Product_510_PURCHASE\":{\"threshold\":5,\"deltaTimeMillis\":60000,\"productId\":510,\"orderType\":\"PURCHASE\"}}]}";
		JsonObject config;
		try {
			config = deserialize(jsonString.getBytes());
			final JsonArray jsonArray = config.getJsonArray("config");

			for (int i = 0; i < jsonArray.size(); i++) {
				final JsonObject jsonObject = jsonArray.getJsonObject(i);
				if (jsonObject.containsKey(objectName)) {
					final JsonObject jsonConfig = jsonObject.getJsonObject(objectName);
					final ConfigurationListener configuration = new ConfigurationListener(jsonConfig.getJsonNumber("threshold").longValue(),
							jsonConfig.getJsonNumber("deltaTimeMillis").intValue(), jsonConfig.getJsonNumber("productId").longValue(),
							jsonConfig.getJsonString("orderType").getString());
					configurationMap.put(objectName, configuration);
				}

			}

		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
		}
	}

	/**
	 * Lightweigth.
	 *
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@Test
	public void lightweigth() throws IOException {
		configurationMap = new Hashtable<String, ConfigurationListener>();
		final byte[] jsonString = getFileFromSystem("./properties/monitoring/listener.json");
		final JsonObject config = deserialize(jsonString).getJsonObject("config");
		final String objectName = "hn.tigo.com.josm.bpmn.product:type=Product_23_PURCHASE";

		if (config.containsKey(objectName) && !configurationMap.containsKey(objectName)) {
			final JsonObject jsonConfig = config.getJsonObject(objectName);
			final ConfigurationListener configuration = new ConfigurationListener(jsonConfig.getJsonNumber("threshold").longValue(),
					jsonConfig.getJsonNumber("deltaTimeMillis").intValue(), jsonConfig.getJsonNumber("productId").longValue(),
					jsonConfig.getJsonString("orderType").getString());
			configurationMap.put(objectName, configuration);
		}

	}

	/**
	 * Method responsible to gets the file from system.
	 *
	 * @param path
	 *            the path
	 * @return the file from system
	 */
	public byte[] getFileFromSystem(final String path) {

		final ByteArrayOutputStream out = new ByteArrayOutputStream();
		final byte[] buffer = new byte[1024];
		FileInputStream stream = null;

		try {

			stream = new FileInputStream(path);

			int index = 0;
			while ((index = stream.read(buffer)) != -1) {
				out.write(buffer, 0, index);
			}

		} catch (FileNotFoundException e) {
			LOGGER.error(e.getMessage(), e);
		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
		} finally {
			try {
				if (stream != null) {
					stream.close();
				}
			} catch (IOException e) {
				LOGGER.error(e.getMessage(), e);
			}
		}

		return out.toByteArray();
	}

	/**
	 * Deserialize.
	 *
	 * @param content
	 *            the content
	 * @return the json object
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	private JsonObject deserialize(final byte[] content) throws IOException {
		try (ByteArrayInputStream bais = new ByteArrayInputStream(content); JsonReader reader = Json.createReader(bais)) {
			return reader.readObject();
		}
	}
}
