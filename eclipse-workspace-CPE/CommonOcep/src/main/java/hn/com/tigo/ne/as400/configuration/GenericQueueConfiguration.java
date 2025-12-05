package hn.com.tigo.ne.as400.configuration;

import java.io.Serializable;

/**
 * GenericQueueConfiguration.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 
 * @see 
 * @since 03-27-2019 03:48:39 PM 2019
 */
public class GenericQueueConfiguration implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine ocepQueueConfig. */
	private OcepQueueConfig ocepQueueConfig;

	/**
	 * Instantiates a new scratch cards queue configuration.
	 */
	public GenericQueueConfiguration() {
	}

	/**
	 * Gets the ocep queue config.
	 *
	 * @return the ocep queue config
	 */
	public OcepQueueConfig getOcepQueueConfig() {
		if (ocepQueueConfig == null) {
			ocepQueueConfig = new OcepQueueConfig();
		}
		return ocepQueueConfig;
	}

	/**
	 * Sets the ocep config.
	 *
	 * @param ocepQueueConfig the new ocep queue config
	 */
	public void setOcepQueueConfig(OcepQueueConfig ocepQueueConfig) {
		this.ocepQueueConfig = ocepQueueConfig;
	}
}
