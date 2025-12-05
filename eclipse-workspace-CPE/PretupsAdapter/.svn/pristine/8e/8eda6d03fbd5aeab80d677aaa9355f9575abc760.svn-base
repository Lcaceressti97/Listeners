package hn.com.tigo.josm.orchestrator.adapter.pretups;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.pretups.driver.core.PretupsDriver;

/**
 * The Class PretupsTask is used to execute the method PretupsGetBalancePretupsMockTask (PretupsDriver)
 * The response is an error or Sucess: Code , Description and parameters(Name:returnValue , Value: NUMBER)..
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 2.0.0
 * @see 
 * @since 01-08-2019 06:00:00 PM 2019
 */
@WebService
@Stateless(mappedName = "GetBalancePretupsMockTask")
public class GetBalancePretupsMockTask extends GetBalancePretupsTask implements Task {

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.pretups.GetBalancePretupsTask#executeDriverTask(hn.com.tigo.josm.orchestrator.pretups.driver.core.PretupsDriver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final PretupsDriver driver) throws AdapterException {
		final MockTaskConfig mockConfig = findMockTaskConfig(GetBalancePretupsMockTask.class.getSimpleName());
		return ResponseMock.responseMock(mockConfig);
	}

}
