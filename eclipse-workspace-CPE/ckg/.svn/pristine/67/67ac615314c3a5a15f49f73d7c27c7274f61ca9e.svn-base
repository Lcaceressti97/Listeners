package hn.com.tigo.josm.orchestrator.adapter.ckg;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class CkgGetTaskTest extends AbstractTest {

	public CkgGetTaskTest() throws Exception {
		super("java:global/ckg-ejb/CkgGetTask");
	}

	//@Test
	public void test() {
		try {
			TaskResponseType response = task
					.executeTask(createRequestGet("TYPE", "ASSET", "98000054", "PLATFORM", "AS400"));
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	//@Test
	public void noParamsTest() {
		try {
			task.executeTask(createRequestGet("TYPE", "ASSET", "98000054", null, null));
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(202, e.getErrorCode());
		}
	}

	//@Test
	public void noDetailValueTest() {
		try {
			task.executeTask(createRequestGet("TYPE", "ASSET", null, "PLATFORM", "AS400"));
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(202, e.getErrorCode());
		}
	}

	@Test
	public void noTypeTest() {
		try {
			task.executeTask(createRequestGet(null, null, "98000054", "PLATFORM", "AS400"));
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(202, e.getErrorCode());
		}
	}

	private TaskRequestType createRequestGet(final String typeName, final String typeValue, final String detailValue,
			final String parameterName, final String parameterValue) {
		final ParameterArray params = new ParameterArray();
		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId("123");
		ParameterType param = new ParameterType();
		param.setName("ENTITY_TYPE_NAME");
		param.setValue(typeName);
		params.getParameter().add(param);

		param = new ParameterType();
		param.setName("ENTITY_TYPE_VALUE");
		param.setValue(typeValue);
		params.getParameter().add(param);

		if (detailValue != null) {
			param = new ParameterType();
			param.setName("ENTITY_DETAIL_VALUE");
			param.setValue(detailValue);
			params.getParameter().add(param);
		}

		param = new ParameterType();
		param.setName("PARAMETER_NAME");
		param.setValue(parameterName);
		params.getParameter().add(param);

		param = new ParameterType();
		param.setName("PARAMETER_VALUE");
		param.setValue(parameterValue);
		params.getParameter().add(param);

		request.setParameters(params);
		return request;
	}

}
