package hn.com.tigo.josm.orchestrator.pretups.driver.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.pretups.driver.operations.TransferPretupsOperation;
import hn.com.tigo.josm.orchestrator.pretups.driver.request.PretupsDirectTransferRequest;

public class TransferPretupsOperationTest extends AbstractTest {

	public TransferPretupsOperationTest() throws AdapterException {
		
	}

	@Test
	public void testSuccess() throws AdapterException {
		final TransferPretupsOperation operation = new TransferPretupsOperation(request());
	
			final TaskResponseType response = driver.executeDriver(operation);
		
	}

	public PretupsDirectTransferRequest request() {
		final PretupsDirectTransferRequest entity = new PretupsDirectTransferRequest();
		entity.setExtCode("1541275144");
		entity.setExtnwCode("TH");
		entity.setExtprefix("PR");
		entity.setExtSequenceName("SEQ_REV_EPIN");
		entity.setExtTxnDate("14/01/19");
		entity.setMsisdn("94527729");
		entity.setPaymentDate("");
		entity.setPaymentType("CASH");
		entity.setProductCode("110");
		entity.setQty(2.0);
		entity.setRefnumber("C2SCV-R151");
		entity.setRemarks("Recarga por Comission POS");
		entity.setTrfCategory("SALE");
		entity.setType("O2CINTREQ");

		return entity;
	}

}
