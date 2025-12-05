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

public class GetNumberListTaskTest extends AbstractTest{

	private static Task _getNumberListTask;
	private static Task _getNumberListMockTask;
	
	public GetNumberListTaskTest() throws Exception{
		super();
		_getNumberListTask = (Task) container.getContext().lookup("java:global/callLocking-adapter/GetAllNumberListTask");
		_getNumberListMockTask = (Task) container.getContext().lookup("java:global/callLocking-adapter/GetAllNumberListMockTask");
	}
	
	@Test
	public void getAllNumbers() {
		TaskResponseType response;
		try {
			TaskRequestType taskType  = generateResponse("company_id", "31");
			response = this.getTaskresponse(taskType);
			Assert.assertEquals(0,  response.getResponseCode());
			imprimir(response, "getAllNumbers");
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
		
		
	}
	
	@Test
	public void getAllNumbersMock() {
		TaskResponseType response;
		try {
			TaskRequestType taskType  = generateResponse("company_id", "31");
			response = this.getMockTaskresponse(taskType);
			Assert.assertEquals(0,  response.getResponseCode());
			
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
		
		
	}
	
	public TaskRequestType generateResponse(String company, String company_id) throws AdapterException{
		
		final TaskRequestType taskType = new TaskRequestType();
		taskType.setTransactionId("JUNIT");
		
		final ParameterArray parameters = new ParameterArray();
		final List<ParameterType> parameter = new ArrayList<>();
		
		parameter.add(setParameterType(company, company_id));
		
		parameters.getParameter().addAll(parameter);
		taskType.setParameters(parameters);
		
		return taskType;	
	
	}
	
	private TaskResponseType getTaskresponse(TaskRequestType request) throws AdapterException{
		return _getNumberListTask.executeTask(request);
	}
	
	private TaskResponseType getMockTaskresponse(TaskRequestType request) throws AdapterException{
		return _getNumberListMockTask.executeTask(request);
	}

	
	
	
	
}
