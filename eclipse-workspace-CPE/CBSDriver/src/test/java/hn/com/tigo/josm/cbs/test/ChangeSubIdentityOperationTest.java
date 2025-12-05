package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubIdentityRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubIdentityRequest.AddSubIdentity;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubIdentityRequest.DelSubIdentity;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubIdentityRequest.ModifySubIdentity;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubIdentityRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.ChangeSubIdentityOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ChangeSubIdentityOperationTest extends AbstractTest {
	
	public final String subIdentity = DriverTest.subscriber + "_MSISDN";
	public final String subIdentity2 = DriverTest.subscriber + "2_MSISDN";

	private String subscriber;

	public ChangeSubIdentityOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void testAdd() throws UnknownHostException, AdapterException {
		this.subscriber = DriverTest.subscriber;
		final ChangeSubIdentityOperation operation = new ChangeSubIdentityOperation(this.generateAddRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Test(expected = AdapterException.class)
	public void testAddFail() throws UnknownHostException, AdapterException {
		this.subscriber = null;
		final ChangeSubIdentityOperation operation = new ChangeSubIdentityOperation(this.generateAddRequest());
		driver.executeDriver(operation);
	}

	@Test
	public void testBModify() throws UnknownHostException, AdapterException {
		this.subscriber = DriverTest.subscriber;
		final ChangeSubIdentityOperation operation = new ChangeSubIdentityOperation(this.generateModifyRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Test
	public void testDelete() throws UnknownHostException, AdapterException {
		this.subscriber = DriverTest.subscriber;
		final ChangeSubIdentityOperation operation = new ChangeSubIdentityOperation(this.generateDeleteRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Test(expected = AdapterException.class)
	public void testDeleteFail() throws UnknownHostException, AdapterException {
		this.subscriber = "";
		final ChangeSubIdentityOperation operation = new ChangeSubIdentityOperation(this.generateDeleteRequest());
		driver.executeDriver(operation);
	}

	private ChangeSubIdentityRequestMsg generateModifyRequest() throws UnknownHostException, AdapterException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(this.subscriber);

		final ModifySubIdentity modifySubIdentity = new ModifySubIdentity();
		modifySubIdentity.setNewSubIdentity(subIdentity2);
		modifySubIdentity.setOldSubIdentity(subIdentity);
		modifySubIdentity.setOldSubIdentityType(DriverTest.subIdentityType);

		final ChangeSubIdentityRequest changeSubIdentityRequest = new ChangeSubIdentityRequest();
		changeSubIdentityRequest.setSubAccessCode(subAccessCode);
		changeSubIdentityRequest.getModifySubIdentity().add(modifySubIdentity);

		final ChangeSubIdentityRequestMsg request = new ChangeSubIdentityRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setChangeSubIdentityRequest(changeSubIdentityRequest);

		return request;
	}

	private ChangeSubIdentityRequestMsg generateAddRequest() throws UnknownHostException, AdapterException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(this.subscriber);

		final ChangeSubIdentityRequest changeSubIdentityRequest = new ChangeSubIdentityRequest();
		changeSubIdentityRequest.setSubAccessCode(subAccessCode);

		final AddSubIdentity addSubIdentity = new AddSubIdentity();
		addSubIdentity.setSubIdentity(subIdentity);
		addSubIdentity.setSubIdentityType(DriverTest.subIdentityType);
		changeSubIdentityRequest.getAddSubIdentity().add(addSubIdentity);

		final ChangeSubIdentityRequestMsg request = new ChangeSubIdentityRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setChangeSubIdentityRequest(changeSubIdentityRequest);

		return request;
	}

	private ChangeSubIdentityRequestMsg generateDeleteRequest() throws UnknownHostException, AdapterException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(this.subscriber);

		final ChangeSubIdentityRequest changeSubIdentityRequest = new ChangeSubIdentityRequest();
		changeSubIdentityRequest.setSubAccessCode(subAccessCode);

		final DelSubIdentity delSubIdentity = new DelSubIdentity();
		delSubIdentity.setSubIdentity(subIdentity2);
		delSubIdentity.setSubIdentityType(DriverTest.subIdentityType);
		changeSubIdentityRequest.getDelSubIdentity().add(delSubIdentity);

		final ChangeSubIdentityRequestMsg request = new ChangeSubIdentityRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setChangeSubIdentityRequest(changeSubIdentityRequest);

		return request;
	}

}
