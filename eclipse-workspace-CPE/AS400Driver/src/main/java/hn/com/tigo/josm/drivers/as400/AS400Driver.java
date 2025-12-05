/**
 * AS400Driver.java
 * AS400Driver
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.drivers.as400;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.drivers.as400.core.AbstractDriver;
import hn.com.tigo.josm.drivers.as400.core.AbstractDriverExecuteProgram;
import hn.com.tigo.josm.drivers.as400.core.AbstractDriverQueue;
import hn.com.tigo.josm.drivers.as400.core.AbstractDriverIndexedQueue;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Class that allows execute different operations like.
 * 
 * <ul>
 * 	<li>Database</li>
 *  <li>RPG</li>
 *  <li>Queue</li>
 *  <li>Indexed queue</li>
 * </>
 *
 * @author Andres Felipe Hinestroza
 * @author Harold Castillo
 * 
 * @version 2.0.0
 * @since 10/03/2015 10:41:56 AM 2015
 */
public class AS400Driver {

	/** Attribute that determine the Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(AS400Driver.class);

	/** Attribute that determine the ServiceSession instance. */
	private ServiceSession _serviceSession;

	/** Attribute that determine the dataSource. */
	private String dataSource;

	/**
	 * Construct method that instantiates a new a s400 driver.
	 *
	 * @param dataSource
	 *            the data source
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public AS400Driver(final String dataSource) throws AdapterException {
		this.dataSource = dataSource;
		this.initServiceSession();
	}

	/**
	 * Initializes the driver of service session.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public void initServiceSession() throws AdapterException {

		try {
			final ServiceLocator serviceLocator = ServiceLocator.getInstance();
			_serviceSession = serviceLocator.getService(InterfaceFactory.AS400_ADAPTER_PERSISTENCE_REMOTE);
		} catch (ServiceLocatorException e) {
			LOGGER.error(AdapterErrorCode.SERVICE_NOT_FOUND, e);
			throw new AdapterException(AdapterErrorCode.SERVICE_NOT_FOUND, e.getMessage(), e);
		}
	}

	/**
	 * Sets the data source.
	 *
	 * @param dataSource
	 *            the new data source
	 */
	public void setDataSource(final String dataSource) {
		this.dataSource = dataSource;
	}

	/**
	 * Allows execute database operations
	 * 
	 * @param operation the operation to execute that extends from {@link AbstractDriver}
	 * @return the builded response for CPE adapter API 
	 * @throws AdapterException
	 */
	public TaskResponseType execute(final AbstractDriver operation) throws AdapterException {

		try {
			final SessionBase sessionBase = _serviceSession.getSessionBase(dataSource);
			operation.setSessionBase(sessionBase);
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.SESSION_ERROR);
		}

		final TaskResponseType response = operation.execute();
		if (response.getResponseCode() != 0) {
			LOGGER.error(response.getResponseDescription());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, response.getResponseDescription(),
					String.valueOf(response.getResponseCode()), null);
		}

		return response;
	}

	/**
	 * Allows read and write over AS400 queues
	 * 
	 * @param operation the operation to execute that extends from {@link AbstractDriver}
	 * @return the builded response for CPE adapter API 
	 * @throws AdapterException
	 */
	public TaskResponseType execute(final AbstractDriverQueue operation) throws AdapterException {

		final TaskResponseType response = operation.execute();
		if (response.getResponseCode() != 0) {
			LOGGER.error(response.getResponseDescription());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, response.getResponseDescription(),
					String.valueOf(response.getResponseCode()), null);
		}

		return response;
	}

	/**
	 * Allows read and write over AS400 indexed queues
	 * 
	 * @param operation the operation to execute that extends from {@link AbstractDriver}
	 * @return the builded response for CPE adapter API 
	 * @throws AdapterException
	 */
	public TaskResponseType execute(final AbstractDriverIndexedQueue operation) throws AdapterException {

		final TaskResponseType response = operation.execute();
		if (response.getResponseCode() != 0) {
			LOGGER.error(response.getResponseDescription());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, response.getResponseDescription(),
					String.valueOf(response.getResponseCode()), null);
		}

		return response;
	}
	
	/**
	 * Allows execute database operations
	 * 
	 * @param operation the operation to execute that extends from {@link AbstractDriver}
	 * @return the builded response for CPE adapter API 
	 * @throws AdapterException
	 */
	public TaskResponseType execute(final AbstractDriverExecuteProgram operation) throws AdapterException {

		final TaskResponseType response = operation.execute();
		if (response.getResponseCode() != 0) {
			LOGGER.error(response.getResponseDescription());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, response.getResponseDescription(),
					String.valueOf(response.getResponseCode()), null);
		}

		return response;
	}

}
