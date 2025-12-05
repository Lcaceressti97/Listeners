package hn.com.tigo.cpe.siebel.driver.operation.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.cpe.siebel.driver.common.CreateAssetEntity;
import hn.com.tigo.cpe.siebel.driver.operation.CreateAsset;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class CreateAssetTest extends AbstractTest {
	
	
	public CreateAssetTest() throws AdapterException {
	
	}

	@Test
	public void execute() {
		
		try {
			CreateAssetEntity createAssetEntity = new CreateAssetEntity();
			createAssetEntity.setActivationType(activationType);
			createAssetEntity.setPlatform(platform);
			createAssetEntity.setAsset(asset);
			createAssetEntity.setSimcardId(simcardId);
			createAssetEntity.setMsisdn(msisdn);
			createAssetEntity.setBilling(billing);
			createAssetEntity.setDocType(docType);
			createAssetEntity.setDocCountry(docCountry);
			createAssetEntity.setClientType(clientType);
			createAssetEntity.setLastName(lastName);
			createAssetEntity.setFirstName(firstName);
			createAssetEntity.setTypeClient(typeClient);
			createAssetEntity.setValueClient(valueClient);
			createAssetEntity.setTransactionId(transactionId);
			final CreateAsset createAsset = new CreateAsset(createAssetEntity);
			TaskResponseType reponse = driver.executeDriver(createAsset);
			assertEquals(0, reponse.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

}
