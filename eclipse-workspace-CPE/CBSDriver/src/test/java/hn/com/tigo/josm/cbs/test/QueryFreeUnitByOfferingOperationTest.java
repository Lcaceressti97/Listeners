package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Ignore;
import org.junit.Test;

import com.huawei.bme.cbsinterface.bbcommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequest;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequest.QueryObj;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.QueryFreeUnitByOfferingOperation;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.exceptions.AdapterException;

@Ignore
public class QueryFreeUnitByOfferingOperationTest extends AbstractTest {

	public QueryFreeUnitByOfferingOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void executeSuccess() throws UnknownHostException, AdapterException {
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

			final QueryFreeUnitByOfferingOperation operation = new QueryFreeUnitByOfferingOperation(request,
					String.valueOf(DriverTest.suplementaryOfferingId), DriverTest.offeringPurchase);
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

		final QueryFreeUnitByOfferingOperation operation = new QueryFreeUnitByOfferingOperation(request, "968045098",
				"977641619");
		driver.executeDriver(operation);
	}

}
