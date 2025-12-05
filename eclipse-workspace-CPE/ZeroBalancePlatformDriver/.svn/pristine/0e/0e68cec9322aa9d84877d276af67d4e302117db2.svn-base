package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.test;

import org.junit.Test;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations.GetPaidLoansChargesOperation;

public class GetPaidLoansChargesOperationTest extends AbstractTest {

	@Test(expected = AdapterException.class)
	public void testSuccess() throws AdapterException {
		final GetPaidLoansChargesOperation operation = new GetPaidLoansChargesOperation(DriverTestConstants.MSISDN);
		driver.executeDriver(operation);
	}

}
