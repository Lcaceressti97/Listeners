package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import java.math.BigInteger;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.CustAccessCode;
import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.OfferingInst.OInstProperty;
import com.huawei.bme.cbsinterface.bcservices.ChangeCustOfferingRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeCustOfferingRequest.AddOffering;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class ChangeCustOfferingMockTaskTest extends AbstractTest  {

	public ChangeCustOfferingMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/ChangeCustOfferingMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	
	@Test
	public void testA() throws AdapterException, JAXBException {
		task.executeTask(getTaskRequestType());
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

		final CustAccessCode custAccessCode = new CustAccessCode();
		custAccessCode.setCustomerKey(AdapterTest.customerId);
		
		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(BigInteger.valueOf(186943881));
		
		final EffectMode effectMode = new EffectMode();
		effectMode.setMode("S");
		effectMode.setTime(AdapterTest.effectiveTime);
		
		final OInstProperty oInstProperty = new OInstProperty();
		oInstProperty.setPropCode(AdapterTest.propCode);
		oInstProperty.setPropType(AdapterTest.propType);
		oInstProperty.setValue(AdapterTest.propValue);
		
		final AddOffering addOffering = new AddOffering();
		addOffering.setOfferingClass(AdapterTest.offeringClass);
		addOffering.setStatus(AdapterTest.offeringInstanceStatus);
		addOffering.setExpirationTime(AdapterTest.expireTime);		
		addOffering.setOfferingKey(offeringKey);		
		addOffering.setEffectiveTime(effectMode);		
		addOffering.getOInstProperty().add(oInstProperty);
		
		final ChangeCustOfferingRequest request = new ChangeCustOfferingRequest();		
		request.setCustAccessCode(custAccessCode);		
		request.getAddOffering().add(addOffering);

		return super.marshall(request);
	}
}
