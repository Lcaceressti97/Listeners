package hn.com.tigo.josm.orchestrator.adapter.kannel.driver;

import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.common.adapter.config.AdapterConfig;

/**
 * KannelAdapterConfiguration.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 1/03/2018 01:40:15 PM 2018
 */
public class KannelAdapterConfiguration extends AdapterConfig {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine instance. */
	private List<InstanceType> instances;

	/**
	 * Instantiates a new kannel adapter configuration.
	 */
	public KannelAdapterConfiguration() {
	}

	/**
	 * Gets the instances.
	 *
	 * @return the instances
	 */
	public List<InstanceType> getInstances() {
		if (instances == null) {
			instances = new ArrayList<>();
		}
		return instances;
	}

	/**
	 * Sets the instances.
	 *
	 * @param instances
	 *            the new instances
	 */
	public void setInstances(final List<InstanceType> instances) {
		this.instances = instances;
	}

}
