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

public class GetListByNumberTaskTest extends AbstractTest{

	private static Task getListByNumberTask;
	private static Task getListByNumberMockTask;
	public GetListByNumberTaskTest() throws Exception {
		super();
		getListByNumberTask = (Task) container.getContext().lookup("java:global/callLocking-adapter/GetListByNumberTask");
		getListByNumberMockTask = (Task) container.getContext().lookup("java:global/callLocking-adapter/GetListByNumberMockTask");
	}
	
	@Test
	public void getListByNumberTest(){
		TaskResponseType response;
		try {
			TaskRequestType taskType = generateResponse("33060772", "31");
			response = getTaskresponse(taskType);
			Assert.assertEquals(0,  response.getResponseCode());
			
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	@Test
	public void getListByNumberTest2(){
		TaskResponseType response;
		try {
			TaskRequestType taskType = generateResponse("33060773", "31");
			response = getTaskresponse(taskType);
			Assert.assertEquals(0,  response.getResponseCode());
			
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	@Test
	public void getListByNumberTest3(){
		TaskResponseType response;
		try {
			TaskRequestType taskType = generateResponse("33060774", "31");
			response = getTaskresponse(taskType);
			Assert.assertEquals(0,  response.getResponseCode());
			
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	@Test
	public void getListByNumberMockTest(){
		TaskResponseType response;
		try {
			TaskRequestType taskType = generateResponse("33060772", "31");
			response = getMockTaskresponse(taskType);
			Assert.assertEquals(0,  response.getResponseCode());
			
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	

	public TaskRequestType generateResponse(String phone_number, String company_id) throws AdapterException{
		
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
	
	private TaskResponseType getTaskresponse(TaskRequestType request) throws AdapterException{
		return getListByNumberTask.executeTask(request);
	}
	
	private TaskResponseType getMockTaskresponse(TaskRequestType request) throws AdapterException{
		return getListByNumberMockTask.executeTask(request);
	}

}
