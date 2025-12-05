package hn.com.tigo.josm.orchestrator.adapter.zerobalance;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class GetPaidLoansTaskTest extends AbstractTest {

	public GetPaidLoansTaskTest() throws Exception {
		super("java:global/ZeroBalancePlatformAdapter/ZeroBalancePlatformGetPaidLoansTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test(expected = AdapterException.class)
	public void successTest() throws AdapterException {

		task.executeTask(createRequestGetPaidLoans(AdapterTestConstants.MSISDN));

	}

	private TaskRequestType createRequestGetPaidLoans(final String msisdn) {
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
