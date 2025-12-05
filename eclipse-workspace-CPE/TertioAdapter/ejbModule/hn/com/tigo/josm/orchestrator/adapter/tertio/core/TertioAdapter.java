/**
 * TertioAdapter.java
 * TertioAdapter
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.tertio.core;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.config.ConnectionConfig;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.core.TertioDriver;

import static javax.ejb.ConcurrencyManagementType.BEAN;

import java.util.Map;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.DependsOn;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import org.apache.log4j.Logger;

/**
 * This class reads from the configuration file from the Common Configuration, 
 * and obtains the endpoint of the Tertio service.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:36:45 PM 2019
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(BEAN)
public class TertioAdapter extends AbstractAdapter<TertioDriver> {

	/** Attribute that determine a Constant of LOGGER. */
	private static final  Logger LOGGER = Logger.getLogger(TertioAdapter.class);
	
	/** Attribute that determine a Constant of CONNECTION. */
	private static final String CONNECTION = "TertioConf";

	/**
	 * Instantiates a new tertio adapter.
	 */
	public TertioAdapter() {
		super();
		LOGGER.info("Init TertioAdapter singleton");
	}

	/** (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.AbstractAdapter#createDriver()
	 */
	@Override
	protected TertioDriver createDriver() throws AdapterException {
		final Map<String, ConnectionConfig> connection = this.getConfigurationType().getDriverConfig().getConnections();
		final String endpoint = connection.get(CONNECTION).getParameters().get("endpoint");
		return new TertioDriver(endpoint);
	}

}
