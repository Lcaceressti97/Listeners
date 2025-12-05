/**
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.drivers.as400.core;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.persistence.core.SessionBase;

/**
 * @author Harold Castillo
 *
 * @version 2.0.0
 * @since 09/05/2018 10:41:56
 */
public abstract class AbstractDriver {
	
	/** Attribute that determine the Constant LOGGER. */
	protected static final Logger LOGGER = Logger.getLogger(AbstractDriver.class);
	
	/**
	 * The database connection instance
	 */
	protected SessionBase sessionBase;
	
	/**
	 * Builder method for creating {@link ParameterType}
	 * 
	 * @param name name of the parameter
	 * @param value value of the parameter
	 * @return return a instance of {@link ParameterType}
	 */
	protected final ParameterType getParameterType(final String name, final String value) {
		final ParameterType parameter = new ParameterType();
		parameter.setName(name);
		parameter.setValue(value);
		return parameter;
	}

	/**
	 * Builder method for creating {@link TaskResponseType}
	 * 
	 * @param responseCode the adapter response code
	 * @param responseDescription the adapter response description
	 * @param parameterArray the adapter parameters array response instance
	 * @return return a instance of {@link TaskResponseType}
	 */
	protected final TaskResponseType getTaskResponseType(final String responseCode, final String responseDescription,
			final ParameterArray parameterArray) {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(Integer.parseInt(responseCode));
		response.setResponseDescription(responseDescription);
		response.setParameters(parameterArray);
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
	 * Execute database operations in concrete classes.
	 *
	 * @return an instance of {@link TaskResponseType}
	 * @throws AdapterException the adapter exception
	 */
	public abstract TaskResponseType execute() throws AdapterException;
}
