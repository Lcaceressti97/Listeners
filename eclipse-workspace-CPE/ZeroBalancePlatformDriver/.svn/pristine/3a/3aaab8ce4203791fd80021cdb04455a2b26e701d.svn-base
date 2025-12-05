package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.test;

import org.junit.Test;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations.GetPaidLoansOperation;

public class GetPaidLoansOperationTest extends AbstractTest {

	@Test(expected = AdapterException.class)
	public void testSuccess() throws AdapterException {
		final GetPaidLoansOperation operation = new GetPaidLoansOperation(DriverTestConstants.MSISDN);
		driver.executeDriver(operation);
	}

}
