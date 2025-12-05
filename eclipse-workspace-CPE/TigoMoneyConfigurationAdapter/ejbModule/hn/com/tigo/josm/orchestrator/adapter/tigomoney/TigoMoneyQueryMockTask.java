package hn.com.tigo.josm.orchestrator.adapter.tigomoney;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.tigomoneyconfiguration.core.TigoMoneyConfiguration;

import javax.ejb.Stateless;
import javax.jws.WebService;

/**
 * The class TigoMoneyQueryMockTask simulate an execution of TigoMoneyQueryTask with delay time execution (For test purposes).
 *
 * @author Carlos Bejarano, Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.0
 * @since Apr 15, 2016
 */
@WebService
@Stateless(mappedName = "TigoMoneyQueryMockTask")
public class TigoMoneyQueryMockTask extends TigoMoneyQueryTask implements Task {

	/**
	 * Main method responsible to execute the TigoMoney task.
	 * @param driver the new driver.
	 * @return the task response type.
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(final TigoMoneyConfiguration driver) throws AdapterException {
		final MockTaskConfig mockConfig = findMockTaskConfig(TigoMoneyQueryMockTask.class.getSimpleName());
		return ResponseMock.responseMock(mockConfig);
	}
}