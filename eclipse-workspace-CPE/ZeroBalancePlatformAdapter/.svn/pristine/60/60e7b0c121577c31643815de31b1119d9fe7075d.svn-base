package hn.com.tigo.josm.orchestrator.adapter.zerobalance.mock;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zbp.ZeroBalancePlatformGetAllScoringTask;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.ZeroBalanceDriver;

/**
 * GetAllScoringMockTask.
 * Mock class for GetAllScoringTask.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 07/06/2018
 */
@WebService
@Stateless(mappedName = "ZeroBalancePlatformGetAllScoringMockTask")
public class ZeroBalancePlatformGetAllScoringMockTask extends ZeroBalancePlatformGetAllScoringTask implements Task{
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.zbp.GetAllScoringTask#executeDriverTask(hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.ZeroBalanceDriver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final ZeroBalanceDriver driver) throws AdapterException {
		final MockTaskConfig mockConfig = findMockTaskConfig(ZeroBalancePlatformGetAllScoringMockTask.class.getSimpleName());
		return ResponseMock.responseMock(mockConfig);
	}

}
