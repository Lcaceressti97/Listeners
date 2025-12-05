package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations.ChangeStatusOperation;

public class ChangeStatusOperationTest extends AbstractTest {

	@Test
	public void testSuccess() throws AdapterException {
		final ChangeStatusOperation operation = new ChangeStatusOperation(DriverTestConstants.MSISDN, "4", "7");
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(0, response.getResponseCode());
	}

}
