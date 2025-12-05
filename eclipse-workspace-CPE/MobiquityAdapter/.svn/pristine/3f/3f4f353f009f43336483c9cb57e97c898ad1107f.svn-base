/**
 * ScheduleAdapter.java
 * ScheduleAdapter
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.mobiquity;

import static javax.ejb.ConcurrencyManagementType.BEAN;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.mobiquity.driver.MobiquityDriver;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.utils.MobiquityDriverConfig;
import hn.com.tigo.josm.persistence.core.ServiceSession;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.DependsOn;
import javax.ejb.EJB;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import org.apache.log4j.Logger;

/**
 * Adapter for the component MobiquityAdapter, allows initialize the driver and to load
 * the properties by default.
 *
 * @author Joseph Cooper, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 14-jan-2016
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(BEAN)
public class MobiquityAdapter extends AbstractAdapter<MobiquityDriver, MobiquityDriverConfig> {

	/**
	 * This attribute will store an instance of log4j for MobiquityAdapter class.
	 */
	private static final Logger LOGGER = Logger.getLogger(MobiquityAdapter.class);

	/** The service session. */
	@EJB
	ServiceSession serviceSession;

	/** The config. */
	private MobiquityDriverConfig config;

	/**
	* Instantiates a new MobiquityAdapter. Also loads the configuration and
	 * initializes a driver.
	 */
	public MobiquityAdapter() {
		super(MobiquityDriverConfig.class);
		LOGGER.info("Init MobiquityAdapter singleton");
	}

	/**
	 * Creates the session is used to create a new MobiquityDriver and put it on
	 * drivers pool map.
	 *
	 * @return the TigoApi adapter session
	 * @throws AdapterException the adapter exception
	 */
	@Override
	public synchronized MobiquityDriver createDriver() throws AdapterException {
		this.config = this.getAdapterConfig();
		return new MobiquityDriver(_endpoint, _connectTimeout, _requestTimeout, this.config.getEndpointMerchantPayment());
	}

	/**
	 * @return the configuration object.
	 */
	public MobiquityDriverConfig getConfig() {
		return config;
	}
}
