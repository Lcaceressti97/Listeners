package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bbcommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequest;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequest.QueryObj;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.QueryFreeUnitAcumulatedOperation;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class QueryFreeUnitAcumulatedOperationTest extends AbstractTest {

	public QueryFreeUnitAcumulatedOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void executeSuccess() throws UnknownHostException {
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(DriverTest.subscriber);

		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);

		final QueryFreeUnitRequest value = new QueryFreeUnitRequest();
		value.setQueryObj(queryObj);

		try {
			final QueryFreeUnitRequestMsg request = new QueryFreeUnitRequestMsg();
			request.setRequestHeader(createRequestHeader());
			request.setQueryFreeUnitRequest(value);

			final QueryFreeUnitAcumulatedOperation operation = new QueryFreeUnitAcumulatedOperation(request,
					String.valueOf(DriverTest.suplementaryOfferingId));
			driver.executeDriver(operation);
		} catch (AdapterException e) {
			assertEquals(e.getMessage(), CbsDriverConstants.ERROR_MESSAGE_NO_DATA_FOUNT);
		}
	}

	@Test(expected = AdapterException.class)
	public void executeFailed() throws AdapterException, UnknownHostException {
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(null);

		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);

		final QueryFreeUnitRequest value = new QueryFreeUnitRequest();
		value.setQueryObj(queryObj);

		final QueryFreeUnitRequestMsg request = new QueryFreeUnitRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setQueryFreeUnitRequest(value);

		final QueryFreeUnitAcumulatedOperation operation = new QueryFreeUnitAcumulatedOperation(request, "968045098");
		driver.executeDriver(operation);
	}

}
