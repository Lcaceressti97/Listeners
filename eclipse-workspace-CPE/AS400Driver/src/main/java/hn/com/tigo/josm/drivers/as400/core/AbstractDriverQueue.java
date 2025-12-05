/**
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.drivers.as400.core;

import java.io.IOException;

import org.apache.log4j.Logger;

import com.ibm.as400.access.AS400;
import com.ibm.as400.access.AS400SecurityException;
import com.ibm.as400.access.DataQueue;
import com.ibm.as400.access.DataQueueEntry;
import com.ibm.as400.access.ErrorCompletingRequestException;
import com.ibm.as400.access.IllegalObjectTypeException;
import com.ibm.as400.access.ObjectDoesNotExistException;

import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * The Class AbstractDriverIndexedQueue expose the execute method that concrete classes whose
 * can inherited and use it for reading and writing queues.
 *
 * @author Harold Castillo
 * @version 1.0.0
 * @since 9/05/2018 04:38:06 PM
 */
public abstract class AbstractDriverQueue {
	
	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(AbstractDriverQueue.class);
	
	/** The Constant PATH of the queue. */
	private static final String PATH = "/QSYS.LIB/%1s.LIB/%2s.DTAQ";

	/** Attribute that determine config. */
	protected final ExchangeAS400Request config;
	
	/** Attribute that determine values. */
	protected final String[] values;				

	/** The {@link AS400 } instance. */
	private AS400 as400;
	
	/**
	 * Instantiates a new abstract driver queue.
	 *
	 * @param endPoint the end point
	 * @param user the user
	 * @param password the password
	 * @param queueName the queue name
	 * @param queueLibName the queue library name
	 */
	public AbstractDriverQueue(final ExchangeAS400Request config, final String... values) {
		super();
		this.config = config;
		this.values = values;
		this.as400 = new AS400(this.config.getQueueIPAddress(), this.config.getQueueUser(), this.config.getQueuePassword());
	}

	/**
	 * Open queue.
	 *
	 * @return the data queue
	 * @throws AdapterException the adapter exception
	 */
	private DataQueue openQueue() throws AdapterException {
        if (!as400.isConnected()) {
            try {
				as400.connectService(AS400.DATAQUEUE);
			} catch (AS400SecurityException | IOException e) {
				LOGGER.error(e.getMessage());
				throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, e.getMessage());
			}
        }
       return new DataQueue(as400, String.format(PATH, this.config.getQueueLibName(), this.config.getQueueName()));
    }
	
	/**
	 * Read queue.
	 *
	 * @return the string
	 * @throws AdapterException the adapter exception
	 */
	protected String readQueue() throws AdapterException {
		String result = null;
		final DataQueue queue = openQueue();
		try {
			final DataQueueEntry entity = queue.read();
			if (entity != null) {
				result = entity.getString();
			}
		} catch (AS400SecurityException | ErrorCompletingRequestException | IOException | IllegalObjectTypeException
				| InterruptedException | ObjectDoesNotExistException e) {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		} finally {
			as400.disconnectService(AS400.DATAQUEUE);
		}
		return result;
	}
	
	/**
	 * Write queue.
	 *
	 * @param data the data
	 * @throws AdapterException the adapter exception
	 */
	protected void writeQueue(final String data) throws AdapterException {
		final DataQueue queue = openQueue();
		try {
			queue.write(data);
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
	 * Execute read and write operations over AS400 queues.
	 *
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public abstract TaskResponseType execute() throws AdapterException;

}
