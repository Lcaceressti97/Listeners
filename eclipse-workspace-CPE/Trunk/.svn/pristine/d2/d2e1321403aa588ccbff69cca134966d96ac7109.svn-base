package hn.com.tigo.cpe.siebel.adapter.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.siebel.common.SiebelAdapterConstant;

public class SiebelGetScoringMockTaskTest extends SiebelAbstractTest {

	public SiebelGetScoringMockTaskTest() throws Exception {
		super("java:global/siebel-ejb/SiebelGetScoringMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void test() {
		try {
			TaskResponseType response = task.executeTask(createRequest());
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	public TaskRequestType createRequest(){
		final TaskRequestType request = new TaskRequestType();
		final ParameterArray params = new ParameterArray();
		
		ParameterType param = new ParameterType();
		param.setName(SiebelAdapterConstant.JSON);
		param.setValue("{\r\n" + 
				"      \"getScoringRequest\": {\r\n" + 
				"         \"ID\": \"0801198716839\",\r\n" + 
				"         \"idType\": \"VI\",\r\n" + 
				"         \"Reason\": \"2\"\r\n" + 
				"      }\r\n" + 
				"}");
		params.getParameter().add(param);
		
		request.setParameters(params);
		return request;
	}
}
