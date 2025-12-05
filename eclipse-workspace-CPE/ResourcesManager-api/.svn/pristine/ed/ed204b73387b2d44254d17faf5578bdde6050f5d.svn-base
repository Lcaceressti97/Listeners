package com.millicom.rm.api.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.Reader;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

public class PropertiesLoader {

	/** Attribute that determine a Constant of logger. */
	private static RMLogger LOGGER = RMLoggerFactory.getLogger(PropertiesLoader.class);

	/** Attribute that determine instance. */
	private static PropertiesLoader instance;

	/** Attribute that determine properties. */
	private static Properties properties = new Properties();

	/**
	 * Instantiates a new properties loader.
	 */
	private PropertiesLoader() {
		load();
	}

	/**
	 * Gets the single instance of PropertiesLoader.
	 * 
	 * @return single instance of PropertiesLoader
	 */
	public static PropertiesLoader getInstance() {
		synchronized (PropertiesLoader.class) {
			if (instance == null) {
				instance = new PropertiesLoader();
			}
		}
		return instance;
	}

	/**
	 * Load.
	 * 
	 * @return the properties
	 */
	public Properties load() {
		try {
			Reader reader = new BufferedReader(new FileReader(Constants.CONFIGURATIONS_PATH));
			
			properties.load(reader);
			reader.close();
		} catch (Exception e) {
			LOGGER.error("Error cargando archivo de propiedades [" + e.getMessage() + "]", e);
		}
		
		return properties;
	}

	/**
	 * Gets the property value.
	 * 
	 * @param prop
	 *            the prop
	 * @return the property
	 */
	public String getPropertyValue(String prop) {
		String value = "";
		if (properties.getProperty(prop) != null) {
			value = properties.getProperty(prop);
		} else {
			LOGGER.error(PropertiesLoader.class.getName() + "ERROR null property: " + prop);
		}
		
		return value;
	}
	
	/**
	 * Gets the property key if exists.
	 * 
	 * @param prop
	 *            the prop
	 * @return the property
	 */
	public String getPropertyKey(String prop) {
		String value = "";
		if (properties.get(prop) != null) {
			value = prop;
		} else {
			LOGGER.debug(PropertiesLoader.class.getName() + " Can't find prop: " + prop);
		}
		
		return value;
	}

	/**
	 * Gets the property names.
	 * 
	 * @return the property names
	 */
	public Enumeration<?> getPropertyNames() {
		return properties.propertyNames();
	}
	
	/**
	 * Gets the property keys
	 * 
	 * @return
	 */
	public Set<String> getPropertyKeys(){
		Set<String> keys = new HashSet<String>();
		
		for(Object key : properties.keySet()){
			keys.add((String) key);
		}
		
		return keys;
	}

}