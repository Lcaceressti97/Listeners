package hn.com.tigo.josm.drivers.as400.core;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.AS400DriverMessage;

/**
 * This operation is in charge of reading an indexed queue from AS400 system.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 9/05/2018 04:34:54 PM 2018
 */
public class IndexedQueueReaderOperation extends AbstractDriverIndexedQueue {

	/** Attribute that determine key. */
	private final String key;

	/**
	 * Instantiates a new indexed queue reader operation.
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
	 *            the queue lib name
	 * @param key
	 *            the key
	 * @throws AdapterException 
	 */
	public IndexedQueueReaderOperation(final String endPoint, final String user, final String password,
			final String queueName, final String queueLibName, final String key) throws AdapterException {
		super(endPoint, user, password, queueName, queueLibName);
		this.key = key;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.drivers.as400.core.AbstractDriverIndexedQueue#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		ParameterArray parameterArray = null;
		final String message = super.readQueue(key);
		if (message != null) {
			parameterArray = new ParameterArray();
			parameterArray.getParameter().add(super.getParameterType("RESULT", message));
			return super.getTaskResponseType(AS400DriverMessage.SUCCESS.getCode(),
					AS400DriverMessage.SUCCESS.getValue(), parameterArray);
		}
		return super.getTaskResponseType(AS400DriverMessage.NOT_FOUND.getCode(),
				AS400DriverMessage.NOT_FOUND.getValue(), parameterArray);
	}

}
