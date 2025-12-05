package hn.com.tigo.josm.orchestrator.adapter.zerobalance.mock;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.constants.Parameter;

/**
 * ResponseMock.
 * This class generates responses for mock task classes.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 07/06/2018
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
	 * Response Mock for all Tasks.
	 * 
	 * @param mockConfig
	 *			Configuration needed for the mock response.
	 * @return TaskResponseType
	 * 			Response given by the executed task.
	 * @throws AdapterException 
	 * 			Thrown by InterruptedException: If any thread has interrupted the current thread.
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
			response.setResponseDescription(Parameter.SUCCESS.getValue());
		} catch (InterruptedException ex) {
			LOGGER.error(ex.getMessage(), ex);
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, ex.getMessage(), ex);
		}
		return response;
	}

}
