package hn.com.tigo.josm.orchestrator.adapter.as400.test;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.as400.constants.AS400AdapterConstants;

public class AS400QueueMockTaskTest extends AbstractAdapterTest {

	private String mode;

	public AS400QueueMockTaskTest() throws Exception {
		super("java:global/AS400Adapter/AS400QueueMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void readQueue() throws AdapterException {
		this.mode = "read";
		final TaskResponseType response = task.executeTask(this.generateRequest());
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
	}

	@Test
	public void writeQueue() throws AdapterException {
		this.mode = "write";
		final TaskResponseType response = task.executeTask(this.generateRequest());
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
	}

	private TaskRequestType generateRequest() {
		final TaskRequestType taskType = new TaskRequestType();
		taskType.setTransactionId(transactionId);

		final ParameterArray parameterArray = new ParameterArray();
		ParameterType parameterType = getParameterType(AS400AdapterConstants.PARAM_QUEUEMODE, this.mode);
		parameterArray.getParameter().add(parameterType);

		parameterType = getParameterType(AS400AdapterConstants.PARAM_QUEUENAME, "MOTSUSQ01");
		parameterArray.getParameter().add(parameterType);

		if (this.mode.equals("write")) {
			parameterType = getParameterType("trama", "Pruebas Stefanini");
			parameterArray.getParameter().add(parameterType);
		}

		taskType.setParameters(parameterArray);

		return taskType;
	}
}
