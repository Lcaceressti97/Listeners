package hn.com.tigo.josm.orchestrator.adapter.calllocking;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.calllocking.driver.core.CallLockingDriver;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * The class UnlockNumberListMockTask contains objects that mimic the behavior
 * of the UnlockNumberListTask operation in a controlled manner by displaying a
 * successful response when unlocking a subscriber in the TGU and SPS domains.
 *
 * @author HectorFernando <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 01-sep-2017
 */
@WebService
@Stateless(mappedName = "UnlockNumberListMocktTask")
public class UnlockNumberListMockTask extends UnlockNumberListTask implements Task {
	
	/**
	 * Instantiates a new unlock number list mock task.
	 */
	public UnlockNumberListMockTask() {
		super();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.calllocking.UnlockNumberListTask#executeDriverTask(hn.com.tigo.josm.calllocking.driver.core.CallLockingDriver)
	 */
	protected TaskResponseType executeDriverTask(final CallLockingDriver driver) throws AdapterException {
		final MockTaskConfig mockConfig = findMockTaskConfig(UnlockNumberListMockTask.class.getSimpleName());
		return ResponseMock.responseMock(mockConfig);
	}
}
