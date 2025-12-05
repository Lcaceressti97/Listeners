package hn.com.tigo.josm.orchestrator.adapter.rnp.tasks;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.rnp.constants.RnpAdapterConstants;


/**
 * The Class ResponseMock generates responses for mock task classes.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 22/05/2019
 */
public final class ResponseMock {
	
	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(ResponseMock.class);
	
	/**
	 * Attribute that determine the value of JSON_OUT.
	 */
	private static final String JSON_OUT = "{\"idNumber\":\"0801198716839\",\"firstName\":\"JESUS\",\"middleName\":\"RIGOBERTO\",\"firstLastName\":\"ESTRADA\",\"secondLastName\":\"URRUTIA\",\"birthdayDate\":\"1987-08-22T00:00:00-06:00\",\"gender\":\"1\",\"token\":\"16891338\",\"errorCode\":\"SUCCESS\",\"errorText\":\"Consulta exitosa\",\"errorOccured\":\"0\"}";
	
	/**
	 * Instantiates a new response mock.
	 */
	private ResponseMock() {
		
	}

	/**
	 * This method generates the simulated response for all tasks.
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
			response.setResponseDescription("SUCCESS");
			final ParameterArray parameterArray = new ParameterArray();
			final ParameterType parameterType = new ParameterType();
			parameterType.setName(RnpAdapterConstants.JSON_RESPONSE);
			parameterType.setValue(JSON_OUT);
			parameterArray.getParameter().add(parameterType);
			response.setParameters(parameterArray);
		} catch (InterruptedException e) {
			LOGGER.warn(e.getMessage(), e);
			Thread.currentThread().interrupt();
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, e.getMessage(), e);
		}
		return response;
	}

}
