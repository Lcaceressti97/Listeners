package hn.com.tigo.josm.orchestrator.adapter.calllocking;

import java.util.Map;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.ConcurrencyManagementType;
import javax.ejb.DependsOn;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import hn.com.tigo.josm.calllocking.driver.core.CallLockingDriver;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.config.ConnectionConfig;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * The CallLockingAdapter is a singleton responsible to manage the driver pool
 * and adapter configuration. Loads when starting the application and loads the
 * adapter configuration.
 * 
 * @author HectorFernando <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 09-ago-2017
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(ConcurrencyManagementType.BEAN)
public class CallLockingAdapter extends AbstractAdapter<CallLockingDriver> {

	/**
	 * Construct method that instantiates a new call locking adapter.
	 */
	public CallLockingAdapter() {
		super();
	}

	/**
	 * Method that generalizes the driver retrieval logic.
	 *
	 * @return Returns an adapter's driver
	 * @throws AdapterException
	 *             the adapter exception
	 */
	@Override
	protected CallLockingDriver createDriver() throws AdapterException {
		final Map<String, ConnectionConfig> connection = this.getConfigurationType().getDriverConfig().getConnections();
		final String endpoint = connection.get("M2000").getParameters().get("endpoint");
		final int port = Integer.parseInt(connection.get("M2000").getParameters().get("port"));
		final String username = connection.get("M2000").getParameters().get("user");
		final String password = connection.get("M2000").getParameters().get("pass");

		return new CallLockingDriver(endpoint, port, username, password);

	}

}
