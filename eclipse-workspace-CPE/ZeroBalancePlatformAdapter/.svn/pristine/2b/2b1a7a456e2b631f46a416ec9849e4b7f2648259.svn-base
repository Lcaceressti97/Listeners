package hn.com.tigo.josm.orchestrator.adapter.zerobalance;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class RegisterDefaultScoringMockTaskTest extends AbstractTest{

	public RegisterDefaultScoringMockTaskTest() throws Exception {
		super("java:global/ZeroBalancePlatformAdapter/ZeroBalancePlatformRegisterDefaultScoringMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void successTest() {
		try {
			TaskResponseType response = task.executeTask(createRequestRegisterDefaultScoring(AdapterTestConstants.BAD_MSISDN));
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	private TaskRequestType createRequestRegisterDefaultScoring(final String msisdn) {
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
