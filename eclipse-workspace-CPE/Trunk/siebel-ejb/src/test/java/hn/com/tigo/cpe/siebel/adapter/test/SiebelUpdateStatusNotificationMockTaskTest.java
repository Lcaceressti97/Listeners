package hn.com.tigo.cpe.siebel.adapter.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.siebel.common.SiebelAdapterConstant;

public class SiebelUpdateStatusNotificationMockTaskTest extends SiebelAbstractTest{

	public SiebelUpdateStatusNotificationMockTaskTest() throws Exception {
		super("java:global/siebel-ejb/SiebelUpdateStatusNotificationMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	
	@Test
	public void test() {
		try {
			TaskResponseType response = new TaskResponseType();
			final ParameterArray params = new ParameterArray();
			final TaskRequestType request = new TaskRequestType();
			request.setTransactionId("123");
			
			ParameterType param = new ParameterType();
			param.setName(SiebelAdapterConstant.SUSCRIBER);
			param.setValue("9999999");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.CURRENT_STATUS);
			param.setValue("R");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.PREVIOUS_STATUS);
			param.setValue("R");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.ANNEX);
			param.setValue("24402096");
			params.getParameter().add(param);
			
			request.setParameters(params);
			response = task.executeTask(request);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
}
