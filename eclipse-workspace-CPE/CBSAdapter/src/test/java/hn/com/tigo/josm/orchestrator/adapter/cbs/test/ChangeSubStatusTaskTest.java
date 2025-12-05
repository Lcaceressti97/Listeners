package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import java.io.IOException;

import javax.xml.bind.JAXBException;

import org.junit.Assert;
import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubStatusRequest;

import hn.com.tigo.josm.cbs.driver.common.StatusOpType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeSubStatusTaskTest extends AbstractTest {

	public ChangeSubStatusTaskTest() throws Exception {
		super("java:global/CBSAdapter/ChangeSubStatusTask");
	}

	@Test
	public void testChangeSubStatus() throws JAXBException {
		try {
			TaskResponseType response = task
					.executeTask(super.getTaskRequestType(this.request(StatusOpType.CUSTOMERBYPASSREVOCATION.getValue())));
			Assert.assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	/**
	 * CO2CC-4
	 * Test add for issue when in field OptType, it's sent an invalid value.
	 * @throws IOException 
	 */
	@Test
	public void cc4() throws JAXBException, IOException {
		try {
			final String json = this.getJson("issues/CC-4");
			task.executeTask(super.getTaskRequestType(json));
		} catch (AdapterException e) {
			Assert.assertTrue(e.getMessage()
					.contains("Expected element 'OpType@http://www.huawei.com/bme/cbsinterface/bcservices'"));
		}
	}

	private String request(final String oprType) throws JAXBException {
		
		final SubAccessCode subAccesCode = new SubAccessCode();
		subAccesCode.setSubscriberKey(AdapterTest.subscriber);
		
		final ChangeSubStatusRequest request = new ChangeSubStatusRequest();
		request.setSubAccessCode(subAccesCode);
		request.setOpType(oprType);
		request.setNewStatus(AdapterTest.status);
		request.setOldStatus(AdapterTest.status);

		return super.marshall(request);
	}
	
}
