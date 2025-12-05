package hn.com.tigo.cpe.siebel.driver.operation.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.cpe.siebel.driver.operation.GetPersonalInformation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class GetPersonalInformationTest extends AbstractTest{

	
	public GetPersonalInformationTest() throws AdapterException {
				
	}

	@Test
	public void execute() {
		
		try {
			final GetPersonalInformation getPersonalInformation = new GetPersonalInformation("CRM","0801198720124");
			TaskResponseType reponse = driver.executeDriver(getPersonalInformation);
			assertEquals(0, reponse.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
}
