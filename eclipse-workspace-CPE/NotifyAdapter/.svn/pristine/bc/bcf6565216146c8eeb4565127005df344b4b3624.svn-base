package hn.com.tigo.josm.orchestrator.adapter.notify;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.configuration.dto.AdapterConfigType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.http.ApacheHttpUrlConnection;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.ConcurrencyManagementType;
import javax.ejb.DependsOn;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import org.apache.log4j.Logger;

/**
 * The Class NotifyAdapter class singleton is a class used to manage the
 * configuration for attributes Throughput and TimeOut for tasks in
 * NotifyAdapter .This attributes come from ConfigurationJosm service from
 * NotifyAdapter.xml. Also create a Driver's Pool to manage the maintenance
 * threads execution and monitoring. .
 * 
 * @author Jhon Cortes <mailto:jcortesg@stefaninicolombia.com />
 * @version 1.0
 * @since 9/04/2015 09:59:39 AM 2015
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(ConcurrencyManagementType.BEAN)
public class NotifyAdapter extends AbstractAdapter<ApacheHttpUrlConnection> {

	/** Attribute that determine log. */
	private static final transient Logger LOGGER = Logger.getLogger(NotifyAdapter.class);

	/**
	 * Instantiates a new Notify adapter and creates a NotifyAdapterMonitor
	 * instance. Also loads the configuration and initializes a driver.
	 */
	public NotifyAdapter() {
		LOGGER.info("Init NotifyAdapter Singleton");
	}

	/**
	 * Method in charge to set the UserName and Password properties which are a
	 * string object.
	 * 
	 */
	@Override
	public void setAdapterProperties(AdapterConfigType adapterConfig) {
		return;
	}

	/**
	 * Creates the session is used to create a new HttpClien and put it on
	 * drivers pool map.
	 * 
	 * @return the notify adapter session
	 * @throws AdapterException
	 *             the adapter exception
	 */
	@Override
	public ApacheHttpUrlConnection createDriver() throws AdapterException {
		final int connectTimeOut = getAdapterConfig().getDriverConfig().getConectTimeOut();
		final int timeout = getAdapterConfig().getDriverConfig().getRequestTimeOut() - 1000;
		return new ApacheHttpUrlConnection(timeout,connectTimeOut);
	}

}
