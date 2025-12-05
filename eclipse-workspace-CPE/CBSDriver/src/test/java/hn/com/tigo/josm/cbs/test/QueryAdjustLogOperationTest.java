package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.math.BigInteger;
import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.arservices.QueryAdjustLogRequest;
import com.huawei.bme.cbsinterface.arservices.QueryAdjustLogRequest.QueryObj;
import com.huawei.bme.cbsinterface.arservices.QueryAdjustLogRequestMsg;
import com.huawei.cbs.ar.wsservice.arcommon.SubAccessCode;

import hn.com.tigo.josm.cbs.driver.operations.QueryAdjustLogOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class QueryAdjustLogOperationTest extends AbstractTest {

	public QueryAdjustLogOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void adjustmentSuccess() throws UnknownHostException, AdapterException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setSubscriberKey(DriverTest.subscriber);

		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);

		final QueryAdjustLogRequest value = new QueryAdjustLogRequest();
		value.setQueryObj(queryObj);
		value.setBeginRowNum(BigInteger.ZERO);
		value.setTotalRowNum(BigInteger.valueOf(2));
		value.setFetchRowNum(BigInteger.valueOf(2));
		value.setStartTime("20170101000000");
		value.setEndTime("20181231000000");

		final QueryAdjustLogRequestMsg request = new QueryAdjustLogRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setQueryAdjustLogRequest(value);

		final QueryAdjustLogOperation queryAdjustment = new QueryAdjustLogOperation(request);
		final TaskResponseType response = driver.executeDriver(queryAdjustment);
		assertEquals(response.getResponseCode(), 0);
	}

	@Test
	public void adjustmentFail() throws UnknownHostException {
		try {
			final SubAccessCode subAccessCode = new SubAccessCode();
			subAccessCode.setSubscriberKey("94593543");

			final QueryObj queryObj = new QueryObj();
			queryObj.setSubAccessCode(subAccessCode);

			final QueryAdjustLogRequest value = new QueryAdjustLogRequest();
			value.setQueryObj(queryObj);
			value.setBeginRowNum(BigInteger.ZERO);
			value.setTotalRowNum(BigInteger.valueOf(2));
			value.setFetchRowNum(BigInteger.valueOf(2));
			value.setStartTime("20170101000000");
			value.setEndTime("20181231000000");

			final QueryAdjustLogRequestMsg request = new QueryAdjustLogRequestMsg();
			request.setRequestHeader(createRequestHeader());
			request.setQueryAdjustLogRequest(value);

			final QueryAdjustLogOperation queryAdjustment = new QueryAdjustLogOperation(request);
			driver.executeDriver(queryAdjustment);
		} catch (AdapterException e) {
			assertEquals(e.getPlatformError(), "102050522");
		}
	}

}
