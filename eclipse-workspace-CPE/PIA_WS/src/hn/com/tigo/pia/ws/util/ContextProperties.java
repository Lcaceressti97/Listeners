package hn.com.tigo.pia.ws.util;

import java.util.HashMap;
import java.util.Map;

/**
 * The Class ContextProperties.
 */
public class ContextProperties {

	/** The properties map. */
	private static Map<String, String> propertiesMap = new HashMap<String, String>();

	/**
	 * Instantiates a new context properties.
	 */
	private ContextProperties(){
	}

	/**
	 * Put property.
	 *
	 * @param key the key
	 * @param value the value
	 */
	public static void putProperty(String key, String value) {
		propertiesMap.put(key, value);
	}

	/**
	 * Gets the property.
	 *
	 * @param key the key
	 * @return the property
	 */
	public static String getProperty(String key) {
		return propertiesMap.get(key);
	}
}
