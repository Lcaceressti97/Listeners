package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.test;

import static org.junit.Assert.*;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations.RegisterLoanOperation;

public class RegisterLoanOperationTest extends AbstractTest {

	@Test
	public void testSuccess() {
		final RegisterLoanOperation operation = new RegisterLoanOperation(DriverTestConstants.MSISDN,
				DriverTestConstants.PRODUCT, DriverTestConstants.AMOUNT, DriverTestConstants.COMMISSION,
				DriverTestConstants.FAMILY, DriverTestConstants.generateTransaction());
		try {
			final TaskResponseType response = driver.executeDriver(operation);
			for(ParameterType element : response.getParameters().getParameter()) {
				DriverTestConstants.getInstance().setIdLoan(element.getValue());
			}
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

}
