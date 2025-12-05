package hn.com.tigo.josm.calllocking.driver.core;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * The class CallLockingDriver defines the interface between the driver and
 * adapter layers for for callLocking-driver project.
 *
 * @author HectorFernando <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 17-ago-2017
 */
public class CallLockingDriver {

	/** Attribute it contains The host. */
	private final String host;

	/** Attribute it containsThe port. */
	private final int port;

	/** Attribute that determine username. */
	private final String username;

	/** Attribute that determine password. */
	private final String password;

	/**
	 * Instantiates a new call locking driver. Which for each generated driver
	 * creates a telnet login connection to the host read from a configuration
	 * source.
	 *
	 * @param host
	 *            the host
	 * @param port
	 *            the port
	 * @param username
	 *            the username
	 * @param password
	 *            the password
	 */
	public CallLockingDriver(final String host, final int port, final String username, final String password) {
		this.host = host;
		this.port = port;
		this.password = password;
		this.username = username;
	}

	/**
	 * Execute driver.
	 *
	 * @param abstractDriver
	 *            the abstract driver
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public TaskResponseType executeDriver(final AbstractDriver abstractDriver) throws AdapterException {
		abstractDriver.setHost(this.host);
		abstractDriver.setPassword(this.password);
		abstractDriver.setPort(this.port);
		abstractDriver.setUsername(this.username);
		return abstractDriver.execute();
	}

}
