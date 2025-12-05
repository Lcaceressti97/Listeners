package hn.com.tigo.josm.orchestrator.adapter.rnp.tasks;

import java.util.concurrent.ExecutorService;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.adapter.task.TaskExecutor;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.rnp.RNPDriver;

/**
 * The RnpGetInformationMockTask is a class that simules any call to web service
 * or RMI service to RnpGetInformationTask.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 24/05/2019
 */
@WebService
@Stateless(mappedName = "RnpGetInformationMockTask")
public class RnpGetInformationMockTask extends RnpGetInformationTask implements Task {

	/**
	 * Mock method responsible to execute RnpGetInformationMockTask.
	 *
	 * @param taskType
	 *            the request type instance for communication with the
	 *            implementation tasks
	 * @return the task response type
	 * @throws AdapterException
	 *             the {@link AdapterException} it's throw by the method when it
	 *             catch the await termination of the {@link ExecutorService} or
	 *             when the thread of the {@link TaskExecutor} it is interrupted or
	 *             if the task it's which throws the exception:
	 * @see AdapterException
	 */
	@Override
	protected TaskResponseType executeDriverTask(final RNPDriver driver) throws AdapterException {
		final MockTaskConfig mockConfig = findMockTaskConfig(RnpGetInformationMockTask.class.getSimpleName());
		return ResponseMock.responseMock(mockConfig);
	}

}
