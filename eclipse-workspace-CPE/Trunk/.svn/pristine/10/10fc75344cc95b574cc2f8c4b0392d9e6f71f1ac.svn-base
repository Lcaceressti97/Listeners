package hn.com.tigo.josm.orchestrator.adapter.siebel.mock;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.cpe.siebel.driver.core.SiebelDriver;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.siebel.task.SiebelGetPersonalInformationTask;

/**
 * Mock for {@link SiebelGetPersonalInformationTask}.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-05-2019 11:42:48 AM 2019
 */
@WebService
@Stateless(mappedName = "SiebelGetPersonalInformationMockTask")
public class SiebelGetPersonalInformationMockTask extends SiebelGetPersonalInformationTask implements Task {

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.siebel.task.SiebelGetPersonalInformationTask#executeDriverTask(hn.com.tigo.cpe.siebel.driver.core.SiebelDriver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final SiebelDriver driver) throws AdapterException {
		final MockTaskConfig mockConfig = findMockTaskConfig(
				SiebelGetPersonalInformationMockTask.class.getSimpleName());
		return ResponseMock.responseMock(mockConfig);
	}
}
