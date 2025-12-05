package hn.com.tigo.josm.orchestrator.adapter.rnp;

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


/**
 * The Class RnpDriver class singleton, used to manage the configuration for
 * attributes Throughput and TimeOut for tasks in RnpDriver .This attributes
 * come from ConfigurationJosm service from Cassandra Database. Also create a
 * Driver's Pool to manage the maintenance threads execution and monitoring.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 22/05/2019
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(BEAN)
public class RnpAdapter extends AbstractAdapter<RNPDriver> {

	/**
	 * Attribute that determine the value of LOGGER.
	 */
	private static final Logger LOGGER = Logger.getLogger(RnpAdapter.class);
	
	/** Attribute that determine the configuration object. */
	private static final String CONNECTION = "rnpConf";
	
	/**
	 * Attribute that determine the value of CONNECT_TIMEOUT_PARAM.
	 */
	private static final String CONNECT_TIMEOUT_PARAM = "connectTimeout";
	
	/**
	 * Attribute that determine the value of READ_TIMEOUT_PARAM.
	 */
	private static final String READ_TIMEOUT_PARAM = "readimeout";
	
	/**
	 * Attribute that determine the value of TIMEOUT.
	 */
	private static final int TIMEOUT = 15000;
	
	/**
	 * Instantiates a new Pretups adapter and create a PretupsAdapterMonitor
	 * instance. Also Load the configuration and create the drivers.
	 */
	public RnpAdapter() {
		super();
		LOGGER.info("Init RnpAdapter Singleton");
	}
	
	/**
	 * Method responsible to create a new RnpDriver instance
	 */
	@Override
	protected RNPDriver createDriver() throws AdapterException {
		final Map<String, ConnectionConfig> connection = this.getConfigurationType().getDriverConfig().getConnections();
		final String endpoint = connection.get(CONNECTION).getParameters().get("endpoint");
		final int connectTimeout = getConfigurationValue(connection, CONNECT_TIMEOUT_PARAM);
		final int readTimeout = getConfigurationValue(connection, READ_TIMEOUT_PARAM);
		return new RNPDriver(endpoint, connectTimeout, readTimeout);
	}
	
	/**
	 * Method responsible to get the connection and readtimeout value and validate
	 * if exists.
	 * 
	 * @param connection
	 * @param parameter
	 * @return
	 */
	private int getConfigurationValue(final Map<String, ConnectionConfig> connection, final String parameter) {
		String param = connection.get(CONNECTION).getParameters().get(parameter);
		int value = TIMEOUT;
		if(param != null) {
			value = Integer.parseInt(param);
		}
		return value;
	}

}
