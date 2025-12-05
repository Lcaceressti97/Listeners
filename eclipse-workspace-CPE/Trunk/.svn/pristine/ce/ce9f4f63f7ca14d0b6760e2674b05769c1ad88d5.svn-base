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

public class SiebelGetSimcardInfoMockTaskTest extends SiebelAbstractTest {

	public SiebelGetSimcardInfoMockTaskTest() throws Exception {
		super("java:global/siebel-ejb/SiebelGetSimcardInfoMockTask!hn.com.tigo.josm.common.adapter.task.Task");
		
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
				"	\"getSimcardInfoRequest\": {\r\n" + 
				"		\"externalApplicationID\": \"1\",\r\n" + 
				"		\"externalTransactionID\": \"2\",\r\n" + 
				"		\"simcard\": \"8950402502607499438\"\r\n" + 
				"	}\r\n" + 
				"}");
		params.getParameter().add(param);
		
		request.setParameters(params);
		return request;
	}
}
