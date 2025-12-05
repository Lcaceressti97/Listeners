package hn.com.tigo.josm.cbs.test;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.QueryOfferingRentCycleRequest;
import com.huawei.bme.cbsinterface.bcservices.QueryOfferingRentCycleRequest.OfferingInst;
import com.huawei.bme.cbsinterface.bcservices.QueryOfferingRentCycleRequest.OfferingInst.OfferingOwner;
import com.huawei.bme.cbsinterface.bcservices.QueryOfferingRentCycleRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.QueryOfferingOperation;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class QueryOfferingOperationTest extends AbstractTest {

	private String subscriber;

	public QueryOfferingOperationTest() throws AdapterException {
		super();
	}

	@Test(expected = AdapterException.class)
	public void test() throws UnknownHostException, AdapterException {
		this.subscriber = DriverTest.subscriber;
		final QueryOfferingOperation operation = new QueryOfferingOperation(this.generateRequest());
		driver.executeDriver(operation);
	}

	@Test(expected = AdapterException.class)
	public void testFail() throws UnknownHostException, AdapterException {
		this.subscriber = null;
		final QueryOfferingOperation operation = new QueryOfferingOperation(this.generateRequest());
		driver.executeDriver(operation);
	}

	private QueryOfferingRentCycleRequestMsg generateRequest() throws UnknownHostException, AdapterException {

		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(DriverTest.suplementaryOfferingId);
		offeringKey.setPurchaseSeq(DriverTest.offeringPurchase);

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(this.subscriber);

		final OfferingOwner offeringOwner = new OfferingOwner();
		offeringOwner.setSubAccessCode(subAccessCode);

		final OfferingInst offeringInst = new OfferingInst();
		offeringInst.setOfferingKey(offeringKey);
		offeringInst.setOfferingOwner(offeringOwner);

		final QueryOfferingRentCycleRequest queryOfferingRentCycleRequest = new QueryOfferingRentCycleRequest();
		queryOfferingRentCycleRequest.getOfferingInst().add(offeringInst);

		final QueryOfferingRentCycleRequestMsg request = new QueryOfferingRentCycleRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setQueryOfferingRentCycleRequest(queryOfferingRentCycleRequest);
		return request;
	}

}
