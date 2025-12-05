package hn.com.tigo.amsys.core;

import java.util.HashMap;
import java.util.Map;

import javax.xml.soap.SOAPException;

import org.apache.log4j.Logger;

import hn.com.tigo.amsys.common.AmsysParameters;
import hn.com.tigo.amsys.operations.AmsysNotificationOperation;
import hn.com.tigo.amsys.util.AmsysConstantsDriver;
import hn.com.tigo.josm.common.adapter.config.AdapterConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * The Class AmsysDriver is a Driver Project which contains objects based on
 * Webservices objects and is used to create an object to invoke
 * http://192.168.164.142:8011/enterprise/amsysLowProcess/lowProcessService/v1?wsdl
 * service. The principal tasks used are AmsysLowProcessTask
 * 
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 12/16/2016
 */
public class AmsysDriver {

	/** Attribute that determine the Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(AmsysDriver.class);

	/** Attribute that determine httpActive. */
	private final HttpAmsys amsysLowProcess;

	/** Attribute that determine httpInactive. */
	private final HttpAmsys activationsServices;

	/** Attribute that determine serviceSession. */
	private final ServiceSession serviceSession;

	/** Attribute that determine configuration. */
	private final AdapterConfig configuration;

	/**
	 * Instantiates a new amsys driver.
	 *
	 * @param configuration
	 *            the configuration
	 * @param serviceSession
	 *            the service session
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public AmsysDriver(final AdapterConfig configuration, final ServiceSession serviceSession) throws AdapterException {

		final Map<String, String> httpProperties = new HashMap<String, String>();
		httpProperties.put("Connection", "Keep-Alive");

		this.serviceSession = serviceSession;
		this.configuration = configuration;
		this.validateConfig();
		try {			
			this.amsysLowProcess = new HttpAmsys(
					configuration.getDriverConfig().getConnections().get(AmsysParameters.AMSYS_LOW_PROCESS.getValue())
							.getParameters().get(AmsysParameters.ENDPOINT.getValue()),
					httpProperties);
			this.activationsServices = new HttpAmsys(configuration.getDriverConfig().getConnections()
					.get(AmsysParameters.ACTIVATIONS_SERVICES.getValue()).getParameters()
					.get(AmsysParameters.ENDPOINT.getValue()), httpProperties);
		} catch (SOAPException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}

	}

	/**
	 * method of connection with the database, returns exception in case of failure.
	 *
	 * @param operation
	 *            the operation
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public TaskResponseType execute(final AbstractDBDriver operation) throws AdapterException {
		SessionBase sessionBase;
		try {
			if (operation instanceof AmsysNotificationOperation) {
				sessionBase = this.serviceSession.getSessionBase(AmsysConstantsDriver.NOTIFICATION_DATASOURCE);
			} else {
				sessionBase = this.serviceSession.getSessionBase(AmsysConstantsDriver.AMSYS_DATASOURCE);
			}

			operation.setSessionBase(sessionBase);
			operation.setWithSchema(this.configuration.getDriverConfig().getConnections().get("Schema").getParameters()
					.get("withSchema"));
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.SESSION_ERROR, e.getMessage());
		}

		return operation.execute();
	}

	/**
	 * HTTP services activation method.
	 *
	 * @param operation
	 *            the operation
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public TaskResponseType execute(final AbstractHttpDriver<?> operation) throws AdapterException {
		operation.setActivationsServices(this.activationsServices);
		operation.setAmsysLowProcess(this.amsysLowProcess);
		operation.setConnections(this.configuration.getDriverConfig().getConnections());
		return operation.execute();
	}

	/**
	 * Validate config.
	 *
	 * @throws AdapterException the adapter exception
	 */
	private void validateConfig() throws AdapterException {
		if (!this.configuration.getDriverConfig().getConnections()
				.containsKey(AmsysParameters.AMSYS_LOW_PROCESS.getValue())
				|| !this.configuration.getDriverConfig().getConnections()
						.containsKey(AmsysParameters.ACTIVATIONS_SERVICES.getValue())) {
			final String message = "The configuration JSON is not correct.";
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.SESSION_ERROR, message);
		}
	}

}
