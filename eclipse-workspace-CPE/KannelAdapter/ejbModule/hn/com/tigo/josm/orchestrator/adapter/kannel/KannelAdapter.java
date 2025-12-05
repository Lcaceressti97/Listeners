package hn.com.tigo.josm.orchestrator.adapter.kannel;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.ConcurrencyManagementType;
import javax.ejb.DependsOn;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.kannel.driver.KannelAdapterConfiguration;
import hn.com.tigo.josm.orchestrator.adapter.kannel.driver.KannelDriver;

/**
 * Singleton KannelAdapter main class. Manages the configuration for attributes
 * such as Throughput and TimeOut for tasks in BdoAdapter .This attributes come
 * from ConfigurationJosm service from BdoAdapter.xml. Also creates a Driver's
 * Pool to manage incoming requests. Within its life cycle manages a JMX
 * monitoring thread.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0.0
 * @since 27/01/2015 11:47:46 AM 2015
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(ConcurrencyManagementType.BEAN)
public class KannelAdapter extends AbstractAdapter<KannelDriver, KannelAdapterConfiguration> {

	/** Attribute that determine log. */
	private static final transient Logger LOGGER = Logger.getLogger(KannelAdapter.class);

	/**
	 * Instantiates a new BDO adapter and creates a BdoAdapterMonitor instance. Also
	 * loads the configuration and initializes a driver.
	 */
	public KannelAdapter() {
		super(KannelAdapterConfiguration.class);
		LOGGER.info("Init KannelAdapter Singleton");
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.adapter.AbstractAdapter#createSession()
	 */
	@Override
	public KannelDriver createDriver() throws AdapterException {
		return new KannelDriver();
	}

}
