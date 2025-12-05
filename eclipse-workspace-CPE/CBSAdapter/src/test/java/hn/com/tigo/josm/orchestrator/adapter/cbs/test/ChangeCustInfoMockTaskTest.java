package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import java.math.BigInteger;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.CustAccessCode;
import com.huawei.bme.cbsinterface.bccommon.CustBasicInfo;
import com.huawei.bme.cbsinterface.bccommon.IndividualInfo;
import com.huawei.bme.cbsinterface.bccommon.ObjectFactory;
import com.huawei.bme.cbsinterface.bccommon.OrgInfo;
import com.huawei.bme.cbsinterface.bcservices.ChangeCustInfoRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeCustInfoRequest.CustInfo;

import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeCustInfoMockTaskTest extends AbstractTest  {

	public ChangeCustInfoMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/ChangeCustInfoMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	
	@Test
	public void testIndividual() throws JAXBException {
		try {
			task.executeTask(super.getTaskRequestType(this.generateIndividualRequest()));
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	@Test
	public void testCorporative() throws JAXBException {
		try {
			task.executeTask(super.getTaskRequestType(this.generateCorporativeRequest()));
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	private String generateCorporativeRequest() throws JAXBException {
		final ObjectFactory objectFactoryIF = new ObjectFactory();
		final JAXBElement<String> level = objectFactoryIF.createCustBasicInfoCustLevel("1");
		final JAXBElement<String> idType = objectFactoryIF.createOrgInfoIDType("4");
		
		final CustBasicInfo custBasicInfo = new CustBasicInfo();
		custBasicInfo.setCustSegment("GOV2");
		custBasicInfo.setDFTPwd("r8q0a5WwGNboj9I35XzNcQ==");
		custBasicInfo.setDFTWrittenLang("2047");
		custBasicInfo.setDFTIVRLang("2047");
		custBasicInfo.setDFTCurrencyID(new BigInteger(String.valueOf(1153)));
		custBasicInfo.setCustLevel(level);
		custBasicInfo.setCustLoyalty("H");
		
		final OrgInfo orgInfo = new OrgInfo();
		orgInfo.setIDType(idType);
		orgInfo.setIDNumber("123456789012345");
		orgInfo.setIDValidity("20501231235959");
		orgInfo.setOrgName("PRUEBAS HOY SANTA ESMERALDA");

		final CustInfo custInfo = new CustInfo();
		custInfo.setCustBasicInfo(custBasicInfo);		
		custInfo.setOrganization(orgInfo);

		final CustAccessCode custAccessCode = new CustAccessCode();
		custAccessCode.setCustomerKey("1234Test");

		final ChangeCustInfoRequest changeCustInfoRequest = new ChangeCustInfoRequest();
		changeCustInfoRequest.setCustAccessCode(custAccessCode);
		changeCustInfoRequest.setCustInfo(custInfo);
		return super.marshall(changeCustInfoRequest);
	}

	private String generateIndividualRequest() throws JAXBException {
		final CustBasicInfo custBasicInfo = new CustBasicInfo();
		custBasicInfo.setCustSegment("GOV1");
		custBasicInfo.setDFTPwd("r8q0a5WwGNboj9I35XzNcQ==");
		custBasicInfo.setDFTWrittenLang("2047");
		custBasicInfo.setDFTIVRLang("2047");
		custBasicInfo.setDFTCurrencyID(new BigInteger(String.valueOf(1061)));

		final ObjectFactory objectFactoryIF = new ObjectFactory();
		final JAXBElement<String> idType = objectFactoryIF.createIndividualInfoIDType("4");
		final JAXBElement<String> title = objectFactoryIF.createIndividualInfoTitle("1");
		final JAXBElement<String> gender = objectFactoryIF.createIndividualInfoGender("1");
		final JAXBElement<String> nacionality = objectFactoryIF.createIndividualInfoNationality("HONDURENA");

		final IndividualInfo individualInfo = new IndividualInfo();
		individualInfo.setIDType(idType);
		individualInfo.setIDNumber("08011987458962");
		individualInfo.setIDValidity("20301212000000");
		individualInfo.setTitle(title);
		individualInfo.setFirstName("PRUEBAS_SANTA_ESMERALDA_INDIVIDUALa");
		individualInfo.setGender(gender);
		individualInfo.setNationality(nacionality);
		individualInfo.setBirthday("19801231235959");

		final CustInfo custInfo = new CustInfo();
		custInfo.setCustBasicInfo(custBasicInfo);
		custInfo.setIndividual(individualInfo);

		final CustAccessCode custAccessCode = new CustAccessCode();
		custAccessCode.setCustomerKey("123Test");

		final ChangeCustInfoRequest changeCustInfoRequest = new ChangeCustInfoRequest();
		changeCustInfoRequest.setCustAccessCode(custAccessCode);
		changeCustInfoRequest.setCustInfo(custInfo);
		return super.marshall(changeCustInfoRequest);
	}
}
