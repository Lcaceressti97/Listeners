package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bbservices.QueryUnbilledAmountRequest;
import com.huawei.bme.cbsinterface.bbservices.QueryUnbilledAmountRequestMsg;
import com.huawei.bme.cbsinterface.bbservices.QueryUnbilledAmountRequest.AcctAccessCode;

import hn.com.tigo.josm.cbs.driver.common.PaymentType;
import hn.com.tigo.josm.cbs.driver.operations.QueryUnbilledAmountOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class QueryUnbilledAmountOperationTest extends AbstractTest {
	
	private String accountKey;

	public QueryUnbilledAmountOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void test() throws UnknownHostException, AdapterException {
		try {
		this.accountKey = "acctpos2018testkey94505541";
		final QueryUnbilledAmountOperation operation = new QueryUnbilledAmountOperation(this.generateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
		} catch (AdapterException e) {
			
		}
	}
	
	@Test(expected = AdapterException.class)
	public void testFail() throws UnknownHostException, AdapterException {
		this.accountKey = null;
		final QueryUnbilledAmountOperation operation = new QueryUnbilledAmountOperation(this.generateRequest());
		driver.executeDriver(operation);		
	}

	private QueryUnbilledAmountRequestMsg generateRequest() throws UnknownHostException, AdapterException {

		final AcctAccessCode accAccessCode = new AcctAccessCode();
		accAccessCode.setAccountKey(this.accountKey);
		accAccessCode.setPayType(PaymentType.HIBRATE.getValue());

		final QueryUnbilledAmountRequest queryUnbilledAmountRequest = new QueryUnbilledAmountRequest();
		queryUnbilledAmountRequest.setAcctAccessCode(accAccessCode);

		final QueryUnbilledAmountRequestMsg request = new QueryUnbilledAmountRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setQueryUnbilledAmountRequest(queryUnbilledAmountRequest);
		return request;
	}

}
