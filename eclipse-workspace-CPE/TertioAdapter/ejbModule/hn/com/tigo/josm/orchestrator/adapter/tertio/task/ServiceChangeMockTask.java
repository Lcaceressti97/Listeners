package hn.com.tigo.josm.orchestrator.adapter.tertio.task;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.core.TertioDriver;

/**
 * This class is mockTask for ServiceChangeTask, ServiceChangeMockTask.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 07:35:55 PM 2019
 */
@WebService
@Stateless(mappedName = "ServiceChangeMockTask")
public class ServiceChangeMockTask extends ServiceChangeTask implements Task {

	
	/** (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.tertio.task.ServiceChangeTask#executeDriverTask(hn.com.tigo.josm.orchestrator.adapter.tertio.driver.core.TertioDriver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final TertioDriver driver) throws AdapterException {
		final MockTaskConfig mockConfig = findMockTaskConfig(ServiceChangeMockTask.class.getSimpleName());
		return ResponseMock.responseMock(mockConfig);
	}

}
