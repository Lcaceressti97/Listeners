/**
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.ckg;

import static org.junit.Assert.*;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class CkgSetTaskTest extends AbstractTest {

	public CkgSetTaskTest() throws Exception {
		super("java:global/ckg-ejb/CkgSetTask");
	}

	@Test
	public void test() {
		try {
			TaskResponseType response = task.executeTask(createRequestSet("SERVICE_ACCOUNT", "8", "AS400", "44444"));
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	@Test
	public void noTypeTest() {
		try {
			task.executeTask(createRequestSet(null, "8", "AS400", "44444"));
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(202, e.getErrorCode());
		}
	}

	@Test
	public void noSequenceTest() {
		try {
			task.executeTask(createRequestSet("SERVICE_ACCOUNT", null, "AS400", "44444"));
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(202, e.getErrorCode());
		}
	}

	@Test
	public void noSystemTest() {
		try {
			task.executeTask(createRequestSet("SERVICE_ACCOUNT", "8", null, "44444"));
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(202, e.getErrorCode());
		}
	}

	@Test
	public void noParamTest() {
		try {
			task.executeTask(createRequestSet("SERVICE_ACCOUNT", "8", "AS400", null));
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(202, e.getErrorCode());
		}
	}
	
	/**
	 * Issue reported when the response is code 3.
	 */
	@Test
	public void nullPointer() {
		try {
			task.executeTask(createRequestSetFailed("ASSET1", "8", "AS400", "44444"));
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(211, e.getErrorCode());
		}
	}

	private TaskRequestType createRequestSetFailed(final String type, final String sequence, String system, String value) {

		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId("123");

		final ParameterArray params = new ParameterArray();
		ParameterType param = new ParameterType();
		param.setName("TYPE_1");
		param.setValue(type);
		params.getParameter().add(param);

		param = new ParameterType();
		param.setName("SEQUENCE_1");
		param.setValue(sequence);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName("SYSTEM_1");
		param.setValue(system);
		params.getParameter().add(param);

		param = new ParameterType();
		param.setName("VALUE_1");
		param.setValue(value);
		params.getParameter().add(param);

		request.setParameters(params);
		return request;
	}

	private TaskRequestType createRequestSet(final String type, final String sequence, final String system,
			final String value) {

		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId("123");

		final ParameterArray params = new ParameterArray();
		ParameterType param = new ParameterType();
		param.setName("TYPE_1");
		param.setValue(type);
		params.getParameter().add(param);

		param = new ParameterType();
		param.setName("SEQUENCE_1");
		param.setValue(sequence);
		params.getParameter().add(param);

		param = new ParameterType();
		param.setName("SYSTEM_1");
		param.setValue(system);
		params.getParameter().add(param);

		param = new ParameterType();
		param.setName("VALUE_1");
		param.setValue(value);
		params.getParameter().add(param);

		request.setParameters(params);
		return request;
	}

}
