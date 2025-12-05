package hn.com.tigo.josm.orchestrator.adapter.as400;

import static javax.ejb.ConcurrencyManagementType.BEAN;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.DependsOn;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.AS400Driver;
import hn.com.tigo.josm.orchestrator.adapter.as400.dto.AS400AdapterConfigType;

/**
 * AS400Adapter singleton is a class used to manage the configuration for
 * attributes Throughput and TimeOut for tasks in AS400Adapter .This attributes
 * come from ConfigurationJosm service from AS400Adapter.xml. Also create a
 * Driver's Pool to manage the maintenance threads execution and monitoring..
 * 
 * @author Igor Zelaya
 * @version 1.0
 * @since 9/03/2015 04:27:35 PM 2015
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(BEAN)
public class AS400Adapter extends AbstractAdapter<AS400Driver, AS400AdapterConfigType> {

	/** Attribute that determine the Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(AS400Adapter.class);
	
	/** Attribute that determine a Constant of PARTITION_FILE. */
	private static final String PARTITION_FILE = "AS400";

	/**
	 * Instantiates a new a s400 adapter.
	 */
	public AS400Adapter() {
		super(AS400AdapterConfigType.class);
		LOGGER.info("Init AS400Adapter Singleton");
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.AbstractAdapter#createDriver()
	 */
	@Override
	public AS400Driver createDriver() throws AdapterException {
		return new AS400Driver(PARTITION_FILE);
	}

}
