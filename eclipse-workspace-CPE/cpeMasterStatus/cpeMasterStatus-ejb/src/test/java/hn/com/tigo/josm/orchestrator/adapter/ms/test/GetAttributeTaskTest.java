package hn.com.tigo.josm.orchestrator.adapter.ms.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;

public class GetAttributeTaskTest extends AbstractTest {

	public GetAttributeTaskTest() throws Exception {
		super("java:global/cpeMasterStatus-ejb/GetAttributeTask!hn.com.tigo.josm.common.adapter.task.Task");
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
		parameters.getParameter().add(getParameterType(MasterStatusConstants.SUBSCRIBER, AdapterTest.SUBSCRIBER));
		parameters.getParameter().add(getParameterType(MasterStatusConstants.PROFILE, AdapterTest.PROFILE));
		parameters.getParameter().add(getParameterType(MasterStatusConstants.ATTRIBUTE, AdapterTest.ATTRIBUTE));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(TRANSACTION);

		return taskRequestType;
	}
}
