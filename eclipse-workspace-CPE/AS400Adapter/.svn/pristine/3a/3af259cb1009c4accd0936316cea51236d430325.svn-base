package hn.com.tigo.josm.orchestrator.adapter.as400.test;

import javax.naming.NamingException;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.as400.constants.AS400AdapterConstants;

public class AS400ExecuteProgramMockTaskTest extends AbstractAdapterTest {

	public AS400ExecuteProgramMockTaskTest() throws NamingException {
		super("java:global/AS400Adapter/AS400ExecuteProgramMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	
	@Test
	public void test() throws AdapterException {
		final TaskResponseType response = task.executeTask(this.generateRequest());
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
	}

	private TaskRequestType generateRequest() {
		final TaskRequestType taskType = new TaskRequestType();
		taskType.setTransactionId(transactionId);

		final ParameterArray parameterArray = new ParameterArray();
		ParameterType parameterType = getParameterType(AS400AdapterConstants.PARAM_PROGRAM_NAME, "C1SALACT");
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType("ANEXO", "856311911");
		parameterArray.getParameter().add(parameterType);

		taskType.setParameters(parameterArray);

		return taskType;
	}

}
