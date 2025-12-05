package hn.com.tigo.josm.abstractsdriver;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;


/**
 * The Class AbstractDriver defines the drivers operations instance TigoApiDriver project.
 * 
 * @author ana.sorto
 * @version 1.0.0
 * @since 2/10/2018
 */
public abstract class DataBaseAbstractDriver {

	/** Attribute that determine the Constant LOGGER. */
	protected static final Logger LOGGER = Logger.getLogger(DataBaseAbstractDriver.class);

	/**
	 * The database connection instance
	 */
	protected SessionBase sessionBase;

	/** The service session. */
	protected ServiceSession serviceSession;


	/**
	 * Method responsible to build the response for the service.
	 *
	 * @param responseCode the response code
	 * @param responseDescription the response description
	 * @param param the param
	 * @return the task response type
	 */
	public TaskResponseType createResponse(final int responseCode,	final String responseDescription, final ParameterArray param) {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(responseCode);
		response.setResponseDescription(responseDescription);
		response.setParameters(param);
		return response;
	}
	
	/**
	 * Sets the session base.
	 *
	 * @param sessionBase the new session base
	 * @throws AdapterException the adapter exception
	 */
	public void setSessionBase(final SessionBase sessionBase) throws AdapterException {
		this.sessionBase = sessionBase;
	}

	/**
	 * Sets the service sssesion.
	 *
	 * @param serviceSession the new service sssesion
	 * @throws AdapterException the adapter exception
	 */
	public void setServiceSssesion(final ServiceSession serviceSession) throws AdapterException {
		this.serviceSession = serviceSession;
	}

	/**
	 * Execute database operations in concrete classes.
	 *
	 * @return an instance of {@link TaskResponseType}
	 * @throws AdapterException the adapter exception
	 */
	public abstract TaskResponseType execute() throws AdapterException;
}
