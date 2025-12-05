package hn.com.tigo.josm.orchestrator.adapter.rnp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.rnp.constants.RnpAdapterConstants;

public class RnpGetInformationMockTaskTest extends AbstractTest {

	private static final String JSON_IN = "{\"idnumber\": \"000000000000\"}";
	
	public RnpGetInformationMockTaskTest() throws Exception {
		super("java:global/rnp-adapter/RnpGetInformationMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void successTest() {
		try {
			TaskResponseType response = task.executeTask(buildTaskRequestTypeGetBalancePretups());
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	
	private TaskRequestType buildTaskRequestTypeGetBalancePretups() {
		final ParameterArray parameterArray = new ParameterArray();
		ParameterType parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(RnpAdapterConstants.JSON_PARAM);
		parameterTypeReq.setValue(JSON_IN);
		parameterArray.getParameter().add(parameterTypeReq);

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameterArray);
		return taskRequestType;
	}
	
}
