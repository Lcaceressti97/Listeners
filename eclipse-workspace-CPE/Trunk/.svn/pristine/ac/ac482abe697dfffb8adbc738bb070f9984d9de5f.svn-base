package hn.com.tigo.cpe.siebel.driver.operation.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import com.google.gson.Gson;

import hn.com.tigo.cpe.siebel.driver.operation.AssetManagementUpdateOperation;
import hn.com.tigo.cpe.siebel.driver.request.AssetManagementUpdateRequest;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class AssetManagementUpdateTest extends AbstractTest{

	
	public AssetManagementUpdateTest() throws AdapterException {
				
	}

	@Test
	public void execute() {
		
		try {
			final AssetManagementUpdateOperation getAssetManagementUpdateOperation = new AssetManagementUpdateOperation(getAssetManagementUpdateRequest());
			TaskResponseType reponse = driver.executeDriver(getAssetManagementUpdateOperation);
			assertEquals(0, reponse.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	private AssetManagementUpdateRequest getAssetManagementUpdateRequest() {
		String json = "{\r\n" + 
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
				"}";
		Gson gson = new Gson();
		return gson.fromJson(json, AssetManagementUpdateRequest.class);
		
	}

}
