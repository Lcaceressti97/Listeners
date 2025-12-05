package hn.com.tigo.josm.orchestrator.adapter.pretups;

import static javax.ejb.ConcurrencyManagementType.BEAN;

import java.util.Map;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.DependsOn;
import javax.ejb.EJB;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.config.ConnectionConfig;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.pretups.driver.core.PretupsDriver;
import hn.com.tigo.josm.persistence.core.ServiceSession;

/**
 * The Class PretupsDriver class singleton, used to manage the configuration for
 * attributes Throughput and TimeOut for tasks in PretupsDriver .This attributes
 * come from ConfigurationJosm service from PretupsDriver.xml. Also create a
 * Driver's Pool to manage the maintenance threads execution and monitoring.
 * 
 * @author erick.rapalo
 * @version 1.0.0
 * @since Aug 22, 2016
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(BEAN)
public class PretupsAdapter extends AbstractAdapter<PretupsDriver> {

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(PretupsAdapter.class);
	
	/** Attribute that determine a Constant of CONNECTION. */
	private static final String CONNECTION = "PretupsConf";

	/** Attribute that determine the service session. */
	@EJB
	private ServiceSession serviceSession;

	/**
	 * Instantiates a new Pretups adapter and create a PretupsAdapterMonitor
	 * instance. Also Load the configuration and create the drivers.
	 */
	public PretupsAdapter() {
		super();
		LOGGER.info("Init PretupsAdapter Singleton");
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.AbstractAdapter#createDriver()
	 */
	@Override
	protected PretupsDriver createDriver() throws AdapterException {
		final Map<String, ConnectionConfig> connection = this.getConfigurationType().getDriverConfig().getConnections();
		final String ip = connection.get(CONNECTION).getParameters().get("ip");
		final String user = connection.get(CONNECTION).getParameters().get("user");
		final String pass = connection.get(CONNECTION).getParameters().get("pass");
		final String ds = connection.get(CONNECTION).getParameters().get("ds");
		final String port = connection.get(CONNECTION).getParameters().get("port");
		final String requestGatewayCode = connection.get(CONNECTION).getParameters().get("request_gateway_code");
		final String requestGatewayType = connection.get(CONNECTION).getParameters().get("request_gateway_type");
		final String sourceType = connection.get(CONNECTION).getParameters().get("source_type");
		final String servicePort = connection.get(CONNECTION).getParameters().get("service_port");

		final PretupsDriver driver = new PretupsDriver(ip, user, pass, serviceSession, ds, port, requestGatewayCode,
				requestGatewayType, sourceType, servicePort);
		return driver;
	}

}
