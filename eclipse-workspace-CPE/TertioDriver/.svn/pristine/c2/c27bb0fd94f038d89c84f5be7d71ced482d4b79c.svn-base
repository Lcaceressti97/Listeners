package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.core;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.util.TertioConstantsDriver;

/**
 *  This class provides the necessary context and methods  to execute the tasks for the TertioDriver.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 01:28:24 PM 2019
 */
public abstract class AbstractDriver {

	/** The Constant LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractDriver.class);

	/** The object factory cache. */
	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	/** Attribute that determine httpTertio. */
	protected HttpTertio httpTertio;

	/** Attribute that determine taskType. */
	protected TaskRequestType taskType;

	/** Attribute that determine endpoint. */
	protected String endpoint;

	/**
	 * Creates the response.
	 *
	 * @param responseCode the response code
	 * @param responseDescription the response description
	 * @param param the param
	 * @return the task response type
	 * @throws AdapterException 
	 */
	protected TaskResponseType createResponse(final int responseCode, final String responseDescription,
			final ParameterArray param) throws AdapterException {

		if (responseCode == 0) {
			final TaskResponseType response = new TaskResponseType();
			response.setResponseCode(responseCode);
			response.setResponseDescription(responseDescription);
			response.setParameters(param);
			return response;
		} else {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, responseDescription);
		}
	}

	/**
	 * Execute.
	 *
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public abstract TaskResponseType execute() throws AdapterException;

	/**
	 * Generate request.
	 *
	 * @return the string
	 * @throws AdapterException the adapter exception
	 */
	protected abstract String generateRequest() throws AdapterException;

	/**
	 * Sets the http tertio.
	 *
	 * @param httpTertio the new http tertio
	 */
	public void setHttpTertio(HttpTertio httpTertio) {
		this.httpTertio = httpTertio;
	}

	/**
	 * Sets the endpoint.
	 *
	 * @param endpoint the new endpoint
	 */
	public void setEndpoint(String endpoint) {
		this.endpoint = endpoint;
	}

}
