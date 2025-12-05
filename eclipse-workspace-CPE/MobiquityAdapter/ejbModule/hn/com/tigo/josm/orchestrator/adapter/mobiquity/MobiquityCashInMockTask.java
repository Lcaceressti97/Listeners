package hn.com.tigo.josm.orchestrator.adapter.mobiquity;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.mobiquity.driver.MobiquityDriver;

import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;


/**
 * The class MobiquityCashInMockTask simulate an execution of MobiquityCashInTask
 * with delay time execution.
 *
 * @author Laura Urrego, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 15-jan-2015
 */
@WebService
@Stateless(mappedName = "MobiquityCashInMockTask")
public class MobiquityCashInMockTask extends MobiquityCashInTask implements Task {

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger
			.getLogger(MobiquityCashInMockTask.class);

	/**
	 * Method main responsible to execute MobiquityCashIn task.
	 *
	 * @param driver the driver
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(final MobiquityDriver driver) throws AdapterException {
		try {
			final MockTaskConfig dType = findByTaskName(MobiquityCashInMockTask.class.getSimpleName());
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

		ParameterArray array = new ParameterArray();
		ParameterType param1 = new ParameterType();
		param1.setName("MESSAGEQUERY");
		param1.setValue("This is a test message");
		array.getParameter().add(param1);
		response.setParameters(array);

		return response;
	}
}
