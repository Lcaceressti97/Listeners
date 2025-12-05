package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.math.BigInteger;
import java.net.UnknownHostException;

import javax.xml.bind.JAXBElement;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.AccountBasicInfo;
import com.huawei.bme.cbsinterface.bccommon.AccountInfo;
import com.huawei.bme.cbsinterface.bccommon.Contact;
import com.huawei.bme.cbsinterface.bccommon.CustInfo;
import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.IndividualInfo;
import com.huawei.bme.cbsinterface.bccommon.ObjectFactory;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.ProductInst;
import com.huawei.bme.cbsinterface.bccommon.SimpleProperty;
import com.huawei.bme.cbsinterface.bccommon.SubBasicInfo;
import com.huawei.bme.cbsinterface.bccommon.SubIdentity;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.Account;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.PrimaryOffering;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.RegisterCustomer;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.Subscriber;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.SupplementaryOffering;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.Subscriber.SubPaymentMode;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequestMsg;

import hn.com.tigo.josm.cbs.driver.common.DunningFlag;
import hn.com.tigo.josm.cbs.driver.common.LateFeeChargeable;
import hn.com.tigo.josm.cbs.driver.common.RedlistFlag;
import hn.com.tigo.josm.cbs.driver.operations.CreateSubscriberOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * CreateSubscriberOperationTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 12/04/2018 03:20:01 PM 2018
 */
public class CreateSubscriberOperationTest extends AbstractTest {

	private String subscriber;

	/**
	 * Instantiates a new creates the subscriber operation test.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public CreateSubscriberOperationTest() throws AdapterException {
		super();
	}

	/**
	 * DriverTest.
	 *
	 * @throws UnknownHostException
	 *             the unknown host exception
	 * @throws AdapterException
	 *             the adapter exception
	 */
	@Test
	public void test() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		this.subscriber = DriverTest.subscriber;
		final CreateSubscriberOperation operation = new CreateSubscriberOperation(this.generateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Test(expected = AdapterException.class)
	public void testFail() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		this.subscriber = null;
		final CreateSubscriberOperation operation = new CreateSubscriberOperation(this.generateRequest());
		driver.executeDriver(operation);
	}

