package hn.com.tigo.josm.orchestrator.adapter.siebel.mock;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.siebel.common.SiebelAdapterConstant;

/**
 * ResponseMock.
 * This class generates responses for mock task classes.
 *
 * @author David Diaz
 * @since 11/05/2018 2:37 P.M.
 * @version 1.0
 */
public final class ResponseMock {

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(ResponseMock.class);
	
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
	public static TaskResponseType responseMock(final MockTaskConfig mockConfig ) throws AdapterException {
		TaskResponseType response = null;
		
		try {
			if (mockConfig != null) {
				LOGGER.info("Executing mock task with delay of: " + mockConfig.getTaskDelay());
				final long delay = mockConfig.getTaskDelay();
				Thread.sleep(delay);
			}
			response = new TaskResponseType();
			response.setResponseCode(SiebelAdapterConstant.CODE_EXITO);
			response.setResponseDescription(SiebelAdapterConstant.RESPONSE);
		} catch (InterruptedException ex) {
			LOGGER.error(ex.getMessage(), ex);
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, ex.getMessage(), ex);
		}

		return response;
	}

}
