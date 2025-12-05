package hn.com.tigo.josm.orchestrator.adapter.as400;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.drivers.as400.AS400Driver;
import hn.com.tigo.josm.drivers.as400.core.ExecuteProgramOperation;
import hn.com.tigo.josm.orchestrator.adapter.as400.dto.AS400AdapterConfigType;
import hn.com.tigo.josm.orchestrator.adapter.as400.utils.TaskUtils;

/**
 * Mock class for the task {@link AS400ExecuteProgramTask}.
 * 
 * @author Camilo Gutierrez <mailto:cgutierrez@stefanini.com />
 * @version 1.0
 * @since 12/03/2015 03:19:44 PM 2015
 */
@WebService
@Stateless(mappedName = "AS400ExecuteProgramMockTask")
public class AS400ExecuteProgramMockTask extends AS400ExecuteProgramTask implements Task {

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(AS400ExecuteProgramMockTask.class);

	/** Attribute that determine _adapter. */
	@EJB
	private AS400Adapter _adapter;

	/**
	 * Instantiates a new a s400 execute program mock task.
	 */
	public AS400ExecuteProgramMockTask() {
		super();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.as400.AS400ExecuteProgramTask#executeDriverTask(hn.com.tigo.josm.drivers.as400.AS400Driver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final AS400Driver as400Driver) throws AdapterException {
		try {
			final MockTaskConfig dType = findByTaskName(AS400ExecuteProgramMockTask.class.getSimpleName());
			if (dType != null) {
				LOGGER.info("Executing mock task with delay of: " + dType.getTaskDelay());
				Thread.sleep(dType.getTaskDelay());
			}
		} catch (InterruptedException ex) {
			LOGGER.error(ex.getMessage(), ex);
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, ex.getMessage(), ex);
		}

		final ParameterArray parArray = TaskUtils.buildParameterArray("PARAMETRO", "0");

		return TaskUtils.buildTaskResponseType(0, "Operation successfully.", parArray);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.as400.AS400ExecuteProgramTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected ExecuteProgramOperation createRequest(final TaskRequestType taskReq) throws AdapterException {
		return super.createRequest(taskReq);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.as400.AS400ExecuteProgramTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<AS400Driver, AS400AdapterConfigType> getSingletonAdapter() {
		return _adapter;
	}

}
