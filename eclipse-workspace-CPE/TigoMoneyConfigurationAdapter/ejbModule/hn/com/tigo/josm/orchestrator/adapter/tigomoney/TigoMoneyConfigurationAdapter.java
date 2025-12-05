package hn.com.tigo.josm.orchestrator.adapter.tigomoney;

import static javax.ejb.ConcurrencyManagementType.BEAN;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.tigomoneyconfiguration.core.TigoMoneyConfiguration;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.DependsOn;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import org.apache.log4j.Logger;

/**
 * TigoMoneyConfigurationAdapter singleton is a class
 * used to manage the configuration for
 * attributes Throughput and TimeOut for tasks
 * in TigoMoneyConfigurationAdapter .This attributes
 * come from ConfigurationJosm service from
 * TigoMoneyConfigurationAdapter.xml. 
 * Also create a Driver's Pool to manage 
 * the maintenance threads execution and monitoring.
 * @author Carlos Bejarano, Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.0
 * @since Apr 15, 2016
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(BEAN)
public class TigoMoneyConfigurationAdapter extends AbstractAdapter<TigoMoneyConfiguration> {

	/** Attribute that determine the Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(TigoMoneyConfigurationAdapter.class);
		
	/**
	 * Instantiates a new a TigoMoneyConfigurationAdapter Object.
	 */
	public TigoMoneyConfigurationAdapter() {
		super();
		LOGGER.info("Init TigoMoneyAdapter Singleton");
	}

	/**
	 * Method responsible to get the TigoMoneyConfiguration driver instance from this singleton. (Create a new Singleton)
	 * @return TigoMoneyConfiguration
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected TigoMoneyConfiguration createDriver() throws AdapterException {
		return new TigoMoneyConfiguration();
	}
}