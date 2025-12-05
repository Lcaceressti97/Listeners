package hn.com.tigo.josm.orchestrator.adapter.cbs.mock;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.cbs.task.AddGroupMemberTask;

/**
 * Mock for {@link AddGroupMemberTask}
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version  1.0.0
 * @see
 * @since 3/05/2018 11:21:31 AM 2018
 */
@WebService
@Stateless(mappedName = "AddGroupMemberMockTask")
public class AddGroupMemberMockTask extends AddGroupMemberTask implements Task {

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.orchestrator.adapter.cbs.task.AddChangeOfferingPropertyTask#
	 * executeDriverTask(hn.com.tigo.josm.cbs.driver.core.CbsDriver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final CbsDriver driver) throws AdapterException {
		try {
			final MockTaskConfig dType = findMockTaskConfig(AddGroupMemberMockTask.class.getSimpleName());
			if (dType != null) {
				LOGGER.info("Executing mock task with delay of: " + dType.getTaskDelay());
				Thread.sleep(dType.getTaskDelay());
			}
			
		} catch (InterruptedException ex) {
			LOGGER.error(ex.getMessage(), ex);
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, ex.getMessage(), ex);
		}
		return ResponseMock.responseMock();
	}
}
