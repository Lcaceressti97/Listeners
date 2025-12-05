package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.assertNotNull;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bccommon.SubGroupAccessCode;
import com.huawei.bme.cbsinterface.bcservices.DelGroupMemberRequest;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class DelGroupMemberTaskTest extends AbstractTest {

	public DelGroupMemberTaskTest() throws Exception {
		super("java:global/CBSAdapter/DelGroupMemberTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test(expected = AdapterException.class)
	public void test() throws AdapterException, JAXBException {
		final TaskResponseType response = task.executeTask(super.getTaskRequestType(this.getJson()));
		assertNotNull(response);
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
	}

	private String getJson() throws JAXBException {
		final SubGroupAccessCode subGroupAccessCode = new SubGroupAccessCode();
		subGroupAccessCode.setSubGroupKey(AdapterTest.subGroupKey);

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(AdapterTest.subscriber);

		final EffectMode effectMode = new EffectMode();
		effectMode.setMode(AdapterTest.effectiveMode);

		final DelGroupMemberRequest delGroupMemberRequest = new DelGroupMemberRequest();
		delGroupMemberRequest.setSubGroupAccessCode(subGroupAccessCode);
		delGroupMemberRequest.setGroupMember(subAccessCode);
		delGroupMemberRequest.setEffectiveTime(effectMode);

		return super.marshall(delGroupMemberRequest);
	}
}
