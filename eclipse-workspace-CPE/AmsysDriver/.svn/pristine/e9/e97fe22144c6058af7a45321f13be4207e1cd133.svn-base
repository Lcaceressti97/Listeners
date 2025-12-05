package hn.com.tigo.amsys.core;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Abstract class required for database controllers, and creation of required methods.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.1
 * @see
 * @since 8/05/2018 11:50:15 AM 2018
 */
public abstract class AbstractDBDriver {

	/** The Constant LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractDBDriver.class);

	/** The object factory cache. */
	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	/** Attribute that determine sessionBase. */
	protected SessionBase sessionBase;

	/** Attribute that determine configuration. */
	protected String withSchema;

	/**
	 * Instantiates a new abstract DB driver.
	 */
	public AbstractDBDriver() {
	}

	/**
	 * Method that allows to execute a specific driver.
	 *
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public abstract TaskResponseType execute() throws AdapterException;

	/**
	 * Close session base.
	 *
	 * @param sessionBase
	 *            the session base
	 */
	protected void closeSessionBase(final SessionBase sessionBase) {
		try {
			if (sessionBase != null) {
				sessionBase.close();
			}
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage(), e);
		}
	}

	/**
	 * Creates the response.
	 *
	 * @param responseCode
	 *            the response code
	 * @param responseDescription
	 *            the response description
	 * @param param
	 *            the param
	 * @return the task response type
	 */
	protected TaskResponseType createResponse(final String responseCode, final String responseDescription,
			final ParameterArray param) {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(Integer.parseInt(responseCode));
		response.setResponseDescription(responseDescription);

		if (param != null) {
			response.setParameters(param);
		}

		return response;
	}

	/**
	 * Builds the new parameter for the ParameterArray class.
	 *
	 * @param name
	 *            the name
	 * @param value
	 *            the value
	 * @return the parameter type
	 */
	protected ParameterType buildNewParameter(final String name, final String value) {
		final ParameterType parameter = new ParameterType();
		parameter.setName(name);
		parameter.setValue(value);
		return parameter;
	}

	/**
	 * Sets the session base.
	 *
	 * @param sessionBase
	 *            the new session base
	 */
	public void setSessionBase(SessionBase sessionBase) {
		this.sessionBase = sessionBase;
	}

	/**
	 * Sets the with schema.
	 *
	 * @param withSchema
	 *            the new with schema
	 */
	public void setWithSchema(String withSchema) {
		this.withSchema = withSchema;
	}

}
