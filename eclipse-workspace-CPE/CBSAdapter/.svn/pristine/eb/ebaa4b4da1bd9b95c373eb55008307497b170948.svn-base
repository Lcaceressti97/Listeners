package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.assertNotNull;

import java.math.BigInteger;
import java.util.UUID;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.POfferingInst;
import com.huawei.bme.cbsinterface.bcservices.CreateGroupRequest;
import com.huawei.bme.cbsinterface.bcservices.CreateGroupRequest.Group;
import com.huawei.bme.cbsinterface.bcservices.CreateGroupRequest.RegisterCustomer;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class CreateCUGMockTaskTest extends AbstractTest {

	public CreateCUGMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/CreateGroupMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void test() throws AdapterException, JAXBException {
		final TaskResponseType response = task.executeTask(super.getTaskRequestType(this.generateJsonRequest()));
		assertNotNull(response);
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
	}

	private String generateJsonRequest() throws JAXBException {

		final RegisterCustomer registerCustomer = new RegisterCustomer();
		registerCustomer.setCustKey(AdapterTest.customerId);
		registerCustomer.setOpType("2");

		final Group group = new Group();
		group.setSubGroupKey(UUID.randomUUID().toString());

		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(BigInteger.valueOf(398532321));

		final POfferingInst pOfferingInst = new POfferingInst();
		pOfferingInst.setBundledFlag(AdapterTest.bundleFlag);
		pOfferingInst.setOfferingClass(AdapterTest.offeringClass);
		pOfferingInst.setStatus(AdapterTest.status);
		pOfferingInst.setOfferingKey(offeringKey);

		final CreateGroupRequest createGroupRequest = new CreateGroupRequest();
		createGroupRequest.setRegisterCustomer(registerCustomer);
		createGroupRequest.setGroup(group);
		createGroupRequest.setPrimaryOffering(pOfferingInst);

		return super.marshall(createGroupRequest);
	}
	
}