	/**
	 * Generate request.
	 *
	 * @return the creates the subscriber request msg
	 * @throws UnknownHostException
	 *             the unknown host exception
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private CreateSubscriberRequestMsg generateRequest() throws UnknownHostException, AdapterException {

		final CustInfo custInfo = new CustInfo();
		custInfo.setCustType(DriverTest.custType);
		custInfo.setCustNodeType(DriverTest.custNodeType);
		custInfo.setCustClass(DriverTest.custClass);
		custInfo.setCustCode(DriverTest.customerId);

		final ObjectFactory objectFactoryIF = new ObjectFactory();
		final JAXBElement<String> ifIdType = objectFactoryIF.createIndividualInfoIDType(DriverTest.idType);
		final JAXBElement<String> ifTitle = objectFactoryIF.createIndividualInfoTitle(DriverTest.title);
		final JAXBElement<String> ifGender = objectFactoryIF.createIndividualInfoGender(DriverTest.gender);

		final IndividualInfo individualInfo = new IndividualInfo();
		individualInfo.setIDType(ifIdType);
		individualInfo.setIDNumber(DriverTest.idNumber);
		individualInfo.setTitle(ifTitle);
		individualInfo.setFirstName(DriverTest.firstName);
		individualInfo.setMiddleName(DriverTest.middleName);
		individualInfo.setLastName(DriverTest.lastName);
		individualInfo.setGender(ifGender);

		final RegisterCustomer registerCustomer = new RegisterCustomer();
		registerCustomer.setCustKey(DriverTest.customerId);
		registerCustomer.setOpType("2");
		registerCustomer.setCustInfo(custInfo);
		registerCustomer.setIndividualInfo(individualInfo);

		final Contact contactInfo = new Contact();
		contactInfo.setTitle(DriverTest.title);
		contactInfo.setFirstName(DriverTest.firstName);
		contactInfo.setMiddleName(DriverTest.middleName);
		contactInfo.setLastName(DriverTest.lastName);

		final SimpleProperty simpleProperty = new SimpleProperty();
		simpleProperty.setCode(DriverTest.simplePropertyCode);
		simpleProperty.setValue(DriverTest.simplePropertyValue);

		final AccountBasicInfo acctBasicInfo = new AccountBasicInfo();
		acctBasicInfo.setAcctName(DriverTest.firstName + " " + DriverTest.middleName + " " + DriverTest.lastName);
		acctBasicInfo.setBillLang(DriverTest.Language);
		acctBasicInfo.setDunningFlag(DunningFlag.NOTIFICATION_AND_SUSPENSION_PERMITTED.getValue());
		acctBasicInfo.setContactInfo(contactInfo);

		final AccountInfo acctInfo = new AccountInfo();
		acctInfo.setAcctCode(DriverTest.acctKey);
		acctInfo.setBillCycleType(DriverTest.billCycleType);
		acctInfo.setAcctType(DriverTest.acctType);
		acctInfo.setPaymentType(DriverTest.paymentType);
		acctInfo.setAcctClass(DriverTest.acctClass);
		acctInfo.setCurrencyID(BigInteger.valueOf(DriverTest.Currency));
		acctInfo.setInitBalance(DriverTest.initBalance);
		acctInfo.setAcctPayMethod(DriverTest.acctPayMethod);
		acctInfo.setUserCustomerKey(DriverTest.customerId);
		acctBasicInfo.setLateFeeChargeable(LateFeeChargeable.WAIVE_LATE_PAYMENT_FEE.getValue());
		acctBasicInfo.setRedlistFlag(RedlistFlag.NO.getValue());
		acctInfo.setAcctBasicInfo(acctBasicInfo);

		final Account account = new Account();
		account.setAcctKey(DriverTest.acctKey);
		account.setAcctInfo(acctInfo);
		
		final SubBasicInfo subBasicInfo = new SubBasicInfo();
		subBasicInfo.setWrittenLang(DriverTest.Language);
		subBasicInfo.setIVRLang(DriverTest.Language);
		subBasicInfo.setSubLevel(DriverTest.subLevel);
		subBasicInfo.setDunningFlag(DunningFlag.NOTIFICATION_AND_SUSPENSION_NOT_PERMITTED.getValue());
		subBasicInfo.getSubProperty().add(simpleProperty);

		final SubIdentity subIdentity = new SubIdentity();
		subIdentity.setPrimaryFlag(DriverTest.primaryFlagSubIdentity);
		subIdentity.setSubIdentity(this.subscriber);
		subIdentity.setSubIdentityType(DriverTest.subIdentityType);

		final com.huawei.bme.cbsinterface.bccommon.Subscriber subscriberInfo = new com.huawei.bme.cbsinterface.bccommon.Subscriber();
		subscriberInfo.setUserCustomerKey(DriverTest.customerId);
		subscriberInfo.setBrand(DriverTest.brand);
		subscriberInfo.setSubClass(DriverTest.subscriberSubClass);
		subscriberInfo.setNetworkType(DriverTest.networkType);
		subscriberInfo.setStatus(DriverTest.status);
		subscriberInfo.setActiveTimeLimit(DriverTest.activeTimeLimit);
		subscriberInfo.setSubBasicInfo(subBasicInfo);
		subscriberInfo.getSubIdentity().add(subIdentity);

		final SubPaymentMode subPaymentMode = new SubPaymentMode();
		subPaymentMode.setAcctKey(DriverTest.acctKey);
		subPaymentMode.setPaymentMode(DriverTest.paymentType);
		subPaymentMode.setPayRelationKey(this.subscriber);

		final Subscriber subscriber = new Subscriber();
		subscriber.setSubscriberKey(this.subscriber);
		subscriber.setSubscriberInfo(subscriberInfo);
		subscriber.setSubPaymentMode(subPaymentMode);

		OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(DriverTest.offeringID);

		final PrimaryOffering primaryOffering = new PrimaryOffering();
		primaryOffering.setBundledFlag(DriverTest.bundleFlag);
		primaryOffering.setStatus(DriverTest.status);
		primaryOffering.setOfferingClass(DriverTest.offeringClass);
		primaryOffering.setOfferingKey(offeringKey);

		final ProductInst productInst = new ProductInst();
		productInst.setNetworkType(DriverTest.networkType);
		productInst.setPackageFlag(DriverTest.packageFlag);
		productInst.setPrimaryFlag(DriverTest.primaryFlagProductInst);
		productInst.setProductID(DriverTest.productId);
		productInst.setProductType(DriverTest.productType);
		primaryOffering.getProductInst().add(productInst);

		final EffectMode effectMode = new EffectMode();
		effectMode.setMode(DriverTest.effectiveMode);
		effectMode.setTime(DriverTest.effectiveTime);

		offeringKey = new OfferingKey();
		offeringKey.setOfferingID(DriverTest.suplementaryOfferingId);

		final SupplementaryOffering supplementaryOffering = new SupplementaryOffering();
		supplementaryOffering.setOfferingKey(offeringKey);
		supplementaryOffering.setBundledFlag(DriverTest.bundleFlag);
		supplementaryOffering.setOfferingClass(DriverTest.offeringClass);
		supplementaryOffering.setStatus(DriverTest.status);
		supplementaryOffering.setExpirationTime(DriverTest.expireTime);
		supplementaryOffering.setEffectiveTime(effectMode);

		final CreateSubscriberRequest createSubscriberRequest = new CreateSubscriberRequest();
		createSubscriberRequest.setRegisterCustomer(registerCustomer);
		createSubscriberRequest.setSubscriber(subscriber);
		createSubscriberRequest.setPrimaryOffering(primaryOffering);
		createSubscriberRequest.getSupplementaryOffering().add(supplementaryOffering);
		createSubscriberRequest.getAccount().add(account);

		final CreateSubscriberRequestMsg request = new CreateSubscriberRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setCreateSubscriberRequest(createSubscriberRequest);

		return request;

	}

}
