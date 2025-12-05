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

public class SiebelAssetManagementQueryMockTaskTest extends SiebelAbstractTest{

	public SiebelAssetManagementQueryMockTaskTest() throws Exception {
		super("java:global/siebel-ejb/SiebelAssetManagementQueryMockTask!hn.com.tigo.josm.common.adapter.task.Task");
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
				"	\"assetManagementComplexQueryPage_Input\": {\r\n" + 
				"		\"listOfAsset\": {\r\n" + 
				"			\"assetMgmtAssetHeader\": {\r\n" + 
				"				\"accountLocation\": \"='0101198502102CCHN'\",\r\n" + 
				"				\"accountName\": \"='SAID ARAFAT MURILLO AGUILAR'\",\r\n" + 
				"				\"assetNumber\": \"='6000395337'\",\r\n" + 
				"				\"organization\": \"='HONDURAS'\",\r\n" + 
				"				\"productName\": \"='TELEFONIA MOVIL'\",\r\n" + 
				"				\"listOfAssetMgmtAsset\": {\r\n" + 
				"					\"searchspec\": \"[ProductName] = 'TELEFONIA MOVIL' OR [ProductName] = 'SIM Card'\",\r\n" + 
				"					\"listOfAssetMgmtAssetXa\": {}\r\n" + 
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
