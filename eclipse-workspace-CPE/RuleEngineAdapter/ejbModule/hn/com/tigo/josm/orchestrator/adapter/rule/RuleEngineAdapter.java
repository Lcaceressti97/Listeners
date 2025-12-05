package hn.com.tigo.josm.orchestrator.adapter.rule;

import static javax.ejb.ConcurrencyManagementType.BEAN;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.configuration.dto.AdapterConfigType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.rule.driver.RuleEngineDriver;
import hn.com.tigo.josm.rule.RuleEngineImp;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.DependsOn;
import javax.ejb.EJB;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import org.apache.log4j.Logger;

/**
 * RuleEngineAdapter. 
 * Singleton Adapter for RuleEngineTask. Manages the configuration for attributes
 * such as Throughput and TimeOut for tasks in RuleEngineAdapter. 
 * This attributes come from ConfigurationJosm service from RuleEngineAdapter.xml. 
 * Also creates a Driver's Pool to manage incoming requests. 
 * Within its life cycle manages a JMX monitoring thread.
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 1.0
 * @see 
 * @since 28/07/2015 10:03:18 AM
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(BEAN)
public class RuleEngineAdapter extends AbstractAdapter<RuleEngineDriver>  {
	
	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(RuleEngineAdapter.class);
	
	/** The _rule engine imp. */
	@EJB
	private RuleEngineImp _ruleEngineImp;
	
	/**
	 * Instantiates a new rule engine adapter.
	 */
	public RuleEngineAdapter(){
		LOGGER.info("Init RuleEngineAdapter Singleton");
	}
	
	/**
	 * Method responsible to set the adapter configuration properties loaded
	 * from XML file.
	 * 
	 * @param adapterConfig
	 *            the new adapter properties
	 */
	@Override
	public void setAdapterProperties(final AdapterConfigType adapterConfig) {
		adapterConfig.getRequestTimeOut();
	}
	
	/**
	 * Creates a new adapter driver instance for Rule Engine Driver by rmi connection.
	 * 
	 * @return the driver
	 * @throws AdapterException
	 *             the adapter exception
	 */
	@Override
	public RuleEngineDriver createDriver() throws AdapterException {
		return new RuleEngineDriver(_ruleEngineImp);
	}

}
