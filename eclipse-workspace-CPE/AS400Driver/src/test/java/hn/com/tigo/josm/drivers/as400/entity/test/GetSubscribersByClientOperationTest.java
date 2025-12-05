package hn.com.tigo.josm.drivers.as400.entity.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.core.GetSubscribersByClientOperation;

public class GetSubscribersByClientOperationTest extends AbstractDriverTest {

	public GetSubscribersByClientOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void test() {
		try {
			final GetSubscribersByClientOperation operation = new GetSubscribersByClientOperation("12345");
			final TaskResponseType response = driver.execute(operation);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

}
