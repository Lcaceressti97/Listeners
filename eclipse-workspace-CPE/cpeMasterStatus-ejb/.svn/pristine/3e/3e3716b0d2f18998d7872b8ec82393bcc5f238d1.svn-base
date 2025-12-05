package hn.com.tigo.josm.orchestrator.adapter.ms.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;

public class ChangeNumberMsTaskTest extends AbstractTest {

	public ChangeNumberMsTaskTest() throws Exception {
		super("java:global/cpeMasterStatus-ejb/ChangeNumberMsTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void test() {
		try {
			final TaskResponseType response = task.executeTask(geTaskRequestType());
			assertEquals(response.getResponseCode(), 0);
		} catch (AdapterException e) {
			e.printStackTrace();
			fail();
		}
	}

	@Override
	public TaskRequestType geTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter()
				.add(getParameterType(MasterStatusConstants.NEW_SUBSCRIBER, AdapterTest.NEW_SUBSCRIBER));
		parameters.getParameter().add(getParameterType(MasterStatusConstants.OLD_SUBSCRIBER, AdapterTest.SUBSCRIBER));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(TRANSACTION);

		return taskRequestType;
	}

}
