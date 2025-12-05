/**
 * TertioDriver.java
 * TertioDriver
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.core;

import java.util.HashMap;
import java.util.Map;

import javax.ws.rs.core.HttpHeaders;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * The Class PretupsDriver is a Driver Project which contains objects based on
 * Webservices consumption on methods Tertio Service.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 01:33:17 PM 2019
 */
public class TertioDriver {

	/** Attribute that determine a Constant of TYPE. */
	private static final String TYPE = "application/xml";
	
	/** Attribute that determine httpTertio. */
	private final HttpTertio httpTertio;
	
	/** Attribute that determine serviceRequestEndpoint. */
	private final String serviceRequestEndpoint;

	/**
	 * Instantiates a new tertio driver.
	 *
	 * @param serviceRequestEndpoint the service request endpoint
	 */
	public TertioDriver(final String serviceRequestEndpoint) {

		this.serviceRequestEndpoint = serviceRequestEndpoint;

		final Map<String, String> httpProperties = new HashMap<String, String>();
		httpProperties.put(HttpHeaders.ACCEPT, TYPE);
		httpProperties.put(HttpHeaders.CONTENT_TYPE, TYPE);
		this.httpTertio = new HttpTertio(this.serviceRequestEndpoint, httpProperties);
	}

	/**
	 * Execute driver.
	 *
	 * @param abstractDriver the abstract driver
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public TaskResponseType executeDriver(final AbstractDriver abstractDriver) throws AdapterException {
		abstractDriver.setHttpTertio(this.httpTertio);
		return abstractDriver.execute();
	}

}
