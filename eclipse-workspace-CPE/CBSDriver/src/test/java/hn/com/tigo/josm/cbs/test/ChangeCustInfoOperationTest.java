package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.math.BigInteger;
import java.net.UnknownHostException;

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
import com.huawei.bme.cbsinterface.bcservices.ChangeCustInfoRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.ChangeCustInfoOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeCustInfoOperationTest extends AbstractTest {

	public ChangeCustInfoOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void testIndividual() throws UnknownHostException, AdapterException, JAXBException {
		generateMessageSeq();		
		try {
		final ChangeCustInfoOperation operation = new ChangeCustInfoOperation(this.generateIndividualRequest());
		final TaskResponseType response =  driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
		} catch (AdapterException e) {
			
		}
	}
	
	@Test
	public void testCorporate() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		final ChangeCustInfoOperation operation = new ChangeCustInfoOperation(this.generateCorporateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	private ChangeCustInfoRequestMsg generateCorporateRequest() throws UnknownHostException, AdapterException {
		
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

		final ChangeCustInfoRequestMsg request = new ChangeCustInfoRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setChangeCustInfoRequest(changeCustInfoRequest);

		return request;
	}

	private ChangeCustInfoRequestMsg generateIndividualRequest() throws UnknownHostException, AdapterException, JAXBException {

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

		final ChangeCustInfoRequestMsg request = new ChangeCustInfoRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setChangeCustInfoRequest(changeCustInfoRequest);

		return request;
	}

}
