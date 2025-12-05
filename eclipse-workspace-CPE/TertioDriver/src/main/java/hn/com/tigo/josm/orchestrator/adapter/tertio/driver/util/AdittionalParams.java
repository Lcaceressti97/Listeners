package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.util;

/**
 * AdittionalParams his class has the methods for generating of additional parameter.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-31-2019 03:24:58 PM 2019
 */
public class AdittionalParams {

	/** Attribute that determine name. */
	public String name;
	
	/** Attribute that determine value. */
	public String value;
	
	/**
	 * Instantiates a new adittional params.
	 */
	public AdittionalParams() {
	}
	
	/**
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	
	/**
	 * Sets the name.
	 *
	 * @param name the new name
	 */
	public void setName(String name) {
		this.name = name;
	}
	
	/**
	 * Gets the value.
	 *
	 * @return the value
	 */
	public String getValue() {
		return value;
	}
	
	/**
	 * Sets the value.
	 *
	 * @param value the new value
	 */
	public void setValue(String value) {
		this.value = value;
	}
	
}
