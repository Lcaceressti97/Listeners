package hn.com.tigo.josm.orchestrator.pretups.driver.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.pretups.driver.operations.ApplyRechargeOperation;
import hn.com.tigo.josm.orchestrator.pretups.driver.request.ApplyRechargeRequest;

public class ApplyRechargeOperationTest extends AbstractTest {

	public ApplyRechargeOperationTest() throws AdapterException {
		
	}

	@Test
	public void testSuccess() throws AdapterException {
		final ApplyRechargeOperation operation = new ApplyRechargeOperation(request());
		
			final TaskResponseType response = driver.executeDriver(operation);
			
	}
	
	public ApplyRechargeRequest request() {
		final ApplyRechargeRequest entity = new ApplyRechargeRequest();
		entity.setAmount(1);
		entity.setDate("14/01/19");
		entity.setExtCode("22635720");
		entity.setExtnwCode("TH");
		entity.setExtRefNum("201914010012");
		entity.setLanguage1("");
		entity.setLanguage2("");
		entity.setLoginId("");
		entity.setMsisdn(94511390);
		entity.setMsisdn2(94519008);
		entity.setPassword("");
		entity.setPin("");
		entity.setSelector("1");
		entity.setType("EXUSRBALREQ");
		return entity;
	}

	
}
