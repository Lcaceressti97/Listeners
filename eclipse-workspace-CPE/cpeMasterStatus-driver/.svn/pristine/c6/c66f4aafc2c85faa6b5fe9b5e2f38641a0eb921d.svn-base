package hn.com.tigo.josm.orchestrator.driver.ms.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ms.driver.core.Driver;
import hn.com.tigo.josm.orchestrator.ms.driver.operations.ChangeStateOperation;

public class ChangeStateOperationTest extends AbstractTest {

	public ChangeStateOperationTest() throws Exception {
		super();
	}
	
	@Test
	public void test() {
		try {
			final Driver driver = new Driver();
			final TaskResponseType response = driver.execute(new ChangeStateOperation(DriverTest.NEW_SUBSCRIBER, DriverTest.STATE));
			assertEquals(response.getResponseCode(), 0);
		} catch (AdapterException e) {
			e.printStackTrace();
			fail();
		}
	}

}
