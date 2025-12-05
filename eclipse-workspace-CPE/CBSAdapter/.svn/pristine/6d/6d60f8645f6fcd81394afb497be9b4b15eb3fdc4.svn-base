package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import org.junit.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bccommon.SubGroupAccessCode;
import com.huawei.bme.cbsinterface.bcservices.AddGroupMemberRequest;
import com.huawei.bme.cbsinterface.bcservices.AddGroupMemberRequest.GroupMember;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class AddGroupMemberMockTaskTest extends AbstractTest {

	public AddGroupMemberMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/AddGroupMemberMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void test() throws AdapterException, JsonProcessingException {

		final TaskResponseType response = task.executeTask(this.generateRequest());
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());

	}

	private TaskRequestType generateRequest() throws JsonProcessingException {
		final TaskRequestType taskType = new TaskRequestType();
		taskType.setTransactionId(transactionId);

		final ParameterArray parameterArray = new ParameterArray();
		final ParameterType parameterType = getParameterType(CbsAdapterConstants.JSON, this.getJson());
		parameterArray.getParameter().add(parameterType);

		taskType.setParameters(parameterArray);

		return taskType;
	}

	private String getJson() throws JsonProcessingException {
		final SubGroupAccessCode subGroupAccessCode = new SubGroupAccessCode();
		subGroupAccessCode.setSubGroupKey(AdapterTest.subGroupKey);

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(AdapterTest.subscriber);

		final GroupMember groupMember = new GroupMember();
		groupMember.setSubAccessCode(subAccessCode);

		final EffectMode effectMode = new EffectMode();
		effectMode.setMode(AdapterTest.effectiveMode);

		final AddGroupMemberRequest addGroupMemberRequest = new AddGroupMemberRequest();
		addGroupMemberRequest.setSubGroupAccessCode(subGroupAccessCode);
		addGroupMemberRequest.setGroupMember(groupMember);
		addGroupMemberRequest.setEffectiveTime(effectMode);

		final String json = objectFactoryCache.getObjectMapper().writeValueAsString(addGroupMemberRequest);
		return json;
	}
}
