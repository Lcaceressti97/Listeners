package hn.com.tigo.josm.orchestrator.adapter.zerobalance;

import static org.junit.Assert.*;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeStatusMockTaskTest extends AbstractTest{

	public ChangeStatusMockTaskTest() throws Exception {
		super("java:global/ZeroBalancePlatformAdapter/ZeroBalancePlatformChangeStatusMockTask");
	}

	@Test
	public void successTest() {
		try {
			TaskResponseType response = task.executeTask(createRequestChangeStatus("99569702", "4","7"));
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	private TaskRequestType createRequestChangeStatus(final String subscriberId,final String statusOld,final String statusNew) {
		final ParameterArray params = new ParameterArray();
		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId("123");
		ParameterType param = new ParameterType();	
		param.setName("SUBSCRIBER_ID");
		param.setValue(subscriberId);
		params.getParameter().add(param);
		if (statusOld != null) {
			param = new ParameterType();
			param.setName("OLD_STATUS");
			param.setValue(statusOld);
			params.getParameter().add(param);
		}
		if (statusNew != null) {
			param = new ParameterType();
			param.setName("NEW_STATUS");
			param.setValue(statusNew);
			params.getParameter().add(param);
		}
		request.setParameters(params);
		return request;
	}


}
