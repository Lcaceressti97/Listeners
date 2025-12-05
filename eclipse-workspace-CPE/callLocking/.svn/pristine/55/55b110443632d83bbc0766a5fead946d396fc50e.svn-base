package hn.com.tigo.josm.orchestrator.adapter.calllocking;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.calllocking.driver.core.CallLockingDriver;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * The class GetListByNumberMockTask contains objects that mimic the behavior of
 * the GetListByNumberTask operation in a controlled way the attributes of a
 * blocked subscriber for the TGU and SPS domain.
 *
 * @author HectorFernando <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 01-sep-2017
 */
@WebService
@Stateless(mappedName = "GetListByNumberMockTask")
public class GetListByNumberMockTask extends GetListByNumberTask implements Task {


	/**
	 * Instantiates a new get list by number mock task.
	 */
	public GetListByNumberMockTask() {
		super();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.calllocking.GetListByNumberTask#executeDriverTask(hn.com.tigo.josm.calllocking.driver.core.CallLockingDriver)
	 */
	protected TaskResponseType executeDriverTask(final CallLockingDriver driver) throws AdapterException {
		final MockTaskConfig mockConfig = findMockTaskConfig(GetListByNumberMockTask.class.getSimpleName());
		return ResponseMock.responseMock(mockConfig);
	}
}
