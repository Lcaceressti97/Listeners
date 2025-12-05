package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bccommon.SubGroupAccessCode;
import com.huawei.bme.cbsinterface.bcservices.DelGroupMemberRequest;
import com.huawei.bme.cbsinterface.bcservices.DelGroupMemberRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.DelGroupMemberOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class DelGroupMemberOperationTest extends AbstractTest {

	public DelGroupMemberOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void test() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		final DelGroupMemberOperation operation = new DelGroupMemberOperation(this.generateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	private DelGroupMemberRequestMsg generateRequest() throws UnknownHostException, AdapterException {

		final SubGroupAccessCode subGroupAccessCode = new SubGroupAccessCode();
		subGroupAccessCode.setSubGroupKey(DriverTest.subGroupKey);

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(DriverTest.subscriber);

		final EffectMode effectMode = new EffectMode();
		effectMode.setMode(DriverTest.effectiveMode);

		final DelGroupMemberRequest delGroupMemberRequest = new DelGroupMemberRequest();
		delGroupMemberRequest.setSubGroupAccessCode(subGroupAccessCode);
		delGroupMemberRequest.setGroupMember(subAccessCode);
		delGroupMemberRequest.setEffectiveTime(effectMode);

		final DelGroupMemberRequestMsg request = new DelGroupMemberRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setDelGroupMemberRequest(delGroupMemberRequest);
		return request;
	}

}
