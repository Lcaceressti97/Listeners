/**
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.drivers.as400.core;

import java.io.IOException;

import org.apache.log4j.Logger;

import com.ibm.as400.access.AS400;
import com.ibm.as400.access.AS400SecurityException;
import com.ibm.as400.access.ErrorCompletingRequestException;
import com.ibm.as400.access.IllegalObjectTypeException;
import com.ibm.as400.access.KeyedDataQueue;
import com.ibm.as400.access.KeyedDataQueueEntry;
import com.ibm.as400.access.ObjectDoesNotExistException;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.drivers.as400.dto.KeyOrder;

/**
 * The Class AbstractDriverIndexedQueue expose the execute method that concrete
 * classes whose can inherited and use it for reading and writing indexed queue.
 *
 * @author Harold Castillo
 * @version 1.0.0
 * @since 9/05/2018 04:35:56 PM
 */
public abstract class AbstractDriverIndexedQueue {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(AbstractDriverIndexedQueue.class);

	/** The Constant PATH of the queue. */
	private static final String PATH = "/QSYS.LIB/%1s.LIB/%2s.DTAQ";

	/** The queue end point. */
	private final String endPoint;

	/** The authentication user. */
	private final String user;

	/** The authentication password. */
	private final String password;

	/** The queue name. */
	private final String queueName;

	/** The queue library name. */
	private final String queueLibName;

	/** The {@link AS400 } instance. */
	private AS400 as400;

	/**
	 * Instantiates a new abstract driver indexed queue.
	 *
	 * @param endPoint
	 *            the end point
	 * @param user
	 *            the user
	 * @param password
	 *            the password
	 * @param queueName
	 *            the queue name
	 * @param queueLibName
	 *            the queue library name
	 * @throws AdapterException 
	 */
	public AbstractDriverIndexedQueue(final String endPoint, final String user, final String password,
			final String queueName, final String queueLibName) throws AdapterException {
		this.endPoint = validateParameter("EndPoint", endPoint);
		this.user = validateParameter("User",user);
		this.password = validateParameter("Password",password);
		this.queueName = validateParameter("QueueName",queueName);
		this.queueLibName = validateParameter("QueueLibraryName",queueLibName);
		this.as400 = new AS400(this.endPoint, this.user, this.password);
	}

	/**
	 * Open a connection queue.
	 *
	 * @return the keyed data queue
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private KeyedDataQueue openQueue() throws AdapterException {
		if (!as400.isConnected()) {
			try {
				as400.connectService(AS400.DATAQUEUE);
			} catch (AS400SecurityException | IOException e) {
				LOGGER.error(e.getMessage());
				throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, e.getMessage());
			}
		}
		return new KeyedDataQueue(as400, String.format(PATH, queueLibName, queueName));
	}

	/**
	 * Read a queue by index key.
	 *
	 * @param key
	 *            the key
	 * @return the string
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected String readQueue(String key) throws AdapterException {
		String result = null;
		KeyedDataQueue queue = openQueue();
		try {
			final KeyedDataQueueEntry entity = queue.read(key, 0, KeyOrder.GE.name());
			if (entity != null) {
				result = entity.getString();
			}
		} catch (AS400SecurityException | ErrorCompletingRequestException | IOException | IllegalObjectTypeException
				| InterruptedException | ObjectDoesNotExistException e) {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		} finally {

			if (queue != null) {
				as400.disconnectService(AS400.DATAQUEUE);
				queue = null;
			}

		}
		return result;
	}

	/**
	 * Write a indexed queue.
	 *
	 * @param key
	 *            the key
	 * @param data
	 *            the data
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected void writeQueue(final String key, final String data) throws AdapterException {
		final KeyedDataQueue queue = openQueue();
		try {
			queue.write(key, data);
		} catch (AS400SecurityException | ErrorCompletingRequestException | IOException | IllegalObjectTypeException
				| InterruptedException | ObjectDoesNotExistException e) {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		} finally {
			as400.disconnectService(AS400.DATAQUEUE);
		}
	}

	/**
	 * Gets the parameter type.
	 *
	 * @param name
	 *            the name
	 * @param value
	 *            the value
	 * @return the parameter type
	 */
	protected ParameterType getParameterType(final String name, final String value) {
		final ParameterType parameter = new ParameterType();
		parameter.setName(name);
		parameter.setValue(value);
		return parameter;
	}

	/**
	 * Gets the task response type.
	 *
	 * @param code
	 *            the code
	 * @param description
	 *            the description
	 * @param parameterArray
	 *            the parameter array
	 * @return the task response type
	 */
	protected TaskResponseType getTaskResponseType(final String code, final String description,
			final ParameterArray parameterArray) {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(Integer.parseInt(code));
		response.setResponseDescription(description);
		response.setParameters(parameterArray);
		return response;
	}
	
	public String validateParameter(String name, String param) throws AdapterException {

		if (param == null || param.isEmpty()) {
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
					String.format("Configuration parameter %s it is empty or null", name));
		}

		return param;
	}

	/**
	 * Execute read and write operations over AS400 indexed queues.
	 *
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public abstract TaskResponseType execute() throws AdapterException;

	/**
	 * Gets the end point.
	 *
	 * @return the end point
	 */
	public String getEndPoint() {
		return endPoint;
	}

	/**
	 * Gets the user.
	 *
	 * @return the user
	 */
	public String getUser() {
		return user;
	}

	/**
	 * Gets the password.
	 *
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * Gets the queue name.
	 *
	 * @return the queue name
	 */
	public String getQueueName() {
		return queueName;
	}

	/**
	 * Gets the queue library name.
	 *
	 * @return the queue library name
	 */
	public String getQueueLibName() {
		return queueLibName;
	}

}
