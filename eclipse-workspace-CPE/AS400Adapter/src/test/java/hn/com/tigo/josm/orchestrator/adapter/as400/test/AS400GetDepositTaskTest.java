package hn.com.tigo.josm.orchestrator.adapter.as400.test;

import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.CODE_PLAN;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import javax.naming.NamingException;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class AS400GetDepositTaskTest extends AbstractAdapterTest {
	
	public AS400GetDepositTaskTest() throws NamingException {
		super("java:global/AS400Adapter/AS400GetDepositTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void succes() {
		try {
			final ParameterArray parameterArray = new ParameterArray();
			parameterArray.getParameter().add(getParameterType(CODE_PLAN.name(), "880"));
			final TaskRequestType request = new TaskRequestType();
			request.setParameters(parameterArray);
			final TaskResponseType response = task.executeTask(request);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	@Test(expected=AdapterException.class)
	public void planCodeNotExist() throws AdapterException {
		final ParameterArray parameterArray = new ParameterArray();
		parameterArray.getParameter().add(getParameterType(CODE_PLAN.name(), "53"));
		final TaskRequestType request = new TaskRequestType();
		request.setParameters(parameterArray);
		task.executeTask(request);
	}

}
