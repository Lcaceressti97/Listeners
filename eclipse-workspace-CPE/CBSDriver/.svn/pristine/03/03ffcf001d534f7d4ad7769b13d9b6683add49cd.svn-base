package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequest;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequest.QueryObj;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequest.QueryObj.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.QueryCustomerInfoByOfferingOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class QueryCustomerInfoByOfferingOperationTest extends AbstractTest {

	public QueryCustomerInfoByOfferingOperationTest() throws AdapterException {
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

		final QueryCustomerInfoByOfferingOperation operation = new QueryCustomerInfoByOfferingOperation(request,
				String.valueOf(DriverTest.offeringID), DriverTest.offeringPurchase,
				String.valueOf(DriverTest.suplementaryOfferingId));
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Test(expected = AdapterException.class)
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

		final QueryCustomerInfoByOfferingOperation operation = new QueryCustomerInfoByOfferingOperation(request,
				"99999999", "856412cf8-8d95-4a92-a1b8-819693209845", "99999999");
		driver.executeDriver(operation);
	}

}
