package hn.com.tigo.josm.orchestrator.adapter.zerobalance;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class RegisterLoanTaskTest extends AbstractTest {

	public RegisterLoanTaskTest() throws Exception {
		super("java:global/ZeroBalancePlatformAdapter/ZeroBalancePlatformRegisterLoanTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void successTest() {
		try {
			TaskResponseType response = task.executeTask(createRequestRegisterLoanRecovery(AdapterTestConstants.MSISDN,
					AdapterTestConstants.PRODUCT, AdapterTestConstants.COMMISSION, AdapterTestConstants.AMOUNT,
					AdapterTestConstants.FAMILY, AdapterTestConstants.generateTransaction()));
			for(ParameterType element : response.getParameters().getParameter()) {
				AdapterTestConstants.getInstance().setIdLoan(element.getValue());
			}
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	@Test
	public void noMSISDNTest() {
		try {
			task.executeTask(createRequestRegisterLoanRecovery(null, "9", "44.0", "8.5", "2", "125"));
			fail("Test failed, must catch exception.");
		} catch (AdapterException e) {
			assertEquals(202, e.getErrorCode());
		}
	}

	private TaskRequestType createRequestRegisterLoanRecovery(final String msisdn, final String product,
			final String comission, final String amount, final String family, final String idTransaction) {
		final ParameterArray params = new ParameterArray();
		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId(generateTransaction());
		ParameterType param = new ParameterType();
		if (msisdn != null) {
			param = new ParameterType();
			param.setName("MSISDN");
			param.setValue(msisdn);
			params.getParameter().add(param);
		}
		if (product != null) {
			param = new ParameterType();
			param.setName("PRODUCT");
			param.setValue(product);
			params.getParameter().add(param);
		}
		if (comission != null) {
			param = new ParameterType();
			param.setName("COMMISSION");
			param.setValue(comission);
			params.getParameter().add(param);
		}
		if (amount != null) {
			param = new ParameterType();
			param.setName("AMOUNT");
			param.setValue(amount);
			params.getParameter().add(param);
		}
		if (family != null) {
			param = new ParameterType();
			param.setName("FAMILY");
			param.setValue(family);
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
