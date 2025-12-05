package hn.com.tigo.josm.orchestrator.adapter.zerobalance;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class RegisterLoanRecoveryTaskTest extends AbstractTest {

	public RegisterLoanRecoveryTaskTest() throws Exception {
		super("java:global/ZeroBalancePlatformAdapter/ZeroBalancePlatformRegisterLoanRecoveryTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void successTest() {
		try {
			TaskResponseType response = task.executeTask(createRequestRegisterLoanRecovery(AdapterTestConstants.getInstance().getIdLoan(),
					AdapterTestConstants.CHARGE_TYPE, AdapterTestConstants.CHARGE_AMOUNT, AdapterTestConstants.FAMILY,
					AdapterTestConstants.AMOUNT, AdapterTestConstants.MSISDN, AdapterTestConstants.AMOUNT,
					AdapterTestConstants.generateTransaction()));
			for (ParameterType element : response.getParameters().getParameter()) {
				if (element.getName().equals("ID_RECOVERY")) {
					AdapterTestConstants.getInstance().setIdRecovery(element.getValue());
				}
			}
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	@Test
	public void noMSISDNTest() {
		try {
			task.executeTask(createRequestRegisterLoanRecovery("24642","C","5.0","1",null,"32.0","37.0","6"));
			fail("Test failed, must catch exception.");
		} catch (AdapterException e) {
			assertEquals(202, e.getErrorCode());
		}
	}

	private TaskRequestType createRequestRegisterLoanRecovery(final String idLoan, final String chartype,
			final String chargeAmount, final String family, final String msisdn, final String amount, final String debt,
			final String idTransaction) {
		final ParameterArray params = new ParameterArray();
		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId("123");
		ParameterType param = new ParameterType();
		if (idLoan != null) {
			param = new ParameterType();
			param.setName("ID_PRESTAMO");
			param.setValue(idLoan);
			params.getParameter().add(param);
		}
		if (chartype != null) {
			param = new ParameterType();
			param.setName("CHARTYPE");
			param.setValue(chartype);
			params.getParameter().add(param);
		}
		if (chargeAmount != null) {
			param = new ParameterType();
			param.setName("CHARGE_AMOUNT");
			param.setValue(chargeAmount);
			params.getParameter().add(param);
		}
		if (family != null) {
			param = new ParameterType();
			param.setName("FAMILY");
			param.setValue(family);
			params.getParameter().add(param);
		}
		if (msisdn != null) {
			param = new ParameterType();
			param.setName("MSISDN");
			param.setValue(msisdn);
			params.getParameter().add(param);
		}
		if (amount != null) {
			param = new ParameterType();
			param.setName("AMOUNT");
			param.setValue(amount);
			params.getParameter().add(param);
		}
		if (debt != null) {
			param = new ParameterType();
			param.setName("DEBT");
			param.setValue(debt);
			params.getParameter().add(param);
		}
		if (idTransaction != null) {
			param = new ParameterType();
			param.setName("ID_TRANSACTION");
			param.setValue(idTransaction);
			params.getParameter().add(param);
		}
		request.setParameters(params);
		return request;
	}

}
