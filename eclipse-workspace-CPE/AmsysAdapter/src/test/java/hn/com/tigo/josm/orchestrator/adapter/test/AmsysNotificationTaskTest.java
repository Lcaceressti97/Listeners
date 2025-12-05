package hn.com.tigo.josm.orchestrator.adapter.test;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Test;

import com.fasterxml.jackson.core.JsonProcessingException;

import hn.com.tigo.amsys.util.AmsysNotificationRequest;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.amsys.constants.AmsysConstantsAdapter;

public class AmsysNotificationTaskTest extends AbstractTest {
	
	private static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	public AmsysNotificationTaskTest() throws Exception {
		super("java:global/AmsysAdapter/AmsysNotificationTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	
	@Test
	public void testA() throws AdapterException {
		final TaskResponseType response = task.executeTask(geTaskRequestType());
		assertEquals(response.getResponseCode(), 0);
	}
	
	//@Test(expected = AdapterException.class)
	public void testB() throws AdapterException {
		final String json = "{\"codes\":\"200\",\"description\":\"Exitoso\",\"transaction\":\"5ef8f27d-c0ab-4af4-9c8c-5de394373dff\",\"event\":\"CPE\"}";
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.JSON, json));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(TRANSACTION);
		task.executeTask(taskRequestType);
	}

	@Override
	public TaskRequestType geTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.JSON, this.generateJson()));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(TRANSACTION);
		return taskRequestType;
	}
	
	public String generateJson() {
		final AmsysNotificationRequest request = new AmsysNotificationRequest();
		request.setCode("200");
		request.setDescription("Exitoso");
		request.setTransaction(UUID.randomUUID().toString());
		request.setEvent("CPE");
		
		String json = "";
		try {
			json = objectFactoryCache.getObjectMapper().writeValueAsString(request);
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		return json;
	}

}
