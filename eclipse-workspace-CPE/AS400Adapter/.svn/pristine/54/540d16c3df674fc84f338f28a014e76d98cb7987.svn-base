package hn.com.tigo.josm.orchestrator.adapter.as400;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.drivers.as400.AS400Driver;
import hn.com.tigo.josm.drivers.as400.core.AbstractDriverQueue;
import hn.com.tigo.josm.orchestrator.adapter.as400.dto.AS400AdapterConfigType;
import hn.com.tigo.josm.orchestrator.adapter.as400.utils.TaskUtils;

/**
 * Mock class for the task {@link AS400QueueTask}.
 * 
 * @author Camilo Gutierrez <mailto:cgutierrez@stefanini.com />
 * @version 1.0
 * @since 12/03/2015 03:21:22 PM 2015
 */
@WebService
@Stateless(mappedName = "AS400QueueMockTask")
public class AS400QueueMockTask extends AS400QueueTask implements Task {

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(AS400QueueMockTask.class);

	/** Attribute that determine _adapter. */
	@EJB
	private AS400Adapter _adapter;

	/**
	 * Instantiates a new a s400 queue mock task.
	 */
	public AS400QueueMockTask() {
		super();
	}

	/**
	 * Method main responsible to execute As400 task. This method could get As400
	 * commands tasks.
	 * 
	 * @return taskResponse is a object response with Code and Description
	 *         attributes.
	 * @throws AdapterException
	 *             the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(final AS400Driver as400Driver) throws AdapterException {
		try {
			final MockTaskConfig dType = findByTaskName(AS400QueueMockTask.class.getSimpleName());
			if (dType != null) {
				LOGGER.info("Executing mock task with delay of: " + dType.getTaskDelay());
				Thread.sleep(dType.getTaskDelay());
			}
		} catch (InterruptedException ex) {
			LOGGER.error(ex.getMessage(), ex);
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, ex.getMessage(), ex);
		}

		return TaskUtils.buildTaskResponseType(0, "Operation successfully.", null);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<AS400Driver, AS400AdapterConfigType> getSingletonAdapter() {
		return _adapter;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.orchestrator.adapter.as400.AS400GetSubscriberBasicInfoTask#
	 * createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected AbstractDriverQueue createRequest(final TaskRequestType taskReq) throws AdapterException {
		return super.createRequest(taskReq);
	}

}
