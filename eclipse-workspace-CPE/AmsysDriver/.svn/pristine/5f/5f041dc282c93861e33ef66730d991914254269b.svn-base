package hn.com.tigo.amsys.test;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Test;

import hn.com.tigo.amsys.operations.AmsysNotificationOperation;
import hn.com.tigo.amsys.util.AmsysNotificationRequest;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class AmsysNotificationOperationTest extends AbstractTest<AmsysNotificationRequest> {

	public AmsysNotificationOperationTest() throws AdapterException {
		super();
	}
	
	@Test
	public void test() throws AdapterException {
		final AmsysNotificationOperation operation = new AmsysNotificationOperation(this.generateRequest());
		final TaskResponseType response = driver.execute(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Override
	public AmsysNotificationRequest generateRequest() {
		final AmsysNotificationRequest request = new AmsysNotificationRequest();
		request.setCode("200");
		request.setDescription("a");
		request.setTransaction(UUID.randomUUID().toString());
		request.setEvent("CPE");
		return request;
	}

}
