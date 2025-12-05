package hn.com.tigo.ne.as400.configuration;

import java.io.Serializable;

/**
 * AS400Config.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 15/03/2018 08:54:38 AM 2018
 */
public class AS400Config implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine as400Configuration. */
	private As400Configuration as400Configuration;

	/** Attribute that determine threadConfig. */
	private ThreadConfig threadConfig;

	/** Attribute that determine ocepConfig. */
	private OcepConfig ocepConfig;

	/**
	 * Instantiates a new AS 400 config.
	 */
	public AS400Config() {
	}

	/**
	 * Gets the as 400 configuration.
	 *
	 * @return the as 400 configuration
	 */
	public As400Configuration getAs400Configuration() {
		if (as400Configuration == null) {
			as400Configuration = new As400Configuration();
		}
		return as400Configuration;
	}

	/**
	 * Sets the as 400 configuration.
	 *
	 * @param as400Configuration
	 *            the new as 400 configuration
	 */
	public void setAs400Configuration(As400Configuration as400Configuration) {
		this.as400Configuration = as400Configuration;
	}

	/**
	 * Gets the thread config.
	 *
	 * @return the thread config
	 */
	public ThreadConfig getThreadConfig() {
		if (threadConfig == null) {
			threadConfig = new ThreadConfig();
		}
		return threadConfig;
	}

	/**
	 * Sets the thread config.
	 *
	 * @param threadConfig
	 *            the new thread config
	 */
	public void setThreadConfig(ThreadConfig threadConfig) {
		this.threadConfig = threadConfig;
	}

	/**
	 * Gets the ocep config.
	 *
	 * @return the ocep config
	 */
	public OcepConfig getOcepConfig() {
		if (ocepConfig == null) {
			ocepConfig = new OcepConfig();
		}
		return ocepConfig;
	}

	/**
	 * Sets the ocep config.
	 *
	 * @param ocepConfig
	 *            the new ocep config
	 */
	public void setOcepConfig(OcepConfig ocepConfig) {
		this.ocepConfig = ocepConfig;
	}

}
