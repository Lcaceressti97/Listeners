package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import java.math.BigInteger;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.OfferingInst.OInstProperty;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.SubGroupAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeGroupOfferingRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeGroupOfferingRequest.AddOffering;

import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeGroupOfferingMockTaskTest extends AbstractTest {

	public ChangeGroupOfferingMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/ChangeGroupOfferingMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testA() throws JAXBException {
		try {
			task.executeTask(super.getTaskRequestType(this.generateRequest()));
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	private String generateRequest() throws JAXBException {

		final SubGroupAccessCode subGroupAccessCode = new SubGroupAccessCode();
		subGroupAccessCode.setSubGroupKey("18041616:03:3697799973_AS400_TEST");

		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(BigInteger.valueOf(1581419243));

		final OInstProperty oInstProperty = new OInstProperty();
		oInstProperty.setPropCode("C_CALLED_GROUP_KEY");
		oInstProperty.setPropType("1");
		oInstProperty.setValue("18041616:03:3697799973_AS400_TEST");

		final EffectMode effectMode = new EffectMode();
		effectMode.setMode("S");
		effectMode.setTime("20170403100000");

		final AddOffering addOffering = new AddOffering();
		addOffering.setOfferingKey(offeringKey);
		addOffering.getOInstProperty().add(oInstProperty);
		addOffering.setEffectiveTime(effectMode);
		addOffering.setExpirationTime("20230513000000");

		final ChangeGroupOfferingRequest changeGroupOfferingRequest = new ChangeGroupOfferingRequest();
		changeGroupOfferingRequest.setSubGroupAccessCode(subGroupAccessCode);
		changeGroupOfferingRequest.getAddOffering().add(addOffering);

		return super.marshall(changeGroupOfferingRequest);
	}
	
}
