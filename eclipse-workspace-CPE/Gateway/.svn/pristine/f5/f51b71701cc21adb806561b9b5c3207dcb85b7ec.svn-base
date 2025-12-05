/**
 * MapPolicy.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.business;

import hn.com.tigo.josm.common.interfaces.GatewayPolicyRemote;
import hn.com.tigo.josm.jdbc.entities.PluginData;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * MapPolicy.
 * 
 * Class that allows encapsulated control maps to the loader control policies.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 17/06/2015 15:43:24
 */
public class MapPolicy {

	/**
	 * Attribute that determine the map of policy instances.
	 */
	private Map<Long, Map<Long, GatewayPolicyRemote>> mapPolicyInstance;

	/**
	 * Attribute that determine the map of policy instance with the plugin data.
	 */
	private Map<Long, PluginData> mapPolicyInstancePluginData;

	/** Attribute that determine the map of plugin data. */
	private Map<Long, PluginData> mapPluginData;

	/**
	 * Instantiates a new map policy.
	 */
	public MapPolicy() {
		mapPolicyInstance = new LinkedHashMap<Long, Map<Long, GatewayPolicyRemote>>();
		mapPolicyInstancePluginData = new HashMap<Long, PluginData>();
		mapPluginData = new HashMap<Long, PluginData>();
	}

	/**
	 * Gets the map policy instance.
	 *
	 * @return the map policy instance
	 */
	public Map<Long, Map<Long, GatewayPolicyRemote>> getMapPolicyInstance() {
		return mapPolicyInstance;
	}

	/**
	 * Gets the map policy instance plugin data.
	 *
	 * @return the map policy instance plugin data
	 */
	public Map<Long, PluginData> getMapPolicyInstancePluginData() {
		return mapPolicyInstancePluginData;
	}

	/**
	 * Gets the map plugin data.
	 *
	 * @return the map plugin data
	 */
	public Map<Long, PluginData> getMapPluginData() {
		return mapPluginData;
	}

}
