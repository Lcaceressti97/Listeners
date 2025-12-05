package hn.com.tigo.josm.orchestrator.adapter.tigoapi.mock;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.tigoapi.TigoApiQueryTask;
import hn.com.tigo.josm.tigoapi.core.TigoApiDriver;
import javax.ejb.Stateless;
import javax.jws.WebService;
import org.apache.log4j.Logger;


/**
 * The class TigoApiQueryMockTask simulate an execution of TigoApiQueryTask.
 * with delay time execution
 *
 * @author Laura Urrego, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>, update ana.sorto
 * @version 1.0.0
 * @since 27-abr-2016
 */
@WebService
@Stateless(mappedName = "TigoApiQueryMockTask")
public class TigoApiQueryMockTask extends TigoApiQueryTask implements Task {

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(TigoApiQueryMockTask.class);

	/**
	 * Method main responsible to execute TigoApi task.
	 *
	 * @param driver the driver
	 * @return TaskResponseType
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(final TigoApiDriver driver) throws AdapterException {
		final TaskResponseType response = new TaskResponseType();
		try {
			final MockTaskConfig mockConfig = findMockTaskConfig(TigoApiQueryMockTask.class.getSimpleName());
			if (mockConfig != null) {
				LOGGER.info("Executing mock task with delay of: " + mockConfig.getTaskDelay());
				final long delay = mockConfig.getTaskDelay();
				Thread.sleep(delay);
			}
			response.setResponseCode(0);
			response.setResponseDescription("Operation successfully.");
			ParameterArray array = new ParameterArray();
			ParameterType param1 = new ParameterType();
			param1.setName("MESSAGEQUERY");
			param1.setValue("This is a test message");
			array.getParameter().add(param1);
			response.setParameters(array);
		} catch (InterruptedException ex) {
			LOGGER.error(ex);
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, ex.getMessage(), ex);
		}

		return response;
	}

}
