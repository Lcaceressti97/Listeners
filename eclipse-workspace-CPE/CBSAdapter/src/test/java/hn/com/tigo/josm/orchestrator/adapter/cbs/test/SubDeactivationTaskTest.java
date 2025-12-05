package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.SubDeactivationRequest;

import hn.com.tigo.josm.cbs.driver.common.SubAccessCodeOpType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class SubDeactivationTaskTest extends AbstractTest {

	private String opType;

	public SubDeactivationTaskTest() throws Exception {
		super("java:global/CBSAdapter/SubDeactivationTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void test() throws AdapterException, JAXBException {

		this.opType = SubAccessCodeOpType.PREDEACTIVATION.getValue();
		final TaskResponseType response = task.executeTask(super.getTaskRequestType(this.createRequest()));
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
	}

	private String createRequest() throws JAXBException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(AdapterTest.subscriber);

		final SubDeactivationRequest subDecativationRequest = new SubDeactivationRequest();
		subDecativationRequest.setSubAccessCode(subAccessCode);
		subDecativationRequest.setOpType(this.opType);

		return super.marshall(subDecativationRequest);
	}

}
