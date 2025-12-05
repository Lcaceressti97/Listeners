package hn.com.tigo.josm.drivers.as400.core;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.AS400DriverMessage;

/**
 * This operation is in charge of writing an indexed queue from AS400 system.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 9/05/2018 04:36:05 PM 2018
 */
public class IndexedQueueWritterOperation extends AbstractDriverIndexedQueue {

	/** Attribute that determine key. */
	private final String key;

	/** Attribute that determine data. */
	private final String data;

	/**
	 * Instantiates a new indexed queue writter operation.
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
	 * @param data
	 *            the data
	 * @throws AdapterException 
	 */
	public IndexedQueueWritterOperation(final String endPoint, final String user, final String password,
			final String queueName, final String queueLibName, final String key, final String data) throws AdapterException {
		super(endPoint, user, password, queueName, queueLibName);
		this.key = key;
		this.data = data;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.drivers.as400.core.AbstractDriverIndexedQueue#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		super.writeQueue(key, data);
		final ParameterArray parameterArray = new ParameterArray();
		return super.getTaskResponseType(AS400DriverMessage.SUCCESS.getCode(), AS400DriverMessage.SUCCESS.getValue(),
				parameterArray);
	}

}
