package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.assertNotNull;

import java.io.StringWriter;
import java.math.BigInteger;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.transform.stream.StreamResult;

import org.eclipse.persistence.jaxb.MarshallerProperties;
import org.eclipse.persistence.oxm.MediaType;
import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.AccountBasicInfo;
import com.huawei.bme.cbsinterface.bccommon.AccountInfo;
import com.huawei.bme.cbsinterface.bccommon.AccountInfo.CreditLimit;
import com.huawei.bme.cbsinterface.bccommon.Contact;
import com.huawei.bme.cbsinterface.bccommon.CustBasicInfo;
import com.huawei.bme.cbsinterface.bccommon.CustInfo;
import com.huawei.bme.cbsinterface.bccommon.FreeBillMedium;
import com.huawei.bme.cbsinterface.bccommon.IndividualInfo;
import com.huawei.bme.cbsinterface.bccommon.ObjectFactory;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.POfferingInst.OfferingInstProperty;
import com.huawei.bme.cbsinterface.bccommon.SimpleProperty;
import com.huawei.bme.cbsinterface.bccommon.SubBasicInfo;
import com.huawei.bme.cbsinterface.bccommon.SubIdentity;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.Account;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.PrimaryOffering;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.RegisterCustomer;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.Subscriber;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.Subscriber.SubPaymentMode;

import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;

public class CreateSubscriberTaskTest /*extends AbstractTest*/ {

	
public static JAXBContext context;
	
	static {
		try {
			context = ObjectFactoryCache.getInstance().getJaxbContext(CbsDriverConstants.JAXBCONTEXT);
		} catch (JAXBException e) {
			throw new IllegalArgumentException(e);
		}
	}
	
//	public CreateSubscriberTaskTest() /*throws Exception*/ {
//		//super("java:global/CBSAdapter/CreateSubscriberTask!hn.com.tigo.josm.common.adapter.task.Task");
//	}
	
	@Test
	public void createPospago() throws JAXBException {
		final String json = this.generateRequest();
		System.out.println(json);
		assertNotNull(json);
	}
	
	protected String marshall(final Object request) throws JAXBException {
		final StringWriter writer = new StringWriter();
		Marshaller marshaller = context.createMarshaller();
		marshaller.setProperty(MarshallerProperties.MEDIA_TYPE, MediaType.APPLICATION_JSON);
        marshaller.setProperty(MarshallerProperties.JSON_INCLUDE_ROOT, false);
		marshaller.marshal(request, new StreamResult(writer));
		return writer.toString();
	}

