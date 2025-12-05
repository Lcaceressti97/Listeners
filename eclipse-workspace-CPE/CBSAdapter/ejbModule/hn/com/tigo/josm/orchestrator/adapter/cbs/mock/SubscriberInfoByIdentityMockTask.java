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
import hn.com.tigo.josm.orchestrator.adapter.cbs.task.SubscriberInfoByIdentityTask;

/**
 * Mock for {@link SubscriberInfoByIdentityMockTaskF}
 *
 * @author Joseph Cooper
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 30/10/2015
 */
@WebService
@Stateless(mappedName = "SubscriberInfoByIdentityMockTask")
public class SubscriberInfoByIdentityMockTask extends SubscriberInfoByIdentityTask implements Task {
	
	/** Attribute that determine log. */
	private static final transient Logger LOGGER = Logger.getLogger(SubscriberInfoByIdentityMockTask.class);

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.cbs.task.SubscriberInfoByIdentityTask#executeDriverTask(hn.com.tigo.josm.cbs.driver.core.CbsDriver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final CbsDriver driver) throws AdapterException {
		try {
			final MockTaskConfig dType = findMockTaskConfig(SubscriberInfoByIdentityMockTask.class.getSimpleName());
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
