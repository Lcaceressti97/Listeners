package hn.com.tigo.cpe.siebel.driver.operation.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import com.google.gson.Gson;

import hn.com.tigo.cpe.siebel.driver.operation.AssetManagementQueryOperation;
import hn.com.tigo.cpe.siebel.driver.request.AssetManagementQueryRequest;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class AssetManagementQueryTest extends AbstractTest{

	
	public AssetManagementQueryTest() throws AdapterException {
				
	}

	@Test
	public void execute() {
		
		try {
			final AssetManagementQueryOperation getAssetManagementQueryOperation = new AssetManagementQueryOperation(getAssetManagementQueryRequest());
			TaskResponseType reponse = driver.executeDriver(getAssetManagementQueryOperation);
			assertEquals(0, reponse.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	private AssetManagementQueryRequest getAssetManagementQueryRequest() {
		String json = "{\r\n" + 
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
				"}";
		Gson gson = new Gson();
		return gson.fromJson(json, AssetManagementQueryRequest.class);
		
	}

}
