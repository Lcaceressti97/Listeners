package hn.com.tigo.josm.orchestrator.adapter.tigoapi;

import static javax.ejb.ConcurrencyManagementType.BEAN;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.config.AdapterConfig;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.tigoapi.core.TigoApiDriver;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.DependsOn;
import javax.ejb.EJB;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import org.apache.log4j.Logger;

/**
 * The Class TigoApiAdapter is a class used to manage the configuration for
 * attributes Throughput and TimeOut for tasks in TigoApiAdapter create a
 * Driver's Pool to manage the maintenance threads execution and monitoring.
 *
 * @author Hsabillon <mailto:hsabillon@stefaninicolombia.com/>, Joseph Cooper <mailto:kcooper@hngsystems.com/>, ana.sorto
 * @version 1.0.1
 * @since 26-abr-2016
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(BEAN)
public class TigoApiAdapter extends AbstractAdapter<TigoApiDriver> {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(TigoApiAdapter.class);
	
	@EJB
	private ServiceSession serviceSession;


	/**
	 * Instantiates a new TigoApi adapter. Also loads the configuration and
	 * initializes a driver.
	 */
	public TigoApiAdapter() {
		super();
		LOGGER.info("Init TigoApiAdapter Singleton");
	}

	/**
	 * Creates the session is used to create a new TigoApiDriver and put it on
	 * drivers pool map.
	 *
	 * @return the TigoApi adapter session
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected TigoApiDriver createDriver() throws AdapterException {
		final AdapterConfig config =  this.getConfigurationType();
		return new TigoApiDriver(config, serviceSession);
	}
}
