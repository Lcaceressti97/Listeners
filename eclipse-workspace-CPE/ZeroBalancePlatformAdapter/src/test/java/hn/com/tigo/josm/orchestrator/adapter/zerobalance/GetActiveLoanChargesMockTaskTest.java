package hn.com.tigo.josm.orchestrator.adapter.zerobalance;

import static org.junit.Assert.*;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class GetActiveLoanChargesMockTaskTest extends AbstractTest {

	public GetActiveLoanChargesMockTaskTest() throws Exception {
		super("java:global/ZeroBalancePlatformAdapter/ZeroBalancePlatformGetActiveLoanChargesMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void successTest() {
		try {
			TaskResponseType response = task
					.executeTask(createRequestGetActiveLoanCharges(AdapterTestConstants.MSISDN));
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	private TaskRequestType createRequestGetActiveLoanCharges(final String msisdn) {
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
