package hn.com.tigo.josm.orchestrator.adapter.ckg;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class CkgGetKeyTaskTest extends AbstractTest{

	public CkgGetKeyTaskTest() throws Exception {
		super("java:global/ckg-ejb/CkgGetKeyTask");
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
	
	@Test
	public void getKeyInvalidTest() {
		try {
			task.executeTask(createRequestGetKey("999999999"));
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(211, e.getErrorCode());
		}
	}
	
	@Test
	public void getNullKeyTest() {
		try {
			task.executeTask(createRequestGetKey(null));
			fail("Test failed, it should catch exception..");
		} catch (AdapterException e) {
			assertEquals(202, e.getErrorCode());
		}
	}
	
	
	private TaskRequestType createRequestGetKey(final String type) {
		final ParameterArray params = new ParameterArray();
		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId("123");
		ParameterType param = new ParameterType();
		param.setName("TYPE");
		param.setValue(type);
		params.getParameter().add(param);
		request.setParameters(params);
		return request;
	}

}
