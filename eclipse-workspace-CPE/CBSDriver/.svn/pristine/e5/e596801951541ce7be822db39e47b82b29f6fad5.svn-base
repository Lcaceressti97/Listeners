package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequest;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequest.QueryObj;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequest.QueryObj.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.QueryCustomerInfoBySubsKeyOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class QueryCustomerInfoBySubsKeyOperationTest extends AbstractTest {
	
	public QueryCustomerInfoBySubsKeyOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void executeSuccess() throws AdapterException, UnknownHostException {
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(DriverTest.subscriber);
		
		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);
		
		final QueryCustomerInfoRequest value = new QueryCustomerInfoRequest();
		value.setQueryObj(queryObj);
		
		final QueryCustomerInfoRequestMsg request = new QueryCustomerInfoRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setQueryCustomerInfoRequest(value);
		
		final QueryCustomerInfoBySubsKeyOperation operation = new QueryCustomerInfoBySubsKeyOperation(request);
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}
	
	@Test(expected=AdapterException.class)
	public void executeFailed() throws AdapterException, UnknownHostException {
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(null);
		
		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);
		
		final QueryCustomerInfoRequest value = new QueryCustomerInfoRequest();
		value.setQueryObj(queryObj);
		
		final QueryCustomerInfoRequestMsg request = new QueryCustomerInfoRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setQueryCustomerInfoRequest(value);
		
		final QueryCustomerInfoBySubsKeyOperation operation = new QueryCustomerInfoBySubsKeyOperation(request);
		driver.executeDriver(operation);
	}

}
