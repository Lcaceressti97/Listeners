package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.arservices.QueryInvoiceRequest;
import com.huawei.bme.cbsinterface.arservices.QueryInvoiceRequest.AcctAccessCode;
import com.huawei.bme.cbsinterface.arservices.QueryInvoiceRequest.TimePeriod;
import com.huawei.bme.cbsinterface.arservices.QueryInvoiceRequestMsg;

import hn.com.tigo.josm.cbs.driver.common.PaymentType;
import hn.com.tigo.josm.cbs.driver.operations.QueryInvoiceOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class QueryInvoiceOperationTest extends AbstractTest {

	public QueryInvoiceOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void executeSuccess() throws AdapterException, UnknownHostException {
		
		final AcctAccessCode accAccessCode = new AcctAccessCode();
		accAccessCode.setAccountKey(DriverTest.acctKey);
		accAccessCode.setPayType(PaymentType.POSTPAID.getValue());

		final TimePeriod timePeriod = new TimePeriod();
		timePeriod.setStartTime("20170101000000");
		timePeriod.setEndTime("20180430150000");
		
		final QueryInvoiceRequest value = new QueryInvoiceRequest();
		value.setAcctAccessCode(accAccessCode);
		value.setTimePeriod(timePeriod);
		
		final QueryInvoiceRequestMsg request = new QueryInvoiceRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setQueryInvoiceRequest(value);
		
		final QueryInvoiceOperation operation = new QueryInvoiceOperation(request);
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Test(expected=AdapterException.class)
	public void executeFailed() throws AdapterException, UnknownHostException {
		
		final AcctAccessCode accAccessCode = new AcctAccessCode();
		accAccessCode.setAccountKey(null);
		accAccessCode.setPayType(null);

		final TimePeriod timePeriod = new TimePeriod();
		timePeriod.setStartTime("20180101000000");
		timePeriod.setEndTime("20180430150000");
		
		final QueryInvoiceRequest value = new QueryInvoiceRequest();
		value.setAcctAccessCode(accAccessCode);
		value.setTimePeriod(timePeriod);
		
		final QueryInvoiceRequestMsg request = new QueryInvoiceRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setQueryInvoiceRequest(value);
		
		final QueryInvoiceOperation operation = new QueryInvoiceOperation(request);
		driver.executeDriver(operation);
	}

}
