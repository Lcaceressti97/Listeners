package hn.com.tigo.josm.orchestrator.adapter.pretups;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.pretups.driver.core.PretupsDriver;

/**
 * The Class PretupsTask is used to execute the method PretupsApplyRechargeMockTask (PretupsDriver)
 * The response is an error or Sucess: Code , Description and parameters(Name:returnValue , Value: NUMBER).
 *
 * @author erick.rapalo
 * @version 1.0.0
 * @since Aug 22, 2016
 */
@WebService
@Stateless(mappedName = "PretupsApplyRechargeMockTask")
public class PretupsApplyRechargeMockTask extends ApplyRechargeTask implements Task {
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.pretups.ApplyRechargeTask#executeDriverTask(hn.com.tigo.josm.orchestrator.pretups.driver.core.PretupsDriver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final PretupsDriver driver) throws AdapterException {
		final MockTaskConfig mockConfig = findMockTaskConfig(PretupsApplyRechargeMockTask.class.getSimpleName());
		return ResponseMock.responseMock(mockConfig);
	}
	
}