	private String generateRequest() throws JAXBException {
		final ObjectFactory factory = new ObjectFactory();
		final CustBasicInfo custBasicInfo = new CustBasicInfo();
		custBasicInfo.setCustSegment("GOV");
		custBasicInfo.setDFTPwd("406513");
		custBasicInfo.setDFTWrittenLang("2002");
		custBasicInfo.setDFTIVRLang("2002");
		custBasicInfo.setDFTBillCycleType("01");
		custBasicInfo.setDFTCurrencyID(BigInteger.valueOf(1153));
		custBasicInfo.setCustLevel(factory.createCustBasicInfoCustLevel("1"));
		custBasicInfo.setCustLoyalty("H");
		custBasicInfo.setDunningFlag("1");
		
		final CustInfo custInfo = new CustInfo();
		custInfo.setCustType("1");
		custInfo.setCustNodeType("1");
		custInfo.setCustClass("1");
		custInfo.setCustCode("6930290000070");
		custInfo.setCustBasicInfo(custBasicInfo);
		
		final IndividualInfo individualInfo = new IndividualInfo();
		individualInfo.setIDType(factory.createIndividualInfoIDType("9"));
		individualInfo.setIDNumber("123456");
		individualInfo.setIDValidity("20200919120000");
		individualInfo.setTitle(factory.createIndividualInfoTitle("1"));
		individualInfo.setFirstName("s");
		individualInfo.setMiddleName("x");
		individualInfo.setLastName("q");
		individualInfo.setGender(factory.createIndividualInfoGender("1"));
		
		final RegisterCustomer registerCustomer = new RegisterCustomer();
		registerCustomer.setOpType("2");
		registerCustomer.setCustKey("6930290000070");
		registerCustomer.setCustInfo(custInfo);
		registerCustomer.setIndividualInfo(individualInfo);
		
		final Contact contact = new Contact();
		contact.setTitle("1");
		contact.setFirstName("s");
		contact.setMiddleName("x");
		contact.setLastName("q");
		contact.setMobilePhone("50490000070");
		contact.setEmail("kingwdong@outlook.com");
		
		final FreeBillMedium freeBillMedium = new FreeBillMedium();
		freeBillMedium.setBMCode("3");
		freeBillMedium.setBMType("1");
		
		final AccountBasicInfo accountBasicInfo = new AccountBasicInfo();
		accountBasicInfo.setAcctName("AcctName");
		accountBasicInfo.setBillLang("2002");
		accountBasicInfo.setDunningFlag("1");
		accountBasicInfo.setContactInfo(contact);
		accountBasicInfo.getFreeBillMedium().add(freeBillMedium);
		
		SimpleProperty simpleProperty = new SimpleProperty();
		simpleProperty.setCode("C_ACCOUNT_CATEGORY");
		simpleProperty.setValue("0");
		accountBasicInfo.getAcctProperty().add(simpleProperty);
		
		simpleProperty = new SimpleProperty();
		simpleProperty.setCode("C_COLLECTION_CATEGORY");
		simpleProperty.setValue("M");
		accountBasicInfo.getAcctProperty().add(simpleProperty);
		
		final CreditLimit creditLimit = new CreditLimit();
		creditLimit.setLimitType("C_DEFAULT_INIT_CREDIT_LMT_POS");
		creditLimit.setLimitValue(1000000000L);
		
		final AccountInfo accountInfo = new AccountInfo();
		accountInfo.setAcctBasicInfo(accountBasicInfo);
		accountInfo.setBillCycleType("01");
		accountInfo.setAcctType("1");
		accountInfo.setPaymentType("1");
		accountInfo.setCurrencyID(BigInteger.valueOf(1153));
		accountInfo.setInitBalance(0L);
		accountInfo.getCreditLimit().add(creditLimit);
		accountInfo.setAcctPayMethod("1");
		
		final Account account = new Account();
		account.setAcctKey("6930290000074");
		account.setAcctInfo(accountInfo);
		
		final SubIdentity subIdentity = new SubIdentity();
		subIdentity.setPrimaryFlag("1");
		subIdentity.setSubIdentity("94517505");
		subIdentity.setSubIdentityType("1");
		
		final com.huawei.bme.cbsinterface.bccommon.Subscriber subscriberInfo = new com.huawei.bme.cbsinterface.bccommon.Subscriber();
		subscriberInfo.setBrand("1066632215");
		subscriberInfo.setSubClass("1");
		subscriberInfo.setNetworkType("1");
		subscriberInfo.setStatus("2");
		subscriberInfo.setActiveTimeLimit("20151212120000");
		subscriberInfo.getSubIdentity().add(subIdentity);
		
		final SubBasicInfo subBasicInfo = new SubBasicInfo();
		subBasicInfo.setWrittenLang("2002");
		subBasicInfo.setIVRLang("1");
		subBasicInfo.setDunningFlag("1");
		
		final SubPaymentMode subPaymentMode = new SubPaymentMode();
		subPaymentMode.setAcctKey("1");
		subPaymentMode.setPaymentMode("90000074");
		subPaymentMode.setPayRelationKey("6930290000074");
		
		final Subscriber subscriber = new Subscriber();
		subscriber.setSubscriberKey("90000074");
		subscriber.setSubscriberInfo(subscriberInfo);
		subscriber.setSubPaymentMode(subPaymentMode);
		
		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(BigInteger.valueOf(1367881927L));
		
		final PrimaryOffering primaryOffering = new PrimaryOffering();
		primaryOffering.setBundledFlag("S");
		primaryOffering.setOfferingKey(offeringKey);
		primaryOffering.setOfferingClass("I");
		primaryOffering.setStatus("2");
		
		OfferingInstProperty productInst = new OfferingInstProperty();
		productInst.setEffectiveTime("EffectiveTime");
		productInst.setExpirationTime("ExpirationTime");
		productInst.setPropCode("PropCode");
		productInst.setPropType("PropType");
		productInst.setValue("Value");
		primaryOffering.getOfferingInstProperty().add(productInst);
		
		final CreateSubscriberRequest request = new CreateSubscriberRequest();
		request.setRegisterCustomer(registerCustomer);
		request.getAccount().add(account);
		request.setPrimaryOffering(primaryOffering);
		request.setSubscriber(subscriber);

		return marshall(request);
	}
	
}
