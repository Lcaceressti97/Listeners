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

public class SiebelUpdateStatusNotificationTaskTest extends SiebelAbstractTest{

	public SiebelUpdateStatusNotificationTaskTest() throws Exception {
		super("java:global/siebel-ejb/SiebelUpdateStatusNotificationTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	
	@Test
	public void test() {
		try {
			TaskResponseType response = task.executeTask(createRequest("123", "9999999", "R", "R", "24402096"));
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	@Test
	public void nullParam() {
		try {
			task.executeTask(createRequest(null, "9999999", "R", "R", null));
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(202, e.getErrorCode());
		}
	}
	

	public TaskRequestType createRequest(String transactionId, String subscriber, String currentStatus, String previousStatus, 
			String annex){
		final TaskRequestType request = new TaskRequestType();
		final ParameterArray params = new ParameterArray();
		
		request.setTransactionId(transactionId);
		
		ParameterType param = new ParameterType();
		param.setName(SiebelAdapterConstant.SUSCRIBER);
		param.setValue(subscriber);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.CURRENT_STATUS);
		param.setValue(currentStatus);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.PREVIOUS_STATUS);
		param.setValue(previousStatus);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.ANNEX);
		param.setValue(annex);
		params.getParameter().add(param);
		
		request.setParameters(params);
		return request;
	}
	
}
