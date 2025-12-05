/**
 * CacheBpm.java
 * Broker
 * Copyright (C) Tigo Honduras
*/
package hn.com.tigo.josm.broker.cache;

import hn.com.tigo.josm.common.broker.compiler.task.AbstractElement;
import hn.com.tigo.josm.common.cache.CacheData;

import java.util.Map;

/**
 * CacheBpm.
 * 
 * This class store a compiled versión of BPMN with a expiration time and
 * required context data.
 * 
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version
 * @see
 * @since 18/02/2015 03:49:04 PM 2015
 */
public final class CacheBpm extends CacheData<AbstractElement> {

	/** Attribute that determine _dataItemMap. */
	private Map<String, String> _dataItemMap;

	/** Attribute that determine the bpmn raw source. */
	private String _sourceXml;

	/**
	 * Instantiates a new cache bpm.
	 */
	public CacheBpm() {

	}

	/**
	 * Gets the source xml.
	 *
	 * @return the source xml
	 */
	public String getSourceXml() {
		return _sourceXml;
	}

	/**
	 * Sets the source xml.
	 *
	 * @param sourceXml
	 *            the new source xml
	 */
	public void setSourceXml(final String sourceXml) {
		this._sourceXml = sourceXml;
	}

	/**
	 * Gets the data item map.
	 *
	 * @return the data item map
	 */
	public Map<String, String> getDataItemMap() {
		return _dataItemMap;
	}

	/**
	 * Sets the data item map.
	 *
	 * @param dataItemMap
	 *            the data item map
	 */
	public void setDataItemMap(final Map<String, String> dataItemMap) {
		this._dataItemMap = dataItemMap;
	}

}
