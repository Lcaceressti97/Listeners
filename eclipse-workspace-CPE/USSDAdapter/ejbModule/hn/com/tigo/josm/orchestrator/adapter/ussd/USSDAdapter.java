package hn.com.tigo.josm.orchestrator.adapter.ussd;

import static javax.ejb.ConcurrencyManagementType.BEAN;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.Singleton;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.configuration.dto.AdapterConfigType;
import hn.com.tigo.josm.common.configuration.dto.USSDAdapterConfigType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.constants.USSDConstantsAdapter;
import hn.com.tigo.josm.orchestrator.adapter.ussd.USSDDriver;

import org.apache.log4j.Logger;

/**
 * The Class USSDAdapter class singleton, used to manage the
 * configuration for attributes Throughput and TimeOut for tasks in
 * USSDAdapter .This attributes come from ConfigurationJosm service from
 * USSDAdapter.xml. Also create a Driver's Pool to manage the maintenance
 * threads execution and monitoring.
 * 
 * @author Edwin Zambrano
 * @version 1.0
 * @since 08/06/2015 
 */
@Singleton
@ConcurrencyManagement(BEAN)
public  class USSDAdapter extends AbstractAdapter<USSDDriver> {

	/** The Constant LOGGER.*/
	private static final transient Logger LOGGER = Logger.getLogger(USSDAdapter.class);



	/**
	 * Instantiates a new Schedule adapter and create a USSDAdapterMonitor
	 * instance. Also Load the configuration and create the drivers.
	 */
	public USSDAdapter() {
		LOGGER.info("Init USSDAdapter Singleton");
	}



	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.adapter.AbstractAdapter#createDriver()
	 */
	@Override
	protected synchronized USSDDriver createDriver() throws AdapterException {
		USSDDriver driver;
		driver = new USSDDriver(_endpoint);
		return driver;
		
	}

	/**
	 * Check driver failed is used when some error is launched.
	 * 
	 * @param code  the platform response code as integer value,
	 * @param driver  the current driver instance which represents a Schedule  object.
	 * @return true, if failed
	 */
	public synchronized boolean checkDriverFailed(final String code, final USSDDriver driver) {
		boolean securityFail = false;
		if (code.equals(USSDConstantsAdapter.SECURITY_FAILED_CODE)) {
			LOGGER.info("The driver has removed by a security fail");
			securityFail = true;
		}
		return securityFail;
	}

	/**
	 * Method in charge to set the Data Source Property which is a connection
	 * string.
	 * 
	 */
	@Override
	public void setAdapterProperties(final AdapterConfigType adapterConfig) {
		final USSDAdapterConfigType platformMappingConfig = (USSDAdapterConfigType) adapterConfig;
		LOGGER.info("EndPoint:" + platformMappingConfig.getDriverConfig().getEndPoint());
	}

}
