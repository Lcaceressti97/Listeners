package hn.com.tigo.josm.orchestrator.adapter.as400.dto;

import java.io.Serializable;
import java.util.List;

import hn.com.tigo.josm.common.adapter.config.AdapterConfig;
import hn.com.tigo.josm.common.configuration.dto.AS400AdapterProgramType;
import hn.com.tigo.josm.common.configuration.dto.AS400DriverType;

/**
 * AS400AdapterConfigType, encapsulates all the configuration which its stored
 * in the database
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @since 2/05/2018 01:50:59 PM 2018
 */
public class AS400AdapterConfigType extends AdapterConfig implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine as400DriverConfig. */
	private List<AS400DriverType> as400DriverConfig;

	/** Attribute that determine as400ProgramConfig. */
	private List<AS400AdapterProgramType> as400ProgramConfig;

	/**
	 * Gets a list of {@link AS400DriverType}.
	 *
	 * @return a list {@link AS400DriverType}.
	 */
	public List<AS400DriverType> getAs400DriverConfig() {
		return as400DriverConfig;
	}

	/**
	 * Sets the list of {@link AS400DriverType}.
	 *
	 * @param as400DriverConfig
	 *            the new list of {@link AS400DriverType}.
	 */
	public void setAs400DriverConfig(List<AS400DriverType> as400DriverConfig) {
		this.as400DriverConfig = as400DriverConfig;
	}

	/**
	 * Gets a list of {@link AS400AdapterProgramType}.
	 *
	 * @return a list {@link AS400AdapterProgramType}.
	 */
	public List<AS400AdapterProgramType> getAs400ProgramConfig() {
		return as400ProgramConfig;
	}

	/**
	 * Sets a list of {@link AS400AdapterProgramType}.
	 *
	 * @param as400ProgramConfig
	 *            the new list {@link AS400AdapterProgramType}.
	 */
	public void setAs400ProgramConfig(List<AS400AdapterProgramType> as400ProgramConfig) {
		this.as400ProgramConfig = as400ProgramConfig;
	}

}
