package hn.com.tigo.josm.drivers.as400.entity.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.core.GetSubscriberBasicInfoOperation;

public class GetSubscribersBasicInfoOperationTest extends AbstractDriverTest {

	public GetSubscribersBasicInfoOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void success() throws AdapterException {
		final GetSubscriberBasicInfoOperation operation = new GetSubscriberBasicInfoOperation();
		operation.setSubscriberId("99569702");
		operation.setFetchTime(true);
		final TaskResponseType response = driver.execute(operation);
		assertEquals(0, response.getResponseCode());
	}
	
	@Test
	public void subscriberNotFound() {
		try {
			final GetSubscriberBasicInfoOperation operation = new GetSubscriberBasicInfoOperation();
			operation.setSubscriberId("88554477");
			operation.setFetchTime(true);
			driver.execute(operation);
		} catch (AdapterException e) {
			assertEquals("AS400 Subscriber Not Found.", e.getMessage());
		}
	}

}
