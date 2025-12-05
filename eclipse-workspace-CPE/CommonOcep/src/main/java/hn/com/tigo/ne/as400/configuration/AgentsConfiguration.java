package hn.com.tigo.ne.as400.configuration;

import java.io.Serializable;

/**
 * AgentsConfiguration.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 
 * @see 
 * @since 03-31-2020 02:54:49 PM 2020
 */
public class AgentsConfiguration implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine name. */
	private String name;
	
	/** Attribute that determine paramsConfiguration. */
	private ParamsConfiguration paramsConfiguration;

	/**
	 * Instantiates a new scratch cards SR configuration.
	 */
	public AgentsConfiguration() {
	}
	
	/**
	 * Gets the params configuration.
	 *
	 * @return the params configuration
	 */
	public ParamsConfiguration getParamsConfiguration() {
		return paramsConfiguration;
	}

	/**
	 * Sets the params configuration.
	 *
	 * @param paramsConfiguration the new params configuration
	 */
	public void setParamsConfiguration(ParamsConfiguration paramsConfiguration) {
		this.paramsConfiguration = paramsConfiguration;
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

}
