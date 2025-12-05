package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import java.math.BigInteger;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.SubGroupAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequest.OfferingInst;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequest.OfferingInst.OfferingInstProperty;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequest.OfferingInst.OfferingOwner;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequest.OfferingInst.OfferingInstProperty.DelProperty;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class DelChangeOfferingPropertyByGroupMockTaskTest extends AbstractTest {

	public DelChangeOfferingPropertyByGroupMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/DelChangeOfferingProperMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test(expected = AdapterException.class)
	public void test() throws AdapterException, JAXBException {
		final TaskResponseType response = task.executeTask(this.generateRequest());
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
	}

	private TaskRequestType generateRequest() throws JAXBException {
		final ParameterArray parameterArray = new ParameterArray();
		final ParameterType parameterType = getParameterType(CbsAdapterConstants.JSON, this.generateJsonRequest());
		parameterArray.getParameter().add(parameterType);

		final TaskRequestType taskType = new TaskRequestType();
		taskType.setTransactionId(transactionId);
		taskType.setParameters(parameterArray);

		return taskType;
	}

	private String generateJsonRequest() throws JAXBException {

		final SubGroupAccessCode subGroupAccessCode = new SubGroupAccessCode();
		subGroupAccessCode.setSubGroupKey("18041616:03:3697799973_AS400_TEST");

		final OfferingOwner offeringOwner = new OfferingOwner();
		offeringOwner.setSubGroupAccessCode(subGroupAccessCode);

		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(BigInteger.valueOf(1581419243));
		offeringKey.setPurchaseSeq("977643907");

		final EffectMode effectMode = new EffectMode();
		effectMode.setMode("S");
		effectMode.setTime("20180503100000");

		final DelProperty delProperty = new DelProperty();
		delProperty.setPropCode("C_CALLED_GROUP_KEY");
		delProperty.setPropType("1");
		delProperty.setValue("18041616:03:3697799973_AS400_TEST");
		delProperty.setExpirationTime(effectMode);

		final OfferingInstProperty offeringInstProperty = new OfferingInstProperty();
		offeringInstProperty.getDelProperty().add(delProperty);

		final OfferingInst offeringInst = new OfferingInst();
		offeringInst.setOfferingOwner(offeringOwner);
		offeringInst.setOfferingKey(offeringKey);
		offeringInst.setOfferingInstProperty(offeringInstProperty);

		final ChangeOfferingPropertyRequest request = new ChangeOfferingPropertyRequest();
		request.getOfferingInst().add(offeringInst);

		return super.marshall(request);
	}

}