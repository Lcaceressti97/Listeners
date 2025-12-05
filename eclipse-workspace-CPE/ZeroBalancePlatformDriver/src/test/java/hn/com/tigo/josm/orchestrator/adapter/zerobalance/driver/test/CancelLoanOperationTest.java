package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations.CancelLoanOperation;

public class CancelLoanOperationTest extends AbstractTest {

	@Test
	public void testSuccess() {
		final CancelLoanOperation operation = new CancelLoanOperation(DriverTestConstants.MSISDN,
				DriverTestConstants.getInstance().getIdLoan(), DriverTestConstants.generateTransaction());
		try {
			final TaskResponseType response = driver.executeDriver(operation);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}

	}
	

}
