/**
 * ZeroBalanceAdapter.java
 * ZeroBalanceAdapter
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.zerobalance;

import static javax.ejb.ConcurrencyManagementType.BEAN;

import java.util.Map;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.DependsOn;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.config.ConnectionConfig;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Parameter;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.ZeroBalanceDriver;

/**
 * This class creates a connection with the driver configuration for the Zero Balance Adapter.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 05/06/2018
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(BEAN)
public class ZeroBalanceAdapter extends AbstractAdapter<ZeroBalanceDriver> {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(ZeroBalanceAdapter.class);

	/**
	 * Instantiates a new adapter.
	 */
	public ZeroBalanceAdapter() {
		super();
		LOGGER.info("Init ZeroBalanceAdapter Singleton");
	}

	/**
	 * Creates the driver.
	 *
	 * @return the object
	 * @throws AdapterException the adapter exception
	 */
	@Override
	public ZeroBalanceDriver createDriver() throws AdapterException {
		final Map<String, ConnectionConfig> connection = this.getConfigurationType().getDriverConfig().getConnections();
		return new ZeroBalanceDriver(connection.get(Parameter.ENDPOINT.getValue()).getParameters().get(Parameter.URL.getValue()));
	}

}
