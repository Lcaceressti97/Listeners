package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object Key.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:07:41 PM 2019
 */
public class Key implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine keyName. */
	private String keyName;
	
	/** Attribute that determine keyValue. */
	private String keyValue;

	/**
	 * Instantiates a new key.
	 */
	public Key() {
	}

	/**
	 * Gets the key name.
	 *
	 * @return the key name
	 */
	public String getKeyName() {
		return keyName;
	}

	/**
	 * Sets the key name.
	 *
	 * @param keyName the new key name
	 */
	public void setKeyName(String keyName) {
		this.keyName = keyName;
	}

	/**
	 * Gets the key value.
	 *
	 * @return the key value
	 */
	public String getKeyValue() {
		return keyValue;
	}

	/**
	 * Sets the key value.
	 *
	 * @param KeyValue the new key value
	 */
	public void setKeyValue(String KeyValue) {
		this.keyValue = KeyValue;
	}

}
