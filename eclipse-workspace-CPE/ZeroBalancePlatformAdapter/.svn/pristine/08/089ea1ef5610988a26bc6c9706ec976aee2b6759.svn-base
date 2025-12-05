package hn.com.tigo.josm.orchestrator.adapter.zerobalance;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class GetFamiliesTaskTest extends AbstractTest{

	public GetFamiliesTaskTest() throws Exception {
		super("java:global/ZeroBalancePlatformAdapter/ZeroBalancePlatformGetFamiliesTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void successTest() {
		try {
			TaskResponseType response = task.executeTask(createRequestGetFamilies());
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}


	private TaskRequestType createRequestGetFamilies() {
		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId("123");
		return request;
	}


}
