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

public class RnpGetInformationTaskTest extends AbstractTest {
	
	private static final String JSON_ID_NOT_EXIST = "{\"idnumber\": \"000000000000\"}";
	private static final String JSON_VALID = "{\"idnumber\": \"0801198716839\"}";
	private static final String JSON_INVALID = "\"idnumber\": \"0801198716839\"}";
	
	public RnpGetInformationTaskTest() throws Exception {
		super("java:global/rnp-adapter/RnpGetInformationTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	
	@Test
	public void rnpGetInformationTaskTest_success() {
		try {
			TaskResponseType response = task.executeTask(buildTaskRequestTypeRnpiGetInformation(JSON_VALID));
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	@Test(expected = AdapterException.class)
	public void rnpGetInformationTaskTest_failed() throws AdapterException {
		task.executeTask(buildTaskRequestTypeRnpiGetInformation(JSON_ID_NOT_EXIST));
	}
	
	@Test(expected = AdapterException.class)
	public void rnpGetInformationTaskTest_failed_json_input() throws AdapterException {
		task.executeTask(buildTaskRequestTypeRnpiGetInformation(JSON_INVALID));
	}
	
	private TaskRequestType buildTaskRequestTypeRnpiGetInformation(final String jsonInput) {
		final ParameterArray parameterArray = new ParameterArray();
		ParameterType parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(RnpAdapterConstants.JSON_PARAM);
		parameterTypeReq.setValue(jsonInput);
		parameterArray.getParameter().add(parameterTypeReq);

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameterArray);
		return taskRequestType;
	}
	
}
