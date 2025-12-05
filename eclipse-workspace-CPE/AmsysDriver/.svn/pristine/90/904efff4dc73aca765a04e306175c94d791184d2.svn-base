package hn.com.tigo.amsys.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.amsys.operations.GetContractsOperation;
import hn.com.tigo.amsys.util.AmsysContractRequest;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class GetContractsOperationTest extends AbstractTest<AmsysContractRequest> {

	public GetContractsOperationTest() throws AdapterException {
		super();
	}
	
	@Test
	public void test() throws AdapterException {
		final GetContractsOperation operation = new GetContractsOperation(this.generateRequest());
		final TaskResponseType response = driver.execute(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Override
	public AmsysContractRequest generateRequest() {
		
		final AmsysContractRequest request = new AmsysContractRequest();
		request.setServicio("NA");
		request.setIdProducto("NA");
		request.setCliente(32409L);
		return request;
	}

}
