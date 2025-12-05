package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertTrue;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.arservices.QueryBalanceRequest;
import com.huawei.bme.cbsinterface.arservices.QueryBalanceRequest.QueryObj;
import com.huawei.bme.cbsinterface.arservices.QueryBalanceRequestMsg;
import com.huawei.cbs.ar.wsservice.arcommon.SubAccessCode;

import hn.com.tigo.josm.cbs.driver.common.BalanceType;
import hn.com.tigo.josm.cbs.driver.operations.QueryBalanceOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class QueryBalanceOperationTest extends AbstractTest {

	public QueryBalanceOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void executeSuccess() throws AdapterException, UnknownHostException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setSubscriberKey(DriverTest.subscriber);

		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);

		final QueryBalanceRequest value = new QueryBalanceRequest();
		value.setBalanceType(BalanceType.PREPAID_MAIN.getValue());
		value.setQueryObj(queryObj);

		final QueryBalanceRequestMsg request = new QueryBalanceRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setQueryBalanceRequest(value);

		final QueryBalanceOperation queryBalanceOperation = new QueryBalanceOperation(request);
		final TaskResponseType response = driver.executeDriver(queryBalanceOperation);
		assertTrue(response.getResponseCode() == 0);
	}

	@Test(expected = AdapterException.class)
	public void executeFailed() throws UnknownHostException, AdapterException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setSubscriberKey(null);

		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);

		final QueryBalanceRequest value = new QueryBalanceRequest();
		value.setBalanceType("C_INS_ACCOUNT_191");
		value.setQueryObj(queryObj);

		final QueryBalanceRequestMsg request = new QueryBalanceRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setQueryBalanceRequest(value);

		final QueryBalanceOperation queryBalanceOperation = new QueryBalanceOperation(request);
		driver.executeDriver(queryBalanceOperation);
	}

}
