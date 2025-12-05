package hn.com.tigo.josm.orchestrator.adapter.calllocking;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.calllocking.driver.core.CallLockingDriver;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
/**
 * The class GetAllNumberListMockTask contains contains objects that mimic the
 * behavior of the GetAllNumberListTask operation in a controlled manner by
 * getting a JSON with a list of blocked numbers, for callLocking-adapter
 * project.
 *
 * @author HectorFernando <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 01-sep-2017
 */
@WebService
@Stateless(mappedName = "GetAllNumberListMockTask")
public class GetAllNumberListMockTask extends GetAllNumberListTask implements Task {

	/**
	 * Instantiates a new gets the all number list mock task.
	 */
	public GetAllNumberListMockTask() {
		super();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.calllocking.GetAllNumberListTask#executeDriverTask(hn.com.tigo.josm.calllocking.driver.core.CallLockingDriver)
	 */
	protected TaskResponseType executeDriverTask(final CallLockingDriver driver) throws AdapterException {
		final MockTaskConfig mockConfig = findMockTaskConfig(GetAllNumberListMockTask.class.getSimpleName());
		return ResponseMock.responseMock(mockConfig);
	}

}
