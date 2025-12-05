/**
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.ckg;

import static javax.ejb.ConcurrencyManagementType.BEAN;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.DependsOn;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.config.ConnectionConfig;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.constants.CkgConstantsAdapter;
import hn.com.tigo.josm.orchestrator.ckg.driver.core.CkgDriver;

/**
 * The Class CkgAdapter, This class provides a method for creating the CkgDriver
 * and to obtain the adapter´s configuration.
 *
 * @author María de Lourdes Chaparro Candiani
 * @version 1.0.0
 * @since 15/05/2018 05:04:02 PM
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(BEAN)
public class CkgAdapter extends AbstractAdapter<CkgDriver> {

	/** The Constant LOGGER.*/
	private static final Logger LOGGER = Logger.getLogger(CkgAdapter.class);

	/**
	 * Instantiates a new CkgAdapter and create a CkgAdapterMonitor
	 * instance. Also Load the configuration and create the drivers.
	 */
	public CkgAdapter() {
		super();
		LOGGER.info("Init CkgAdapter Singleton");
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.AbstractAdapter#createDriver()
	 */
	@Override
	public synchronized CkgDriver createDriver() throws AdapterException  {
		final ConnectionConfig connection = this.getConfigurationType().getDriverConfig().getConnections().get(CkgConstantsAdapter.CKG_SERVICE);
		return new CkgDriver(connection.getParameters().get(CkgConstantsAdapter.ENDPOINT));
	}

}
