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

public class SiebelAssetManagementUpdateMockTaskTest extends SiebelAbstractTest{

	public SiebelAssetManagementUpdateMockTaskTest() throws Exception {
		super("java:global/siebel-ejb/SiebelAssetManagementUpdateMockTask!hn.com.tigo.josm.common.adapter.task.Task");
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
				"	\"assetManagementComplexUpdate_Input\": {\r\n" + 
				"		\"listOfAssetManagementUpdate\": {\r\n" + 
				"			\"id\": \"1-DAA0-1575\",\r\n" + 
				"			\"accountLocatxddion\": \"0801198706434CCHN\",\r\n" + 
				"			\"listOfAssetMgmtUpdate\": {\r\n" + 
				"				\"id\": \"1-DAA0-1575\",\r\n" + 
				"				\"assetMgmtUpdate\": {\r\n" + 
				"					\"id\": \"1-DAAM-4078\",\r\n" + 
				"					\"listOfAssetMgmtUpdateXa\": {\r\n" + 
				"						\"id\": \"1-DAB6-2832\",\r\n" + 
				"						\"value\": \"PIN:3397 PUK:16853811\"\r\n" + 
				"					}\r\n" + 
				"				}\r\n" + 
				"			}\r\n" + 
				"		},\r\n" + 
				"		\"lOVLanguageMode\": \"LIC\"\r\n" + 
				"	}\r\n" + 
				"}");
		params.getParameter().add(param);
		
		request.setParameters(params);
		return request;
	}
}
