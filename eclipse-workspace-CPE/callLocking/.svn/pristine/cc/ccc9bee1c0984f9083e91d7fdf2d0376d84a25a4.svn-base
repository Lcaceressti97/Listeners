package hn.com.tigo.josm.orchestrator.adapter.calllocking.test;

import static org.junit.Assert.fail;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class LockNumberListTaskTest extends AbstractTest{

	private static Task lockNumberTask;
	private static Task lockNumberMockTask;
	public LockNumberListTaskTest() throws Exception {
		super();
		lockNumberTask = (Task) container.getContext().lookup("java:global/callLocking-adapter/LockNumberListTask");
		lockNumberMockTask = (Task) container.getContext().lookup("java:global/callLocking-adapter/LockNumberListMockTask");
	}
	
	@Test
	public void getListByNumberTest(){
		TaskResponseType response;
		try {
			TaskRequestType taskType = generateResponse("12345678", "31");
			response = this.geneteTaskResponseType(taskType);
			Assert.assertEquals(0,  response.getResponseCode());
			imprimir(response, "getListByNumberTest");
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	@Test
	public void getListByNumberTest2(){
		TaskResponseType response;
		try {
			TaskRequestType taskType = generateResponse("33060773", "31");
			response = this.geneteTaskResponseType(taskType);
			Assert.assertEquals(0,  response.getResponseCode());
			imprimir(response, "getListByNumberTest");
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	@Test
	public void getListByNumberMockTest(){
		TaskResponseType response;
		try {
			TaskRequestType taskType = generateResponse("33060772", "31");
			response = this.geneteTaskResponseMockType(taskType);
			Assert.assertEquals(0,  response.getResponseCode());
			
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	private TaskRequestType generateResponse(String phone_number, String company_id) throws AdapterException{
		final TaskRequestType taskType = new TaskRequestType();
		taskType.setTransactionId("JUNIT");
		
		final ParameterArray parameters = new ParameterArray();
		final List<ParameterType> parameter = new ArrayList<>();
		
		parameter.add(setParameterType("phone_number", phone_number));
		parameter.add(setParameterType("company_id", company_id));
		
		parameters.getParameter().addAll(parameter);
		taskType.setParameters(parameters);
		
		return taskType;
		
	}	
	
	private TaskResponseType geneteTaskResponseType(TaskRequestType request) throws AdapterException{
		return lockNumberTask.executeTask(request);
	}
	
	private TaskResponseType geneteTaskResponseMockType(TaskRequestType request) throws AdapterException{
		return lockNumberMockTask.executeTask(request);
	}
	 

}
