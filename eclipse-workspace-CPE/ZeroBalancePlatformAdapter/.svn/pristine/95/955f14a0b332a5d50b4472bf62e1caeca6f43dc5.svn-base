package hn.com.tigo.josm.orchestrator.adapter.zerobalance;

import static org.junit.Assert.*;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeNumberTaskTest extends AbstractTest{

	public ChangeNumberTaskTest() throws Exception {
		super("java:global/ZeroBalancePlatformAdapter/ZeroBalancePlatformChangeNumberTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void successTest() {
		try {
			TaskResponseType response = task.executeTask(createRequestChangeNumber("99569702", "99569704"));
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	@Test
	public void noMSISDNTest() {
		try {
			task.executeTask(createRequestChangeNumber("99569702", null));
			fail("Test failed, must catch exception.");
		} catch (AdapterException e) {
			assertEquals(202, e.getErrorCode());
		}
	}

	private TaskRequestType createRequestChangeNumber(final String msisdnOld,final String msisdnNew) {
		final ParameterArray params = new ParameterArray();
		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId("123");
		ParameterType param = new ParameterType();	
		if (msisdnOld != null) {
			param.setName("MSISDN_OLD");
			param.setValue(msisdnOld);
			params.getParameter().add(param);
		}
		if (msisdnNew != null) {
			param = new ParameterType();
			param.setName("MSISDN_NEW");
			param.setValue(msisdnNew);
			params.getParameter().add(param);
		}
		request.setParameters(params);
		return request;
	}

}
