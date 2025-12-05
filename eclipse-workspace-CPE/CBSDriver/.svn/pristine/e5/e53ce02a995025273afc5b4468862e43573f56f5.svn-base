package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bccommon.SubGroupAccessCode;
import com.huawei.bme.cbsinterface.bcservices.AddGroupMemberRequest;
import com.huawei.bme.cbsinterface.bcservices.AddGroupMemberRequest.GroupMember;
import com.huawei.bme.cbsinterface.bcservices.AddGroupMemberRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.AddGroupMemberOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class AddGroupMemberOperationTest extends AbstractTest {

	public AddGroupMemberOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void test() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		final AddGroupMemberOperation operation = new AddGroupMemberOperation(this.generateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	private AddGroupMemberRequestMsg generateRequest() throws UnknownHostException, AdapterException {

		final SubGroupAccessCode subGroupAccessCode = new SubGroupAccessCode();
		subGroupAccessCode.setSubGroupKey(DriverTest.subGroupKey);

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(DriverTest.subscriber);

		final GroupMember groupMember = new GroupMember();
		groupMember.setSubAccessCode(subAccessCode);
		
		final EffectMode effectMode = new EffectMode();
		effectMode.setMode(DriverTest.effectiveMode);

		final AddGroupMemberRequest addGroupMemberRequest = new AddGroupMemberRequest();
		addGroupMemberRequest.setSubGroupAccessCode(subGroupAccessCode);
		addGroupMemberRequest.setGroupMember(groupMember);		
		addGroupMemberRequest.setEffectiveTime(effectMode);

		final AddGroupMemberRequestMsg request = new AddGroupMemberRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setAddGroupMemberRequest(addGroupMemberRequest);
		return request;
	}

}
