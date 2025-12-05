package hn.com.tigo.josm.orchestrator.driver.ms.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ms.driver.core.Driver;
import hn.com.tigo.josm.orchestrator.ms.driver.operations.ChangeNumberOperation;

public class ChangeNumberOperationTest extends AbstractTest {

	public ChangeNumberOperationTest() throws Exception {
		super();
	}

	@Test
	public void test() {
		try {
			final Driver driver = new Driver();
			final TaskResponseType response = driver.execute(new ChangeNumberOperation(DriverTest.SUBSCRIBER, DriverTest.NEW_SUBSCRIBER));
			assertEquals(response.getResponseCode(), 0);
		} catch (AdapterException e) {
			e.printStackTrace();
			fail();
		}
	}

}
