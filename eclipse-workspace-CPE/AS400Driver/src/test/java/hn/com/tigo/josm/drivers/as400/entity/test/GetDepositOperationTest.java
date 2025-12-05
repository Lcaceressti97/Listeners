package hn.com.tigo.josm.drivers.as400.entity.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.core.GetDepositOperation;

public class GetDepositOperationTest extends AbstractDriverTest {

	public GetDepositOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void test() {
		try {
			final GetDepositOperation operation = new GetDepositOperation("880");
			final TaskResponseType response = driver.execute(operation);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	@Test
	public void planCodeNotExist() {
		try {
			final GetDepositOperation operation = new GetDepositOperation("53");
			driver.execute(operation);
		} catch (AdapterException e) {
			assertEquals(209, e.getErrorCode());
		}
	}

}
