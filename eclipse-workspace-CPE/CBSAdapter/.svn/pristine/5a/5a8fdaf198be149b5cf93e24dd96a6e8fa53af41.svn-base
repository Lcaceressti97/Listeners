package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.io.IOException;
import java.math.BigInteger;

import javax.xml.bind.JAXBException;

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

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ChangeSubOfferingTaskTest extends AbstractTest {

	public ChangeSubOfferingTaskTest() throws Exception {
		super("java:global/CBSAdapter/ChangeSubOfferingTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	//@Test
	public void testAdd() throws AdapterException, JAXBException {
		final TaskResponseType response = task.executeTask(super.getTaskRequestType(this.getAddJson()));
		assertNotNull(response);
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
	}

	//@Test
	public void testBModify() throws AdapterException, JAXBException {
		final TaskResponseType response = task.executeTask(super.getTaskRequestType(this.getModifyJson()));
		assertNotNull(response);
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
	}

	//@Test
	public void testDelete() throws AdapterException, JAXBException {
		final TaskResponseType response = task.executeTask(super.getTaskRequestType(this.getDeleteJson()));
		assertNotNull(response);
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
	}
	
	/**
	 * http://jirahn.tigo.com.hn/browse/CC-6?filter=-2
	 * @throws IOException 
	 */
	//@Test
	public void cc6() throws IOException {
		try {
			final String json = super.getJson("issues/CC-6");
			task.executeTask(super.getTaskRequestType(json));
		} catch (AdapterException e) {
			assertEquals("118030282", e.getPlatformError());
		}
	}
	
	/**
	 * http://jirahn.tigo.com.hn/browse/CC-5
	 * @throws IOException 
	 */
	@Test
	public void cc5() throws IOException {
		try {
			final String json = super.getJson("issues/CC-5");
			task.executeTask(super.getTaskRequestType(json));
		} catch (AdapterException e) {
			
		}
	}

	private String getAddJson() throws JAXBException {
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(AdapterTest.subscriber);

		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(BigInteger.valueOf(Integer.parseInt(AdapterTest.suplementaryOfferingId)));
		offeringKey.setPurchaseSeq(AdapterTest.offeringPurchase);

		final EffectMode effectMode = new EffectMode();
		effectMode.setMode(AdapterTest.effectiveMode);
		effectMode.setTime(AdapterTest.effectiveTime);

		final ActiveMode activeMode = new ActiveMode();
		activeMode.setMode(AdapterTest.activationMode);

		final OInstProperty oInstProperty = new OInstProperty();
		oInstProperty.setPropCode(AdapterTest.propCode);
		oInstProperty.setPropType(AdapterTest.propType);
		oInstProperty.setValue(AdapterTest.propValue);

		final AddOffering addOffering = new AddOffering();
		addOffering.setOfferingKey(offeringKey);
		addOffering.setBundledFlag(AdapterTest.bundleFlag);
		addOffering.setOfferingClass(AdapterTest.offeringClass);
		addOffering.setStatus(AdapterTest.offeringInstanceStatus);
		addOffering.setExpirationTime(AdapterTest.expirationTime);
		addOffering.setEffectiveTime(effectMode);
		addOffering.setActivationTime(activeMode);
		addOffering.getOInstProperty().add(oInstProperty);

		final SupplementaryOffering supplementaryOffering = new SupplementaryOffering();
		supplementaryOffering.getAddOffering().add(addOffering);

		final ChangeSubOfferingRequest changeSubOfferingRequest = new ChangeSubOfferingRequest();
		changeSubOfferingRequest.setSubAccessCode(subAccessCode);
		changeSubOfferingRequest.setSupplementaryOffering(supplementaryOffering);

		return super.marshall(changeSubOfferingRequest);
	}

	private String getModifyJson() throws JAXBException {
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(AdapterTest.subscriber);

		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(BigInteger.valueOf(Integer.parseInt(AdapterTest.suplementaryOfferingId)));
		offeringKey.setPurchaseSeq(AdapterTest.offeringPurchase);

		final OfferingExpireMode offeringExpireMode = new OfferingExpireMode();
		offeringExpireMode.setMode(AdapterTest.offeringExpireMode);

		final ModifyOffering modifyOffering = new ModifyOffering();
		modifyOffering.setOfferingKey(offeringKey);
		modifyOffering.setNewExpirationTime(offeringExpireMode);

		final SupplementaryOffering supplementaryOffering = new SupplementaryOffering();
		supplementaryOffering.getModifyOffering().add(modifyOffering);

		final ChangeSubOfferingRequest changeSubOfferingRequest = new ChangeSubOfferingRequest();
		changeSubOfferingRequest.setSubAccessCode(subAccessCode);
		changeSubOfferingRequest.setSupplementaryOffering(supplementaryOffering);

		return super.marshall(changeSubOfferingRequest);
	}

	private String getDeleteJson() throws JAXBException {
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(AdapterTest.subscriber);

		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(BigInteger.valueOf(Integer.parseInt(AdapterTest.suplementaryOfferingId)));
		offeringKey.setPurchaseSeq(AdapterTest.offeringPurchase);

		final DelOffering delOffering = new DelOffering();
		delOffering.setOfferingKey(offeringKey);

		final SupplementaryOffering supplementaryOffering = new SupplementaryOffering();
		supplementaryOffering.getDelOffering().add(delOffering);

		final ChangeSubOfferingRequest changeSubOfferingRequest = new ChangeSubOfferingRequest();
		changeSubOfferingRequest.setSubAccessCode(subAccessCode);
		changeSubOfferingRequest.setSupplementaryOffering(supplementaryOffering);

		return super.marshall(changeSubOfferingRequest);
	}
}
