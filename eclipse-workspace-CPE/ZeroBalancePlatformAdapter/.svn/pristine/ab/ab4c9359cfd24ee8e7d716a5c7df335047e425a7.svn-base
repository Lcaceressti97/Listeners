package hn.com.tigo.josm.orchestrator.adapter.zerobalance;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class GetPaidLoansChargesTaskTest extends AbstractTest {

	public GetPaidLoansChargesTaskTest() throws Exception {
		super("java:global/ZeroBalancePlatformAdapter/ZeroBalancePlatformGetPaidLoansChargesTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test(expected = AdapterException.class)
	public void testSuccess() throws AdapterException {

		task.executeTask(createRequestGetPaidLoansCharges(AdapterTestConstants.MSISDN));
	}

	private TaskRequestType createRequestGetPaidLoansCharges(final String msisdn) {
		final ParameterArray params = new ParameterArray();
		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId("123");
		if (msisdn != null) {
			ParameterType param = new ParameterType();
			param.setName("MSISDN");
			param.setValue(msisdn);
			params.getParameter().add(param);
		}
		request.setParameters(params);
		return request;
	}
}
