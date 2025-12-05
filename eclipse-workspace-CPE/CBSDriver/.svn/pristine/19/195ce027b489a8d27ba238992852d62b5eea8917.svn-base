package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.CustAccessCode;
import com.huawei.bme.cbsinterface.bcservices.CustDeactivationRequest;
import com.huawei.bme.cbsinterface.bcservices.CustDeactivationRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.CustDeactivationOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class CustDeactivationOperationTest extends AbstractTest {

	public CustDeactivationOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void test() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		final CustDeactivationOperation operation = new CustDeactivationOperation(this.generateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}
	
	public void failTest() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		final CustDeactivationOperation operation = new CustDeactivationOperation(this.generateRequest());
		driver.executeDriver(operation);
	}

	private CustDeactivationRequestMsg generateRequest() throws UnknownHostException, AdapterException {

		final CustAccessCode custAccessCode = new CustAccessCode();
		custAccessCode.setCustomerKey("1234Test");

		final CustDeactivationRequest custDeactivationRequest = new CustDeactivationRequest();
		custDeactivationRequest.setCustAccessCode(custAccessCode);
		custDeactivationRequest.setOpType("2");

		final CustDeactivationRequestMsg request = new CustDeactivationRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setCustDeactivationRequest(custDeactivationRequest);
		return request;
	}

}
