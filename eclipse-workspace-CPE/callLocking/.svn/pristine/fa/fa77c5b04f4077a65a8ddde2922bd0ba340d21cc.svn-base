package hn.com.tigo.josm.orchestrator.adapter.calllocking;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * This class is used for the proper use of the mock.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 27/08/2018 10:02:02 AM 2018
 */
public final class ResponseMock {

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(ResponseMock.class);

	/**
	 * Instantiates a new response mock.
	 */
	private ResponseMock() {

	}

	/**
	 * Response mock.
	 *
	 * @param mockConfig
	 *            the mock config
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public static TaskResponseType responseMock(final MockTaskConfig mockConfig) throws AdapterException {
		TaskResponseType response = null;
		try {
			if (mockConfig != null) {
				LOGGER.info("Executing mock task with delay of: " + mockConfig.getTaskDelay());
				final long delay = mockConfig.getTaskDelay();
				Thread.sleep(delay);
			}
			response = new TaskResponseType();
			response.setResponseCode(0);
			response.setResponseDescription("SUCCESS");
		} catch (InterruptedException ex) {
			LOGGER.error(ex.getMessage(), ex);
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, ex.getMessage(), ex);
		}
		return response;
	}

}
