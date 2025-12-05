package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.net.UnknownHostException;

import org.junit.Ignore;
import org.junit.Test;

import com.huawei.bme.cbsinterface.arservices.QueryRechargeLogRequest;
import com.huawei.bme.cbsinterface.arservices.QueryRechargeLogRequest.QueryObj;
import com.huawei.bme.cbsinterface.arservices.QueryRechargeLogRequestMsg;
import com.huawei.cbs.ar.wsservice.arcommon.SubAccessCode;

import hn.com.tigo.josm.cbs.driver.operations.QueryRechargeLogOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

@Ignore
public class QueryRechargeLogOperationTest extends AbstractTest {

	public QueryRechargeLogOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void executeSuccess() throws AdapterException, UnknownHostException {
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(DriverTest.subscriber);

		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);

		final QueryRechargeLogRequest value = new QueryRechargeLogRequest();
		value.setQueryObj(queryObj);
		value.setTotalRowNum(10);
		value.setBeginRowNum(0);
		value.setFetchRowNum(10);
		value.setStartTime("20180101000000");
		value.setEndTime("20180425235900");

		final QueryRechargeLogRequestMsg request = new QueryRechargeLogRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setQueryRechargeLogRequest(value);

		final QueryRechargeLogOperation operation = new QueryRechargeLogOperation(request, "97672712", 1, null, 0);
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Test
	public void executeFailed() throws UnknownHostException {
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity("97799973");

		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);

		final QueryRechargeLogRequest value = new QueryRechargeLogRequest();
		value.setQueryObj(queryObj);
		value.setTotalRowNum(10);
		value.setBeginRowNum(0);
		value.setFetchRowNum(10);
		value.setStartTime("20180101000000");
		value.setEndTime("2018123123590000");

		try {
			final QueryRechargeLogRequestMsg request = new QueryRechargeLogRequestMsg();
			request.setRequestHeader(createRequestHeader());
			request.setQueryRechargeLogRequest(value);
			final QueryRechargeLogOperation operation = new QueryRechargeLogOperation(request, "97672712", 1, null, 0);
			driver.executeDriver(operation);
		} catch (AdapterException e) {
			assertTrue(e.getMessage().equals("Internal Server Error"));
		}
	}

}
