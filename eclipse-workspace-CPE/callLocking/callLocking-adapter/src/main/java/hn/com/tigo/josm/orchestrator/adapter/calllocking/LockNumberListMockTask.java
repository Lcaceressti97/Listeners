package hn.com.tigo.josm.orchestrator.adapter.calllocking;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.calllocking.driver.core.CallLockingDriver;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * The class LockNumberListMockTask contains objects that mimic the behavior of
 * the LockNumberListTask operation in a controlled manner by displaying a
 * successful response by blocking a subscriber in the TGU and SPS domains.
 *
 * @author HectorFernando <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 01-sep-2017
 */
@WebService
@Stateless(mappedName = "LockNumberListMockTask")
public class LockNumberListMockTask extends LockNumberListTask implements Task {

	/**
	 * Instantiates a new lock number list mock task.
	 */
	public LockNumberListMockTask() {
		super();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.calllocking.LockNumberListTask#executeDriverTask(hn.com.tigo.josm.calllocking.driver.core.CallLockingDriver)
	 */
	protected TaskResponseType executeDriverTask(final CallLockingDriver driver) throws AdapterException {
		final MockTaskConfig mockConfig = findMockTaskConfig(LockNumberListMockTask.class.getSimpleName());
		return ResponseMock.responseMock(mockConfig);
	}

}
