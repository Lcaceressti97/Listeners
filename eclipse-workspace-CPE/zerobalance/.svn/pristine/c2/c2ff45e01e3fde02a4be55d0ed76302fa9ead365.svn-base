package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.test;

import static org.junit.Assert.*;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations.GetFamiliesOperation;

public class GetFamiliesOperationTest extends AbstractTest{

	@Test
	public void test() {
		final GetFamiliesOperation operation = new GetFamiliesOperation();
		try {
			final TaskResponseType response = driver.executeDriver(operation);
			assertEquals(0, response.getResponseCode());
		} catch(AdapterException e) {
			fail(e.getMessage());
		}
	}

}
