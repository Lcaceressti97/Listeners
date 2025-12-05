package hn.com.tigo.josm.orchestrator.pretups.driver.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.pretups.driver.operations.GetBalancePretupsOperation;
import hn.com.tigo.josm.orchestrator.pretups.driver.request.GetBalancePretupsRequest;

public class GetBalancePretupsOperationTest extends AbstractTest {

	public GetBalancePretupsOperationTest() throws AdapterException {
		
	}

	@Test
	public void testSuccess() {
		final GetBalancePretupsOperation operation = new GetBalancePretupsOperation(request());
		try {
			final TaskResponseType response = driver.executeDriver(operation);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}

	}
	
	public GetBalancePretupsRequest request() {
		final GetBalancePretupsRequest entity = new GetBalancePretupsRequest();
	
		entity.setType("EXUSRBALREQ");
		entity.setDate("14/01/19");
		entity.setExtnwCode("TH");
		entity.setMsisdn(94511390);
		entity.setPin("");
		entity.setLoginId("");
		entity.setPassword("");
		entity.setExtCode("");
		entity.setExtRefNum("");
		
		
		return entity;
	}

	
	
}
