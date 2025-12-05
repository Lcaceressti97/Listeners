package hn.com.tigo.josm.orchestrator.adapter.cbs.mock;

import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.cbs.task.QueryCustomerInfoBySusbKeyTask;

/**
 * Mock for {@link QueryCustomerInfoBySusbKeyTask}
 *
 * @author Hector Sabillon
 * @author Harold Castillo
 * 
 * @version 1.0.0
 * @since 19/06/2017
 */
@WebService
@Stateless(mappedName = "QueryCustomerInfoBySusbKeyMockTask")
public class QueryCustomerInfoBySusbKeyMockTask extends QueryCustomerInfoBySusbKeyTask implements Task {
	
	/** Attribute that determine log. */
	private static final transient Logger LOGGER = Logger.getLogger(QueryCustomerInfoBySusbKeyMockTask.class);

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.cbs.task.QueryCustomerInfoBySusbKeyTask#executeDriverTask(hn.com.tigo.josm.cbs.driver.core.CbsDriver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final CbsDriver driver) throws AdapterException {
		try {
			final MockTaskConfig dType = findMockTaskConfig(QueryCustomerInfoBySusbKeyMockTask.class.getSimpleName());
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
