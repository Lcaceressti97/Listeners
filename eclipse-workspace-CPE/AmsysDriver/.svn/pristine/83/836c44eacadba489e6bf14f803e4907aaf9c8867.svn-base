package hn.com.tigo.amsys.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.amsys.operations.GetTagOperation;
import hn.com.tigo.amsys.util.AmsysTagRequest;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class GetTagOperationTest extends AbstractTest<AmsysTagRequest> {

	public GetTagOperationTest() throws AdapterException {
		super();
	}
	
	@Test
	public void test() throws AdapterException {
		final GetTagOperation operation = new GetTagOperation(this.generateRequest());
		final TaskResponseType response = driver.execute(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Override
	public AmsysTagRequest generateRequest() {
		final AmsysTagRequest request = new AmsysTagRequest();
		request.setCliente("32409");
		request.setPais("HON");
		return request;
	}

}
