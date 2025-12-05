package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.math.BigInteger;
import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.POfferingInst;
import com.huawei.bme.cbsinterface.bcservices.CreateGroupRequest;
import com.huawei.bme.cbsinterface.bcservices.CreateGroupRequest.Group;
import com.huawei.bme.cbsinterface.bcservices.CreateGroupRequest.RegisterCustomer;
import com.huawei.bme.cbsinterface.bcservices.CreateGroupRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.CreateGroupOperations;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class CreateGroupOperationsTest extends AbstractTest {

	private String custKey;

	public CreateGroupOperationsTest() throws AdapterException {
		super();
	}

	@Test
	public void test() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		this.custKey = DriverTest.customerId;
		final CreateGroupOperations operation = new CreateGroupOperations(this.generateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Test(expected = AdapterException.class)
	public void testFail() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		this.custKey = null;
		final CreateGroupOperations operation = new CreateGroupOperations(this.generateRequest());
		driver.executeDriver(operation);
	}

	private CreateGroupRequestMsg generateRequest() throws UnknownHostException, AdapterException {

		final RegisterCustomer registerCustomer = new RegisterCustomer();
		registerCustomer.setCustKey(this.custKey);
		registerCustomer.setOpType("2");

		final Group group = new Group();
		group.setSubGroupKey(DriverTest.subGroupKey);

		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(BigInteger.valueOf(398532321));

		final POfferingInst pOfferingInst = new POfferingInst();
		pOfferingInst.setBundledFlag(DriverTest.bundleFlag);
		pOfferingInst.setOfferingClass(DriverTest.offeringClass);
		pOfferingInst.setStatus(DriverTest.status);
		pOfferingInst.setOfferingKey(offeringKey);

		final CreateGroupRequest createGroupRequest = new CreateGroupRequest();
		createGroupRequest.setRegisterCustomer(registerCustomer);
		createGroupRequest.setGroup(group);
		createGroupRequest.setPrimaryOffering(pOfferingInst);

		final CreateGroupRequestMsg request = new CreateGroupRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setCreateGroupRequest(createGroupRequest);
		return request;
	}

}
