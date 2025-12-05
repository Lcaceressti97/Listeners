package hn.com.tigo.josm.drivers.as400.core;

import static hn.com.tigo.josm.drivers.as400.AS400DriverMessage.SUCCESS;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * This operation is in charge of reading a non indexed queue from AS400 system.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 9/05/2018 04:36:54 PM 2018
 */
public class QueueReaderOperation extends AbstractDriverQueue {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(QueueReaderOperation.class);

	/**
	 * Instantiates a new exchange AS 400 reader operation.
	 *
	 * @param config
	 *            the config
	 */
	public QueueReaderOperation(final ExchangeAS400Request config) {
		super(config);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.drivers.as400.core.AbstractDriverQueue#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(Integer.parseInt(SUCCESS.getCode()));
		response.setResponseDescription(SUCCESS.getValue());
		
		final ParameterArray params = new ParameterArray();

		final String separator = "\\" + config.getQueueSplit();
		final String[] queueDefinition = config.getQueueDefinition().split(separator);

		LOGGER.info("Reading Queue (" + config.getQueueName() + ") AS400");
		final String queue = readQueue();

		if (queue != null) {
			final String[] queueResult = queue.split(separator);

			if (queueResult.length > 0) {
				for (int i = 0; i < queueDefinition.length; i++) {
					if (i > (queueResult.length - 1)) {
						break;
					}

					params.getParameter().add(getParameterType(queueDefinition[i], queueResult[i]));
				}
			}
		} else {
			params.getParameter().add(getParameterType("Trama", ""));
		}

		LOGGER.info("Queue " + config.getQueueName() + "Processed.");

		if (!params.getParameter().isEmpty()) {
			response.setParameters(params);
		}
		return response;
	}

}
