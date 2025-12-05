package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import java.io.IOException;
import java.math.BigInteger;

import javax.xml.bind.JAXBException;

import org.junit.Assert;
import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.OfferingInst.OInstProperty;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.SubGroupAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeGroupOfferingRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeGroupOfferingRequest.AddOffering;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class ChangeGroupOfferingTaskTest extends AbstractTest {

	public ChangeGroupOfferingTaskTest() throws Exception {
		super("java:global/CBSAdapter/ChangeGroupOfferingTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testA() throws AdapterException, JAXBException {
		try {
			task.executeTask(getTaskRequestType());
		}catch (AdapterException e) {
			
		}
	}
	
	/**
	 * http://jirahn.tigo.com.hn/browse/CC-9
	 * Test add for issue when in field OptType, it's sent an invalid value.
	 * @throws IOException 
	 */
	@Test
	public void cc9() throws JAXBException, IOException {
		try {
			final String json = this.getJson("issues/CC-9");
			task.executeTask(super.getTaskRequestType(json));
		} catch (AdapterException e) {
			
		}
	}

	public TaskRequestType getTaskRequestType() throws JAXBException {
		final ParameterArray parameters = new ParameterArray();
		final ParameterType parameter = getParameterType(CbsAdapterConstants.JSON, this.generateRequest());
		parameters.getParameter().add(parameter);

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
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
		effectMode.setTime("20180503100000");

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
