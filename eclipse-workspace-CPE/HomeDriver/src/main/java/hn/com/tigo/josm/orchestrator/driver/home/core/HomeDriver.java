package hn.com.tigo.josm.orchestrator.driver.home.core;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * The Class ApiHomeDriver.
 * 
 * @author Laurent G. Cáceres
 * @version 1.0.0
 * @since 10/08/2022
 */
public class HomeDriver {

	
	private final String serviceEndpoint;
	
	/**
	 * Instantiates a new NexusDriver.
	 *
	 * @param httpHome 
	 * @throws AdapterException the adapter exception
	 */
	public HomeDriver(final String serviceEndpoint) throws AdapterException {
		this.serviceEndpoint = serviceEndpoint;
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
	public TaskResponseType executeDriver(final AbstractDriver<?> abstractDriver) throws AdapterException {
		abstractDriver.setEndpoint(serviceEndpoint);
		return abstractDriver.execute();
	}

}
