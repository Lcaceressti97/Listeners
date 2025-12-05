package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.test;

import static org.junit.Assert.*;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations.GetActiveLoanChargesOperation;

public class GetActiveLoanChargesOperationTest extends AbstractTest{

	@Test
	public void testSuccess() {
		final GetActiveLoanChargesOperation operation = new GetActiveLoanChargesOperation(DriverTestConstants.MSISDN);
		try {
			final TaskResponseType response = driver.executeDriver(operation);
			assertEquals(0, response.getResponseCode());
		} catch(AdapterException e) {
			fail(e.getMessage());
		}
	}
	



}
