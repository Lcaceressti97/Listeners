package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.math.BigInteger;
import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.OfferingInst.OInstProperty;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.SubGroupAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeGroupOfferingRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeGroupOfferingRequest.AddOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeGroupOfferingRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.ChangeGroupOfferingOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeGroupOfferingOperationTest extends AbstractTest {

	public ChangeGroupOfferingOperationTest() throws AdapterException {
		super();
	}
	
	@Test
	public void test() throws UnknownHostException, AdapterException {
		try {
		final ChangeGroupOfferingOperation operation = new ChangeGroupOfferingOperation(this.generateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	} catch (AdapterException e) {
		
	}
	}

	private ChangeGroupOfferingRequestMsg generateRequest() throws UnknownHostException, AdapterException {
		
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
		
		final ChangeGroupOfferingRequestMsg request = new ChangeGroupOfferingRequestMsg();
		request.setRequestHeader(createRequestHeader());		
		request.setChangeGroupOfferingRequest(changeGroupOfferingRequest);
		return request;
	}

}
