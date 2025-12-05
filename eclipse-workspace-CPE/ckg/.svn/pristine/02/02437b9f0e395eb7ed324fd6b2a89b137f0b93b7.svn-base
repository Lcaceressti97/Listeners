package hn.com.tigo.josm.orchestrator.adapter.ckg;

import static org.junit.Assert.*;

import java.util.UUID;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class CkgGetKeyMockTaskTest extends AbstractTest {

	public CkgGetKeyMockTaskTest() throws Exception {
		super("java:global/ckg-ejb/CkgGetKeyMockTask");
	}

	@Test
	public void test() {
		try {
			TaskResponseType response = task.executeTask(createRequestGetKey("BILLING_ACCOUNT"));
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	// @Test
	public void test2() {
		try {
			TaskResponseType response = task.executeTask(createRequestGetKey("BILLING_ACCOUNT"));
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	private TaskRequestType createRequestGetKey(final String type) {

		final ParameterType param = new ParameterType();
		param.setName("TYPE");
		param.setValue(type);

		final ParameterArray params = new ParameterArray();
		params.getParameter().add(param);

		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId(UUID.randomUUID().toString());
		request.setParameters(params);

		return request;
	}

}
