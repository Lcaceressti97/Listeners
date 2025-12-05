package hn.com.tigo.josm.orchestrator.adapter.cbs.mock;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.cbs.task.ChangeCustOfferingTask;

/**
 *  Mock for {@link ChangeCustOfferingMockTask.}
 * 
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version  1.0.0
 * @see 
 * @since 23/05/2018 02:59:04 PM 2018
 */
@WebService
@Stateless(mappedName = "ChangeCustOfferingMockTask")
public class ChangeCustOfferingMockTask extends ChangeCustOfferingTask implements Task {
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.cbs.task.ChangeCustOfferingTask#executeDriverTask(hn.com.tigo.josm.cbs.driver.core.CbsDriver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final CbsDriver driver) throws AdapterException {
		try {
			final MockTaskConfig dType = findMockTaskConfig(ChangeCustOfferingMockTask.class.getSimpleName());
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
