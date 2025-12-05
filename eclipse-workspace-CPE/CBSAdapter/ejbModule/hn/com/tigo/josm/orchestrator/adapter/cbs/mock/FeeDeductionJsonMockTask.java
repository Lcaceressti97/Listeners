package hn.com.tigo.josm.orchestrator.adapter.cbs.mock;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.cbs.task.FeeDeductionJsonTask;
import hn.com.tigo.josm.orchestrator.adapter.cbs.task.FeeDeductionTask;

/**
 * Mock for {@link FeeDeductionJsonMockTask} .
 *
 * @author Cindy Sarahi Lopez Argueta <mailto:csargueta@stefanini.com />
 * @version 
 * @see 
 * @since 10-22-2018 05:10:06 PM 2018
 */
@WebService
@Stateless(mappedName = "FeeDeductionJsonMockTask")
public class FeeDeductionJsonMockTask extends FeeDeductionJsonTask implements Task{

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeTask(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	public TaskResponseType executeTask(TaskRequestType arg0) throws AdapterException {
		try {
			final MockTaskConfig dType = findMockTaskConfig(FeeDeductionJsonMockTask.class.getSimpleName());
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
