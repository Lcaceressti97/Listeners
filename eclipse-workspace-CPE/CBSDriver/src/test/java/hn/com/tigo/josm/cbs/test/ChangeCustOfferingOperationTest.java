package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.math.BigInteger;
import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.CustAccessCode;
import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.OfferingInst.OInstProperty;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bcservices.ChangeCustOfferingRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeCustOfferingRequest.AddOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeCustOfferingRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.ChangeCustOfferingOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeCustOfferingOperationTest extends AbstractTest {

	public ChangeCustOfferingOperationTest() throws AdapterException {
		super();
	}
	
	@Test
	public void test() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		final ChangeCustOfferingRequestMsg request = new ChangeCustOfferingRequestMsg();
		request.setRequestHeader(createRequestHeader());		
		request.setChangeCustOfferingRequest(this.generateRequest());

		final ChangeCustOfferingOperation operation = new ChangeCustOfferingOperation(request);

		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);

	}
	
	private ChangeCustOfferingRequest generateRequest() {
		
		final CustAccessCode custAccessCode = new CustAccessCode();
		custAccessCode.setCustomerKey(DriverTest.customerId);
		
		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(BigInteger.valueOf(186943881));
		
		final EffectMode effectMode = new EffectMode();
		effectMode.setMode("S");
		effectMode.setTime(DriverTest.effectiveTime);
		
		final OInstProperty oInstProperty = new OInstProperty();
		oInstProperty.setPropCode(DriverTest.propCode);
		oInstProperty.setPropType(DriverTest.propType);
		oInstProperty.setValue(DriverTest.propValue);
		
		final AddOffering addOffering = new AddOffering();
		addOffering.setOfferingClass(DriverTest.offeringClass);
		addOffering.setStatus(DriverTest.offeringInstanceStatus);
		addOffering.setExpirationTime(DriverTest.expireTime);		
		addOffering.setOfferingKey(offeringKey);		
		addOffering.setEffectiveTime(effectMode);		
		addOffering.getOInstProperty().add(oInstProperty);
		
		final ChangeCustOfferingRequest request = new ChangeCustOfferingRequest();		
		request.setCustAccessCode(custAccessCode);		
		request.getAddOffering().add(addOffering);
		return request;
	}

}
