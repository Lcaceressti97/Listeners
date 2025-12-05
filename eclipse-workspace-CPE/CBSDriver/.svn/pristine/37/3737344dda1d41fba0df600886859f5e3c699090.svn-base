package hn.com.tigo.josm.cbs.test;

import java.math.BigInteger;
import java.net.UnknownHostException;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.InstProperty.SubPropInst;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequest.OfferingInst;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequest.OfferingInst.OfferingOwner;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequest.OfferingInst.ProductInst;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequest.OfferingInst.ProductInst.AddProperty;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.ChangeOfferingPropertyOperation;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * ChangeOfferingPropertyOperationTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 12/04/2018 02:57:11 PM 2018
 */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ChangeOfferingPropertyOperationTest extends AbstractTest {

	private String subscriber = "94505541";

	/**
	 * Instantiates a new change offering property operation test.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public ChangeOfferingPropertyOperationTest() throws AdapterException {
		super();
		ChangeOfferingPropertyOperationTest.messageSeq = "0de957ae-6744-4ffb-8d80-069daf9781de_100750388";
	}

	/**
	 * DriverTest.
	 *
	 * @throws UnknownHostException
	 *             the unknown host exception
	 * @throws AdapterException
	 *             the adapter exception
	 */
	@Test(expected = AdapterException.class)
	public void testAdd() throws UnknownHostException, AdapterException {

		final ChangeOfferingPropertyOperation operation = new ChangeOfferingPropertyOperation(
				this.generateAddRequest());
		driver.executeDriver(operation);
	}

	@Test(expected = AdapterException.class)
	public void testDelete() throws UnknownHostException, AdapterException {
		final ChangeOfferingPropertyOperation operation = new ChangeOfferingPropertyOperation(
				this.generateDeleteRequest());
		driver.executeDriver(operation);
	}

	@Test(expected = AdapterException.class)
	public void testFail() throws UnknownHostException, AdapterException {
		this.subscriber = null;
		final ChangeOfferingPropertyOperation operation = new ChangeOfferingPropertyOperation(
				this.generateAddRequest());
		driver.executeDriver(operation);
	}

	/**
	 * Generate request.
	 *
	 * @return the change offering property request msg
	 * @throws UnknownHostException
	 *             the unknown host exception
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private ChangeOfferingPropertyRequestMsg generateAddRequest() throws UnknownHostException, AdapterException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(this.subscriber);

		final OfferingOwner offeringOwner = new OfferingOwner();
		offeringOwner.setSubAccessCode(subAccessCode);

		final EffectMode effectMode = new EffectMode();
		effectMode.setMode(DriverTest.effectiveMode);

		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(BigInteger.valueOf(569728761));

		final AddProperty addProperty = new AddProperty();
		addProperty.setEffectiveTime(effectMode);
		addProperty.setPropCode("C_FNINFO");
		addProperty.setPropType("2");

		SubPropInst subPropInst = new SubPropInst();
		subPropInst.setSubPropCode("C_FN_SERIAL_NO");
		subPropInst.setValue("4");
		addProperty.getSubPropInst().add(subPropInst);

		subPropInst = new SubPropInst();
		subPropInst.setSubPropCode("C_FN_NUMBER");
		subPropInst.setValue("50496304850");
		addProperty.getSubPropInst().add(subPropInst);

		subPropInst = new SubPropInst();
		subPropInst.setSubPropCode("C_FN_GROUP");
		subPropInst.setValue("1");
		addProperty.getSubPropInst().add(subPropInst);

		final ProductInst productInst = new ProductInst();
		productInst.setProductID("1023");
		productInst.getAddProperty().add(addProperty);

		final OfferingInst offeringInst = new OfferingInst();
		offeringInst.setOfferingOwner(offeringOwner);
		offeringInst.setOfferingKey(offeringKey);
		offeringInst.getProductInst().add(productInst);

		final ChangeOfferingPropertyRequest changeOfferingPropertyRequest = new ChangeOfferingPropertyRequest();
		changeOfferingPropertyRequest.getOfferingInst().add(offeringInst);

		final ChangeOfferingPropertyRequestMsg request = new ChangeOfferingPropertyRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setChangeOfferingPropertyRequest(changeOfferingPropertyRequest);
		return request;
	}

	private ChangeOfferingPropertyRequestMsg generateDeleteRequest() throws UnknownHostException, AdapterException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(this.subscriber);

		final OfferingOwner offeringOwner = new OfferingOwner();
		offeringOwner.setSubAccessCode(subAccessCode);

		final EffectMode effectMode = new EffectMode();
		effectMode.setMode(DriverTest.effectiveMode);

		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(BigInteger.valueOf(569728761));

		final AddProperty addProperty = new AddProperty();
		addProperty.setEffectiveTime(effectMode);
		addProperty.setPropCode("C_FNINFO");
		addProperty.setPropType("2");

		SubPropInst subPropInst = new SubPropInst();
		subPropInst.setSubPropCode("C_FN_SERIAL_NO");
		subPropInst.setValue("4");
		addProperty.getSubPropInst().add(subPropInst);

		subPropInst = new SubPropInst();
		subPropInst.setSubPropCode("C_FN_NUMBER");
		subPropInst.setValue("50496304850");
		addProperty.getSubPropInst().add(subPropInst);

		subPropInst = new SubPropInst();
		subPropInst.setSubPropCode("C_FN_GROUP");
		subPropInst.setValue("1");
		addProperty.getSubPropInst().add(subPropInst);

		final ProductInst productInst = new ProductInst();
		productInst.setProductID("1023");
		productInst.getAddProperty().add(addProperty);

		final OfferingInst offeringInst = new OfferingInst();
		offeringInst.setOfferingOwner(offeringOwner);
		offeringInst.setOfferingKey(offeringKey);
		offeringInst.getProductInst().add(productInst);

		final ChangeOfferingPropertyRequest changeOfferingPropertyRequest = new ChangeOfferingPropertyRequest();
		changeOfferingPropertyRequest.getOfferingInst().add(offeringInst);

		final ChangeOfferingPropertyRequestMsg request = new ChangeOfferingPropertyRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setChangeOfferingPropertyRequest(changeOfferingPropertyRequest);
		return request;
	}

}
