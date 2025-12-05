package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.MediaType;
import javax.xml.bind.JAXBContext;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.ConstantsDriver;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Message;

/**
 * AbstractDriver. This class provides the necessary context and methods to
 * execute the tasks for the ZeroBalance.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 28/05/2018 11:37:24 PM
 */
public abstract class AbstractDriver {

	/** Attribute that determine a Constant of LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractDriver.class);

	/** Attribute that determine context. */
	protected static JAXBContext context;

	/** Attribute that determine objectFactoryCache. */
	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	/** Attribute that determine taskType. */
	protected TaskRequestType taskType;

	/** Attribute that determine endpoint. */
	private String endpoint;

	/** Attribute that determine properties. */
	private Map<String, String> properties;

	/**
	 * Instantiates a new abstract driver.
	 */
	public AbstractDriver() {
		this.properties = new HashMap<>();
		properties.put(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON);
	}

	/**
	 * Method that executes the HTTP Post invoke method and returns response.
	 *
	 * @param endpoint
	 *            the endpoint
	 * @return response Response obtained from the executed operation.
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected String post(final String endpoint) throws AdapterException {
		HttpConnectorPost post = null;
		String response = null;
		try {
			post = new HttpConnectorPost(endpoint, properties);
			response = post.invoke("", StandardCharsets.UTF_8);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(),
					String.valueOf(post.getStatusCode()), null);
		}
		return response;
	}

	/**
	 * Method that executes HTTP GET actions.
	 *
	 * @param endpoint
	 *            the endpoint
	 * @return response Response obtained from the executed operation.
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected String get(final String endpoint) throws AdapterException {

		HttpConnectorGet get = null;
		String response = null;

		try {
			get = new HttpConnectorGet(endpoint, this.properties);
			response = get.invoke(null, StandardCharsets.UTF_8);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(),
					String.valueOf(get.getStatusCode()), null);
		}

		return response;
	}

	/**
	 * Delete.
	 *
	 * @param endpoint
	 *            the endpoint
	 * @return the string
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected String delete(String endpoint) throws AdapterException {
		HttpConnectorDelete delete = null;
		String response = null;

		try {
			delete = new HttpConnectorDelete(endpoint, this.properties);
			response = delete.invoke(null, StandardCharsets.UTF_8);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(),
					String.valueOf(delete.getStatusCode()), null);
		}

		return response;
	}



	/**
	 * Builds the REST URL according to its type and parameters.
	 *
	 * @param type
	 *            the url type
	 * @param action
	 *            the action to execute
	 * @param format
	 *            url parms format
	 * @param parameters
	 *            list of parameters
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected String buildEnpoint(String type, String action, String format, List<String> parameters)
			throws AdapterException {

		String url = this.endpoint;
		StringBuilder params = new StringBuilder("");

		if (url == null || url.isEmpty()) {
			LOGGER.error(Message.ENDPOINT_NULL.getMessage());
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, Message.ENDPOINT_NULL.getMessage());
		}

		url = url.replace(ConstantsDriver.REPLACE_METHOD, type);
		url = url.replace(ConstantsDriver.REPLACE_ACTION, action);

		if (!parameters.isEmpty()) {
			if (format.equals(ConstantsDriver.ATTRIBUTE_NORMAL)) {
				params.append(ConstantsDriver.SEPARADOR_NORMAL);
				for (int i = 0; i < parameters.size(); i++) {
					params.append(parameters.get(i).toString());
					if (i + 1 != parameters.size()) {
						params.append(ConstantsDriver.SEPARADOR_NORMAL);
					}
				}
			} else {
				params.append(ConstantsDriver.SEPARADOR_PARAM_STRING);
				for (int i = 0; i < parameters.size(); i++) {
					params.append(parameters.get(i).toString());
					if (i + 1 != parameters.size()) {
						params.append(ConstantsDriver.SEPARADOR_PARAM_STRING2);
					}
				}
			}
		}
		url = url.replace(ConstantsDriver.REPLACE_PARAMETERS, params);

		return url;
	}

	/**
	 * Method that allows to execute an operation for the ZeroBalanceDriver.
	 *
	 * @return TaskResponseType. The response given by the executed operation.
	 * @throws AdapterException
	 *             Thrown if a problem occurs during the operation.
	 */
	public abstract TaskResponseType execute() throws AdapterException;

	/**
	 * Sets the endpoint.
	 *
	 * @param endpoint
	 *            the new endpoint
	 */
	public void setEndpoint(String endpoint) {
		this.endpoint = endpoint;
	}
	
}
