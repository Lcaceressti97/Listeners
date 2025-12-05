package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import javax.xml.bind.JAXBException;

import org.junit.Assert;
import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubStatusRequest;

import hn.com.tigo.josm.cbs.driver.common.StatusOpType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeSubStatusMockTaskTest extends AbstractTest {

	public ChangeSubStatusMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/ChangeSubStatusMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testChangeSubStatus() throws JAXBException {
		try {
			TaskResponseType response = task
					.executeTask(super.getTaskRequestType(this.createRequestChangeSubStatusTask()));
			Assert.assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	private String createRequestChangeSubStatusTask() throws JAXBException {
		
		final SubAccessCode subAccesCode = new SubAccessCode();
		subAccesCode.setSubscriberKey(AdapterTest.subscriber);
		
		final ChangeSubStatusRequest request = new ChangeSubStatusRequest();
		request.setSubAccessCode(subAccesCode);
		request.setOpType(StatusOpType.CUSTOMERBYPASSREVOCATION.getValue());
		request.setNewStatus(AdapterTest.status);
		request.setOldStatus(AdapterTest.status);

		return super.marshall(request);
	}
	
}
