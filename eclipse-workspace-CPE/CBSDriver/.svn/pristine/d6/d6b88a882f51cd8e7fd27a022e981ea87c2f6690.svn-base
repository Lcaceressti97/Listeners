package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRollBackRequest;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRollBackRequest.DeductObj;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRollBackRequest.DeductObj.AcctAccessCode;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRollBackRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.FeeDeductionRollBackOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class FeeDeductionRollBackOperationTest extends AbstractTest {
	
	private String subscriber;

	public FeeDeductionRollBackOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void test() throws UnknownHostException, AdapterException {
		this.subscriber = DriverTest.subscriber;
		final FeeDeductionRollBackOperation operation = new FeeDeductionRollBackOperation(this.generateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}
	
	@Test(expected = AdapterException.class)
	public void testFail() throws UnknownHostException, AdapterException {
		this.subscriber = null;
		final FeeDeductionRollBackOperation operation = new FeeDeductionRollBackOperation(this.generateRequest());
		driver.executeDriver(operation);
	}

	private FeeDeductionRollBackRequestMsg generateRequest() throws UnknownHostException, AdapterException {
		
		final AcctAccessCode acctAccessCode = new AcctAccessCode();
		acctAccessCode.setPrimaryIdentity(this.subscriber);
		acctAccessCode.setPayType(DriverTest.paymentType);
		
		final DeductObj deductObj = new DeductObj();		
		deductObj.setAcctAccessCode(acctAccessCode);

		final FeeDeductionRollBackRequest feeDeductionRollBackRequest = new FeeDeductionRollBackRequest();
		feeDeductionRollBackRequest.setDeductSerialNo(DriverTest.deductionSerialNo);		
		feeDeductionRollBackRequest.setDeductObj(deductObj);

		final FeeDeductionRollBackRequestMsg request = new FeeDeductionRollBackRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setFeeDeductionRollBackRequest(feeDeductionRollBackRequest);
		return request;
	}

}
