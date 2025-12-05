package hn.com.tigo.josm.orchestrator.adapter.kannel;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.kannel.driver.KannelAdapterConfiguration;
import hn.com.tigo.josm.orchestrator.adapter.kannel.driver.KannelDriver;
import hn.com.tigo.josm.orchestrator.adapter.kannel.driver.KannelRequest;
import hn.com.tigo.josm.orchestrator.adapter.kannel.driver.KannelResponse;

/**
 * The KannelSendSMSMockTask is responsible to Accepted.
 * 
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 06/03/2017
 */
@Deprecated
@WebService
@Stateless(mappedName = "KannelSendSMSPrestamitoMockTask")
public class KannelSendSMSPrestamitoMockTask
		extends AbstractTask<KannelRequest, KannelDriver, KannelAdapterConfiguration> implements Task {

	/** Attribute that determine log. */
	private static final transient Logger LOGGER = Logger.getLogger(KannelSendSMSPrestamitoMockTask.class);

	/** Attribute that determine the Constant STATUS_OK. */
	private static final int STATUS_OK = 202;

	/** Attribute that determine kannelSendSMSTask. */
	private KannelSendSMSPrestamitoTask kannelSendSMSTask;

	/** Attribute that determine _kannelAdapter. */
	@EJB
	private KannelAdapter _kannelAdapter;

	/**
	 * Instantiates a new Kannel Send SMS Task.
	 */
	public KannelSendSMSPrestamitoMockTask() {
		super();
		kannelSendSMSTask = new KannelSendSMSPrestamitoTask();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask()
	 */
	@Override
	protected TaskResponseType executeDriverTask(final KannelDriver driver) throws AdapterException {
		final KannelResponse kres = new KannelResponse(STATUS_OK, "Accepted");
		try {
			final MockTaskConfig dType = findByTaskName(KannelSendSMSPrestamitoMockTask.class.getSimpleName());
			if (dType != null) {
				LOGGER.info("Executing mock task with delay of: " + dType.getTaskDelay());
				Thread.sleep(dType.getTaskDelay());
			}
		} catch (InterruptedException ex) {
			LOGGER.error(ex.getMessage(), ex);
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, ex.getMessage(), ex);
		}
		final TaskResponseType response = kannelSendSMSTask.createResponse(kres);

		return response;
	}

	/**
	 * Method responsible to create the response for KannelSendSMSPrestamitoTask
	 * just after the execution of the task.
	 *
	 * @param taskType
	 *            the task type
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	@Override
	protected KannelRequest createRequest(TaskRequestType taskType) throws AdapterException {
		return kannelSendSMSTask.createRequest(taskType);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<KannelDriver, KannelAdapterConfiguration> getSingletonAdapter() {
		return _kannelAdapter;
	}

}
