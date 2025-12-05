package hn.com.tigo.josm.orchestrator.adapter.ckg;

import static org.junit.Assert.*;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class CkgGetMockTaskTest extends AbstractTest{
	
	public CkgGetMockTaskTest() throws Exception {
		super("java:global/ckg-ejb/CkgGetMockTask");
	}

	@Test
	public void test() {
		try {
			TaskResponseType response = task.executeTask(createRequestGet("TYPE", "ASSET", "98000054", "PLATFORM", "AS400"));
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	private TaskRequestType createRequestGet(final String typeName, final String typeValue, final String detailValue, final String parameterName, final String parameterValue) {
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


		param = new ParameterType();
		param.setName("ENTITY_DETAIL_VALUE");
		param.setValue(detailValue);
		params.getParameter().add(param);
		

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
