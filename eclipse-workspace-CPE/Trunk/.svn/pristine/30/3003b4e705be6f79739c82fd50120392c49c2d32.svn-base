/*
 * Copyright 2017 (C) Tigo Honduras
 */
package hn.com.tigo.cpe.siebel.driver.core;

import hn.com.tigo.cpe.siebel.driver.common.HttpConnector;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * The Class Driver, defines the interface between the driver and adapter layers.
 *
 * @author harold.castillo
 * @since 02-09-2017 10:40:34 PM
 */
public class SiebelDriver {
	
	/** Attribute that determine userName. */
	private String userName;
	
	/** Attribute that determine password. */
	private String password;
	
	/**  The {@link HttpConnector} instance. */
	private HttpConnector httpConnector;
	
	/**  The {@link HttpConnector} instance to USN service. */
	private HttpConnector httpConnectorUSN;
	
	/** Attribute that determine httpConnectorGSCI. */
	private HttpConnector httpConnectorGSCI;

	/** Attribute that determine httpConnectorGPI. */
	private HttpConnector httpConnectorGPI;
	
	/** Attribute that determine httpConnectorGS. */
	private HttpConnector httpConnectorGS;
	
	private HttpConnector httpConnectorAMQ;
	
	private HttpConnector httpConnectorAMU;
	
	private HttpConnector httpConnectorUSR;
	
	/**
	 * Instantiates a new driver.
	 *
	 * @param endpoint the endpoint of the service
	 * @param endpointUSN the endpoint USN
	 * @param endpointGSCI the endpoint GSCI
	 * @param endpointGPI the endpoint GPI
	 * @param endpointGS the endpoint GS
	 * @param endpointAMQ the endpoint AMQ
	 * @param endpointAMU the endpoint AMU
	 * @param endpointUSR the endpoint USR
	 * @param userName the user name
	 * @param password the password
	 */
	public SiebelDriver(final String endpoint, final String endpointUSN, final String endpointGSCI,
			final String endpointGPI, final String endpointGS, final String endpointAMQ, final String endpointAMU,
			final String endpointUSR, final String userName, final String password) {
		httpConnector = new HttpConnector(endpoint);
		httpConnectorUSN = new HttpConnector(endpointUSN);
		httpConnectorGSCI = new HttpConnector(endpointGSCI);
		httpConnectorGPI = new HttpConnector(endpointGPI);
		httpConnectorGS = new HttpConnector(endpointGS);
		httpConnectorAMQ = new HttpConnector(endpointAMQ);
		httpConnectorAMU = new HttpConnector(endpointAMU);
		httpConnectorUSR = new HttpConnector(endpointUSR);
		this.userName = userName;
		this.password = password;
	}

	/**
	 * Execute the driver operation.
	 *
	 * @param abstractDriver
	 *            the abstract driver
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public TaskResponseType executeDriver(final AbstractDriver<?> abstractDriver) throws AdapterException {
		abstractDriver.setHttpConnector(httpConnector);
		abstractDriver.setHttpConnectorUSN(httpConnectorUSN);
		abstractDriver.setHttpConnectorGSCI(httpConnectorGSCI);
		abstractDriver.setHttpConnectorGPI(httpConnectorGPI);
		abstractDriver.setHttpConnectorGS(httpConnectorGS);
		abstractDriver.setHttpConnectorAMQ(httpConnectorAMQ);
		abstractDriver.setHttpConnectorAMU(httpConnectorAMU);
		abstractDriver.setHttpConnectorUSR(httpConnectorUSR);
		abstractDriver.setUserName(this.userName);
		abstractDriver.setPassword(this.password);
		return abstractDriver.execute();
	}

}
