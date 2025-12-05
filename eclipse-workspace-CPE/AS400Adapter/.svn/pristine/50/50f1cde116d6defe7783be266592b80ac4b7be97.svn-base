package hn.com.tigo.josm.orchestrator.adapter.as400;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.AS400Driver;
import hn.com.tigo.josm.drivers.as400.core.AbstractDriverIndexedQueue;

/**
 * Mock class for the task {@link AS400IndexedQueueTask}.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 2/05/2018 03:58:06 PM 2018
 */
@WebService
@Stateless(mappedName = "AS400IndexedQueueMockTask")
public class AS400IndexedQueueMockTask extends AS400IndexedQueueTask implements Task {

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(AS400GetDepositMockTask.class);

	/** Attribute that determine _adapter. */
	@EJB
	private AS400Adapter _adapter;

	/**
	 * Instantiates a new {@link AS400IndexedQueueMockTask}.
	 */
	public AS400IndexedQueueMockTask() {
		super();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.as400.AS400IndexedQueueTask#executeDriverTask(hn.com.tigo.josm.drivers.as400.AS400Driver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final AS400Driver as400Driver) throws AdapterException {

		final MockTaskConfig dType = super.findByTaskName(AS400IndexedQueueMockTask.class.getSimpleName());
		if (dType != null) {
			LOGGER.info("Executing mock task with delay of: " + dType.getTaskDelay());
			long now = System.currentTimeMillis();
			long top = System.currentTimeMillis() + dType.getTaskDelay();
			while (now < top) {
				now = System.currentTimeMillis();
			}
		}

		return createResponse();
	}

	/**
	 * Creates the response.
	 *
	 * @return the task response type
	 */
	private TaskResponseType createResponse() {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(0);
		response.setResponseDescription("Operation successfully.");
		return response;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.as400.AS400IndexedQueueTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected AbstractDriverIndexedQueue createRequest(TaskRequestType taskType) throws AdapterException {
		return super.createRequest(taskType);
	}

}
