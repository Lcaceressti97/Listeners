package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations.RegisterLoanRecoveryOperation;

public class RegisterLoanRecoveryOperationTest extends AbstractTest {

	@Test
	public void testSuccess() {
		final RegisterLoanRecoveryOperation operation = new RegisterLoanRecoveryOperation(
				DriverTestConstants.getInstance().getIdLoan(), DriverTestConstants.CHARGE_TYPE,
				DriverTestConstants.CHARGE_AMOUNT, DriverTestConstants.FAMILY, DriverTestConstants.AMOUNT,
				DriverTestConstants.MSISDN, DriverTestConstants.AMOUNT, DriverTestConstants.generateTransaction());
		try {
			final TaskResponseType response = driver.executeDriver(operation);
			for (ParameterType element : response.getParameters().getParameter()) {
				if (element.getName().equals("ID_RECOVERY")) {
					DriverTestConstants.getInstance().setIdRecovery(element.getValue());
				}
			}
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

}
