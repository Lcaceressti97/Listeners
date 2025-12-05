package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.QueryPaymentRelationRequest;
import com.huawei.bme.cbsinterface.bcservices.QueryPaymentRelationRequest.PaymentObj;
import com.huawei.bme.cbsinterface.bcservices.QueryPaymentRelationRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.QueryPaymentRelationOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class QueryPaymentRelationOperationTest extends AbstractTest {

	public QueryPaymentRelationOperationTest() throws AdapterException {
		super();
		
	}

	@Test
	public void test() throws UnknownHostException, AdapterException, JsonProcessingException {
		generateMessageSeq();
		final QueryPaymentRelationOperation operation = new QueryPaymentRelationOperation(this.generateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}
	
	private QueryPaymentRelationRequestMsg generateRequest()
			throws UnknownHostException, AdapterException, JsonProcessingException {
		
	
		SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity("97799973");
		PaymentObj paymentObj = new PaymentObj();
		paymentObj.setSubAccessCode(subAccessCode);
		
		QueryPaymentRelationRequest queryPaymentRelationRequest = new QueryPaymentRelationRequest();
		queryPaymentRelationRequest.setPaymentObj(paymentObj);
		
		final QueryPaymentRelationRequestMsg request = new QueryPaymentRelationRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setQueryPaymentRelationRequest(queryPaymentRelationRequest);

		return request;
	}
}
