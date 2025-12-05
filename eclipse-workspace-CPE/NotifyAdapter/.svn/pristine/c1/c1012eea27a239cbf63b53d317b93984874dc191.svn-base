package hn.com.tigo.josm.orchestrator.adapter.notify;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.configuration.dto.TaskMockDelayType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.common.http.ApacheHttpUrlConnection;
import hn.com.tigo.notifyadapter.utils.NotifyMessageDTO;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

/**
 * The Class NotifyTriggerMockTask is used to execute Http methods to send a
 * notification message to specific Url .
 * 
 * @author Jhon Cortes <mailto:jcortesg@stefaninicolombia.com />
 * @version 1.0
 * @since 08/04/2015 05:39:44 PM 2015
 */
@WebService
@Stateless(mappedName = "NotifyTriggerMockTask")
public class NotifyTriggerMockTask extends AbstractTask<NotifyMessageDTO, ApacheHttpUrlConnection> implements Task {

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(NotifyTriggerMockTask.class);
	
	private NotifyTriggerTask notifyTriggerTask;
	
	@EJB
	private NotifyAdapter _notifyAdapter;

	/**
	 * Instantiates a new notify trigger mock task.
	 */
	public NotifyTriggerMockTask() {
		super();
		notifyTriggerTask = new NotifyTriggerTask();
	}

	/**
	 * Method main responsible to execute Notification trigger task which is
	 * used to sen an hattp request to specific url.
	 * 
	 * @return taskResponse is a object response with Code and Description
	 *         attributes.
	 * @throws AdapterException
	 *             the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(final ApacheHttpUrlConnection driver) throws AdapterException {
		try {
			final TaskMockDelayType dType = findByTaskName(NotifyTriggerMockTask.class.getSimpleName());
			if (dType != null) {
				LOGGER.info("Executing mock task with delay of: " + dType.getTaskDelay());
				Thread.sleep(dType.getTaskDelay());
			}
		} catch (InterruptedException ex) {
			LOGGER.error(ex.getMessage(), ex);
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, ex.getMessage(), ex);
		}

		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(0);
		response.setResponseDescription("Operation successfully.");

		return response;

	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<ApacheHttpUrlConnection> getSingletonAdapter() {
		return _notifyAdapter;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected NotifyMessageDTO createRequest(TaskRequestType taskType) throws AdapterException {
		return notifyTriggerTask.createRequest(taskType);
	}

}
