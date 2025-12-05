package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.test;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations.RegisterDefaultScoringOperation;

public class RegisterDefaultScoringOperationTest extends AbstractTest{

	@Test
	public void testSuccess()  {
		final RegisterDefaultScoringOperation operation = new RegisterDefaultScoringOperation(DriverTestConstants.BAD_MSISDN);
		try {
			final TaskResponseType response = driver.executeDriver(operation);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}


}
