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

public class SiebelGetPersonalInformationMockTaskTest extends SiebelAbstractTest {

	public SiebelGetPersonalInformationMockTaskTest() throws Exception {
		super("java:global/siebel-ejb/SiebelGetPersonalInformationMockTask!hn.com.tigo.josm.common.adapter.task.Task");
		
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
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.JSON);
		param.setValue("{\r\n" + 
				"      \"getPersonalInformationRequest\": {\r\n" + 
				"         \"idapp\": \"CRM\",\r\n" + 
				"         \"identidad\": \"0801198720124\"\r\n" + 
				"      }\r\n" + 
				"}");
		params.getParameter().add(param);
			
		request.setParameters(params);
		return request;
	}
}
