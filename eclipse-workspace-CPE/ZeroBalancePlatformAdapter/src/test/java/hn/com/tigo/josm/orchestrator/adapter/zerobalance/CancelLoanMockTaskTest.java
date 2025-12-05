package hn.com.tigo.josm.orchestrator.adapter.zerobalance;

import static org.junit.Assert.*;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class CancelLoanMockTaskTest extends AbstractTest{

	public CancelLoanMockTaskTest() throws Exception {
		super("java:global/ZeroBalancePlatformAdapter/ZeroBalancePlatformCancelLoanMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void successTest() {
		try {
			TaskResponseType response = task.executeTask(createRequestCancelLoan(AdapterTestConstants.MSISDN,
					AdapterTestConstants.getInstance().getIdLoan(), AdapterTestConstants.generateTransaction()));
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	private TaskRequestType createRequestCancelLoan(final String idLoan, final String msisdn,
			final String idTransaction) {
		final ParameterArray params = new ParameterArray();
		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId("123");

		ParameterType param = new ParameterType();
		param.setName("ID_PRESTAMO");
		param.setValue(idLoan);
		params.getParameter().add(param);

		if (msisdn != null) {
			param = new ParameterType();
			param.setName("MSISDN");
			param.setValue(msisdn);
			params.getParameter().add(param);
		}

		param = new ParameterType();
		param.setName("ID_TRANSACTION");
		param.setValue(idTransaction);
		params.getParameter().add(param);

		request.setParameters(params);
		return request;
	}

}
