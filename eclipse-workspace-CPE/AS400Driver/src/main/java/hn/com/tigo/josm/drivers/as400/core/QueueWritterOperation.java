package hn.com.tigo.josm.drivers.as400.core;

import static hn.com.tigo.josm.drivers.as400.AS400DriverMessage.SUCCESS;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * This operation is in charge of writing a non indexed queue from AS400 system.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 9/05/2018 04:39:30 PM 2018
 */
public class QueueWritterOperation extends AbstractDriverQueue {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(QueueWritterOperation.class);

	/**
	 * Instantiates a new exchange AS 400 writter operation.
	 *
	 * @param config
	 *            the config
	 * @param listQueueParameters
	 *            the values
	 */
	public QueueWritterOperation(final ExchangeAS400Request config, final String... listQueueParameters) {
		super(config, listQueueParameters);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.drivers.as400.core.AbstractDriverQueue#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		LOGGER.info("Inserting in Queue (" + config.getQueueName() + ") AS400");

		this.writeQueue(generateString(config.getQueueSplit().charAt(0), values));

		LOGGER.info("Queue Processed.");

		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(Integer.parseInt(SUCCESS.getCode()));
		response.setResponseDescription(SUCCESS.getValue());
		return response;
	}

	/**
	 * Generate string value to write in the AS400 queue.
	 *
	 * @param separator
	 *            the separator
	 * @param values
	 *            the values
	 * @return the string
	 */
	private String generateString(final char separator, final String... values) {
		String result = "";
		final StringBuilder stringBuilder = new StringBuilder();
		for (String s : values) {
			stringBuilder.append(s);
			stringBuilder.append(separator);
		}

		if (!stringBuilder.toString().isEmpty()) {
			if (stringBuilder.toString().length() > 0
					&& stringBuilder.toString().charAt(stringBuilder.toString().length() - 1) == separator) {
				result = stringBuilder.toString().substring(0, stringBuilder.toString().length() - 1);
			}
		}

		return result;
	}

}
