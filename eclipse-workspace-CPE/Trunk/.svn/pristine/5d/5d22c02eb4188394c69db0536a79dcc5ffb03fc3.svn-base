package hn.com.tigo.josm.orchestrator.adapter.siebel.mock;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.cpe.siebel.driver.core.SiebelDriver;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.siebel.task.SiebelGetScoringTask;

/**
 * Mock for {@link SiebelAssetManagementUpdateMockTask}.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-22-2019 02:28:06 AM 2019
 */
@WebService
@Stateless(mappedName = "SiebelAssetManagementUpdateMockTask")
public class SiebelAssetManagementUpdateMockTask extends SiebelGetScoringTask implements Task {

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.orchestrator.adapter.siebel.task.SiebelGetScoringTask#
	 * executeDriverTask(hn.com.tigo.cpe.siebel.driver.core.SiebelDriver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final SiebelDriver driver) throws AdapterException {
		final MockTaskConfig mockConfig = findMockTaskConfig(SiebelAssetManagementUpdateMockTask.class.getSimpleName());
		return ResponseMock.responseMock(mockConfig);
	}

}
