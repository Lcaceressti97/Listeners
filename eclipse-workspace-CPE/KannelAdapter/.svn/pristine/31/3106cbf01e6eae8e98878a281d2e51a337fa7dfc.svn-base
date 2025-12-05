package hn.com.tigo.josm.orchestrator.adapter.kannel.driver;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.common.configuration.dto.KannelDriverType;

/**
 * InstanceType.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 1/03/2018 01:45:09 PM 2018
 */
public class InstanceType implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine name. */
	private String name;

	/** Attribute that determine kannelDriverConfig. */
	private List<KannelDriverType> kannelDriverConfig;

	/**
	 * Instantiates a new instance type.
	 */
	public InstanceType() {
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
	 * @param name
	 *            the new name
	 */
	public void setName(final String name) {
		this.name = name;
	}

	/**
	 * Gets the kannel driver config.
	 *
	 * @return the kannel driver config
	 */
	public List<KannelDriverType> getKannelDriverConfig() {
		if (kannelDriverConfig == null) {
			kannelDriverConfig = new ArrayList<>();
		}
		return kannelDriverConfig;
	}

	/**
	 * Sets the kannel driver config.
	 *
	 * @param kannelDriverConfig
	 *            the new kannel driver config
	 */
	public void setKannelDriverConfig(final List<KannelDriverType> kannelDriverConfig) {
		this.kannelDriverConfig = kannelDriverConfig;
	}

}
