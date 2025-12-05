package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import javax.xml.bind.JAXBException;

import org.junit.Assert;
import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.SimpleProperty;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bccommon.SubBasicInfo;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubInfoRequest;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeSubInfoMockTaskTest extends AbstractTest {

	public ChangeSubInfoMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/ChangeSubInfoMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testChangeSubStatus() throws JAXBException {
		try {
			final TaskResponseType response = task.executeTask(super.getTaskRequestType(this.generateRequest()));
			Assert.assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			LOGGER.error(e.getMessage());
		}
	}

	protected String generateRequest() throws JAXBException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(AdapterTest.subscriber);

		final SimpleProperty simpleProperty = new SimpleProperty();
		simpleProperty.setCode("C_SUBSCRIBER_INFO_1");
		simpleProperty.setValue("SAB");

		final SubBasicInfo subBasicInfo = new SubBasicInfo();
		subBasicInfo.getSubProperty().add(simpleProperty);

		final ChangeSubInfoRequest changeSubInfoRequest = new ChangeSubInfoRequest();
		changeSubInfoRequest.setSubAccessCode(subAccessCode);
		changeSubInfoRequest.setSubBasicInfo(subBasicInfo);

		return super.marshall(changeSubInfoRequest);
	}
	
}
