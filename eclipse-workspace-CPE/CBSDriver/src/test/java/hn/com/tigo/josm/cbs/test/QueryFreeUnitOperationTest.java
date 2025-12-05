package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bbcommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequest;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequest.QueryObj;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.QueryFreeUnitOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class QueryFreeUnitOperationTest extends AbstractTest {

	public QueryFreeUnitOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void executeSuccess() throws AdapterException, UnknownHostException {
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(DriverTest.subscriber);

		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);

		final QueryFreeUnitRequest value = new QueryFreeUnitRequest();
		value.setQueryObj(queryObj);

		final QueryFreeUnitRequestMsg request = new QueryFreeUnitRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setQueryFreeUnitRequest(value);

		final QueryFreeUnitOperation operation = new QueryFreeUnitOperation(request);
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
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

		final QueryFreeUnitOperation operation = new QueryFreeUnitOperation(request);
		driver.executeDriver(operation);
	}
}
