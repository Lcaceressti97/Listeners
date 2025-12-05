/**
 * CbsAdapter.java
 * CbsAdapter
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.cbs;

import static javax.ejb.ConcurrencyManagementType.BEAN;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.DependsOn;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.config.AdapterConfig;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * Singleton CbsAdapter main class. Adapter that allows interaction with the CBS
 * service
 * 
 * @author Edwin Zambrano
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 11/03/2016
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(BEAN)
public class CbsAdapter extends AbstractAdapter<CbsDriver> {

	/**
	 * This attribute will store an instance of log4j for CbsAdapter class.
	 */
	private static final Logger LOGGER = Logger.getLogger(CbsAdapter.class);
	
	/**
	 * The {@link JAXBContext} instance for CBS soap interfaces.
	 */
	private static JAXBContext context;
	
	static {
		try {
			context = ObjectFactoryCache.getInstance()
					.getJaxbContext(CbsDriverConstants.JAXBCONTEXT);
		} catch (JAXBException e) {
			LOGGER.error(CbsDriverConstants.ERROR_GENERATE_JAXCONTEXT_CLASS + e.getMessage());
			throw new IllegalArgumentException(e);
		}
	}
	
	/**
	 * Instantiates a new CbsAdapter.
	 */
	public CbsAdapter() {
		super();
		LOGGER.info("Init CbsAdapter singleton");
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.AbstractAdapter#createDriver()
	 */
	@Override
	public CbsDriver createDriver() throws AdapterException {
		final AdapterConfig config =  this.getConfigurationType();
		final String endPointBc = config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.SERVICE_PATH_BC).getParameters().get(CbsAdapterConstants.ENDPOINT);
		final String endPointBb = config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.SERVICE_PATH_BB).getParameters().get(CbsAdapterConstants.ENDPOINT);
		final String endPointAr = config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.SERVICE_PATH_AR).getParameters().get(CbsAdapterConstants.ENDPOINT);
		return new CbsDriver(endPointBc, endPointBb, endPointAr);
	}
	
	/**
	 * Gets the JAXB context of CBS Packages.
	 *
	 * @return the JAXB context
	 */
	public JAXBContext getJAXBContext() {
		return context;
	}

}
