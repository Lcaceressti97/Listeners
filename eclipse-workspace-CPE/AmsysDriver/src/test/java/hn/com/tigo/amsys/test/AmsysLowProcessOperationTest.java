package hn.com.tigo.amsys.test;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Test;

import com.tigo.commons.basicrequest.v1.schema.BasicRequestType;
import com.tigo.enterprise.amsyslowprocess.lowprocessservice.v1.schema.BasicAmsyslowProcessRequestType;

import hn.com.tigo.amsys.operations.AmsysLowProcessOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class AmsysLowProcessOperationTest extends AbstractTest<BasicAmsyslowProcessRequestType> {

	public AmsysLowProcessOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void test() throws AdapterException {
		final AmsysLowProcessOperation operation = new AmsysLowProcessOperation(this.generateRequest());
		final TaskResponseType response = driver.execute(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Override
	public BasicAmsyslowProcessRequestType generateRequest() {

		final BasicRequestType basicRequest = new BasicRequestType();
		basicRequest.setExternalApplicationID("CPE");
		basicRequest.setExternalTransactionID(UUID.randomUUID().toString());

		final BasicAmsyslowProcessRequestType request = new BasicAmsyslowProcessRequestType();
		request.setSubscriberNumber("99945832");
		request.setBasicRequest(basicRequest);

		return request;
	}

}
