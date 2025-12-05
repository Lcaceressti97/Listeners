/**
 * PluginConfigurationCache.java
 * PluginConfiguration
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.plugin.configuration.util;

import hn.com.tigo.josm.plugin.configuration.dto.ConfigurationType;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * PluginConfigurationCache.
 *
 * @author Alexis Berrio
 * @version 1.0
 * @since 28/01/2015 04:08:14 PM 2015
 */
public class PluginConfigurationCache {

	/** Attribute that determine _instance. */
	private static PluginConfigurationCache _instance;

	/** Attribute that determine _pluginConfigurationPolicyMap. */
	private static Map<String, Map<String, ConfigurationType>> _pluginConfigurationPolicyMap;

	/** Attribute that determine the start date Cache. */
	private static Date _dateInitCache;

	/**
	 * Instantiates a new plugin configuration cache.
	 */
	private PluginConfigurationCache() {

	}

	/**
	 * Gets the single instance of PluginConfigurationCache.
	 *
	 * @return single instance of PluginConfigurationCache
	 */
	public static synchronized PluginConfigurationCache getInstance() {

		if (_instance == null) {
			_instance = new PluginConfigurationCache();
			_dateInitCache = new Date();
			_pluginConfigurationPolicyMap = new HashMap<String, Map<String, ConfigurationType>>();
		}

		return _instance;
	}

	/**
	 * Method that allow reset data of the maps.
	 */
	public void reset() {
		_pluginConfigurationPolicyMap = new HashMap<String, Map<String, ConfigurationType>>();
		_dateInitCache = new Date();
	}

	/**
	 * Gets the plugin configuration policy map.
	 *
	 * @return the plugin configuration policy map
	 */
	public Map<String, Map<String, ConfigurationType>> getPluginConfigurationPolicyMap() {
		return _pluginConfigurationPolicyMap;
	}

	/**
	 * Sets the plugin configuration policy map.
	 *
	 * @param pluginConfigurationPolicyMap
	 *            the plugin configuration policy map
	 */
	public void setPluginConfigurationPolicyMap(
			final Map<String, Map<String, ConfigurationType>> pluginConfigurationPolicyMap) {
		PluginConfigurationCache._pluginConfigurationPolicyMap = pluginConfigurationPolicyMap;
	}

	/**
	 * Gets the date init cache.
	 *
	 * @return the date init cache
	 */
	public Date getDateInitCache() {
		return _dateInitCache;
	}

	/**
	 * Sets the date init cache.
	 *
	 * @param dateInitCache
	 *            the new date init cache
	 */
	public void setDateInitCache(final Date dateInitCache) {
		PluginConfigurationCache._dateInitCache = dateInitCache;
	}

}
