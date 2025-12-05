package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;
import java.util.UUID;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import com.huawei.bme.cbsinterface.bccommon.ActiveMode;
import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.OfferingExpireMode;
import com.huawei.bme.cbsinterface.bccommon.OfferingInst.OInstProperty;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequest.SupplementaryOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequest.SupplementaryOffering.AddOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequest.SupplementaryOffering.DelOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequest.SupplementaryOffering.ModifyOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.ChangeSubOfferingOperation;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ChangeSubOfferingOperationTest extends AbstractTest {

	private static final String transactionId = UUID.randomUUID().toString();

	private String subscriber;

	public ChangeSubOfferingOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void testAdd() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		this.subscriber = DriverTest.subscriber;
		final ChangeSubOfferingOperation operation = new ChangeSubOfferingOperation(this.generateAddRequest());
		operation.setTaskType(this.geTaskRequestType());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);

	}

	@Test(expected = AdapterException.class)
	public void testBModify() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		this.subscriber = DriverTest.subscriber;
		final ChangeSubOfferingOperation operation = new ChangeSubOfferingOperation(this.generateModifyRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);

	}

	@Test(expected = AdapterException.class)
	public void testDelete() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		this.subscriber = DriverTest.subscriber;
		final ChangeSubOfferingOperation operation = new ChangeSubOfferingOperation(this.deleteRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Test
	public void testGFinalAdd() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		this.subscriber = DriverTest.subscriber;
		final ChangeSubOfferingOperation operation = new ChangeSubOfferingOperation(this.generateAddRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Test(expected = AdapterException.class)
	public void tesFail() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		this.subscriber = null;
		final ChangeSubOfferingOperation operation = new ChangeSubOfferingOperation(this.generateAddRequest());
		driver.executeDriver(operation);
	}

	private ChangeSubOfferingRequestMsg generateAddRequest() throws UnknownHostException, AdapterException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(this.subscriber);

		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(DriverTest.suplementaryOfferingId);
		offeringKey.setPurchaseSeq(DriverTest.offeringPurchase);

		final EffectMode effectMode = new EffectMode();
		effectMode.setMode(DriverTest.effectiveMode);
		effectMode.setTime(DriverTest.effectiveTime);

		final ActiveMode activeMode = new ActiveMode();
		activeMode.setMode(DriverTest.activationMode);

		final OInstProperty oInstProperty = new OInstProperty();
		oInstProperty.setPropCode(DriverTest.propCode);
		oInstProperty.setPropType(DriverTest.propType);
		oInstProperty.setValue(DriverTest.propValue);

		final AddOffering addOffering = new AddOffering();
		addOffering.setOfferingKey(offeringKey);
		addOffering.setBundledFlag(DriverTest.bundleFlag);
		addOffering.setOfferingClass(DriverTest.offeringClass);
		addOffering.setStatus(DriverTest.offeringInstanceStatus);
		addOffering.setExpirationTime(DriverTest.expirationTime);
		addOffering.setEffectiveTime(effectMode);
		addOffering.setActivationTime(activeMode);
		addOffering.getOInstProperty().add(oInstProperty);

		final SupplementaryOffering supplementaryOffering = new SupplementaryOffering();
		supplementaryOffering.getAddOffering().add(addOffering);

		final ChangeSubOfferingRequest changeSubOfferingRequest = new ChangeSubOfferingRequest();
		changeSubOfferingRequest.setSubAccessCode(subAccessCode);
		changeSubOfferingRequest.setSupplementaryOffering(supplementaryOffering);

		final ChangeSubOfferingRequestMsg request = new ChangeSubOfferingRequestMsg();
		request.setChangeSubOfferingRequest(changeSubOfferingRequest);
		request.setRequestHeader(createRequestHeader());

		return request;
	}

	private ChangeSubOfferingRequestMsg generateModifyRequest() throws UnknownHostException, AdapterException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(this.subscriber);

		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(DriverTest.suplementaryOfferingId);
		offeringKey.setPurchaseSeq(DriverTest.offeringPurchase);

		final OfferingExpireMode offeringExpireMode = new OfferingExpireMode();
		offeringExpireMode.setMode(DriverTest.offeringExpireMode);

		final ModifyOffering modifyOffering = new ModifyOffering();
		modifyOffering.setOfferingKey(offeringKey);
		modifyOffering.setNewExpirationTime(offeringExpireMode);

		final SupplementaryOffering supplementaryOffering = new SupplementaryOffering();
		supplementaryOffering.getModifyOffering().add(modifyOffering);

		final ChangeSubOfferingRequest changeSubOfferingRequest = new ChangeSubOfferingRequest();
		changeSubOfferingRequest.setSubAccessCode(subAccessCode);
		changeSubOfferingRequest.setSupplementaryOffering(supplementaryOffering);

		final ChangeSubOfferingRequestMsg request = new ChangeSubOfferingRequestMsg();
		request.setChangeSubOfferingRequest(changeSubOfferingRequest);
		request.setRequestHeader(createRequestHeader());

		return request;
	}

	private ChangeSubOfferingRequestMsg deleteRequest() throws UnknownHostException, AdapterException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(this.subscriber);

		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(DriverTest.suplementaryOfferingId);
		offeringKey.setPurchaseSeq(DriverTest.offeringPurchase);

		final DelOffering delOffering = new DelOffering();
		delOffering.setOfferingKey(offeringKey);

		final SupplementaryOffering supplementaryOffering = new SupplementaryOffering();
		supplementaryOffering.getDelOffering().add(delOffering);

		final ChangeSubOfferingRequest changeSubOfferingRequest = new ChangeSubOfferingRequest();
		changeSubOfferingRequest.setSubAccessCode(subAccessCode);
		changeSubOfferingRequest.setSupplementaryOffering(supplementaryOffering);

		final ChangeSubOfferingRequestMsg request = new ChangeSubOfferingRequestMsg();
		request.setChangeSubOfferingRequest(changeSubOfferingRequest);
		request.setRequestHeader(createRequestHeader());

		return request;
	}

	public TaskRequestType geTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		ParameterType parameter = getParameterType("SUBPRIMARY_IDENTITY", DriverTest.subscriber);
		parameters.getParameter().add(parameter);

		parameter = getParameterType("OFFERING_ID", String.valueOf(DriverTest.suplementaryOfferingId));
		parameters.getParameter().add(parameter);

		parameter = getParameterType("PURCHASE_SEQ", DriverTest.offeringPurchase);
		parameters.getParameter().add(parameter);

		parameter = getParameterType("STATUS", DriverTest.offeringInstanceStatus);
		parameters.getParameter().add(parameter);

		parameter = getParameterType("EFFECTIVE_MODE", DriverTest.effectiveMode);
		parameters.getParameter().add(parameter);

		parameter = getParameterType("EFFECTIVE_TIME", DriverTest.effectiveTime);
		parameters.getParameter().add(parameter);

		parameter = getParameterType("EXPIRE_TIME", DriverTest.expirationTime);
		parameters.getParameter().add(parameter);

		parameter = getParameterType("ACTIVATION_MODE", DriverTest.activationMode);
		parameters.getParameter().add(parameter);

		parameter = getParameterType("BUNDLE_FLAG", DriverTest.bundleFlag);
		parameters.getParameter().add(parameter);

		parameter = getParameterType("OFFERING_CLASS", DriverTest.offeringClass);
		parameters.getParameter().add(parameter);

		parameters.getParameter().add(getParameterType("OIP#C_REMARKS", DriverTest.propCode));
		parameters.getParameter().add(getParameterType("OIP#C_REMARKS#PropType", DriverTest.propType));
		parameters.getParameter().add(getParameterType("OIP#C_REMARKS#Value", DriverTest.propValue));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
	}

}
