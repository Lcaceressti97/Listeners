package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.SubDeactivationRequest;

import hn.com.tigo.josm.cbs.driver.common.SubAccessCodeOpType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class SubDeactivationMockTaskTest extends AbstractTest {

	private String subscriber;

	private String opType;

	public SubDeactivationMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/SubDeactivationMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void test() throws AdapterException, JAXBException {

		this.subscriber = AdapterTest.subscriber;
		this.opType = SubAccessCodeOpType.PREDEACTIVATION.getValue();
		final TaskResponseType response = task.executeTask(super.getTaskRequestType(this.createRequest()));
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());

	}

	private String createRequest() throws JAXBException {
		final SubDeactivationRequest value = new SubDeactivationRequest();
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(this.subscriber);
		value.setSubAccessCode(subAccessCode);
		value.setOpType(this.opType);

		return super.marshall(subAccessCode);
	}
}
