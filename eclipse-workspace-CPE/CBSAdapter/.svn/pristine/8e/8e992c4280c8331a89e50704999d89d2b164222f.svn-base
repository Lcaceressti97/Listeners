package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.assertNotNull;

import java.math.BigInteger;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.Address;
import com.huawei.bme.cbsinterface.bccommon.CustBasicInfo;
import com.huawei.bme.cbsinterface.bccommon.CustInfo;
import com.huawei.bme.cbsinterface.bccommon.IndividualInfo;
import com.huawei.bme.cbsinterface.bccommon.ObjectFactory;
import com.huawei.bme.cbsinterface.bcservices.CreateCustomerRequest;
import com.huawei.bme.cbsinterface.bcservices.CreateCustomerRequest.Customer;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class CreateCustomerMockTaskTest extends AbstractTest {

	public CreateCustomerMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/CreateCustomerMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	
	@Test
	public void test() throws AdapterException, JAXBException {
		final TaskResponseType response = task
				.executeTask(super.getTaskRequestType(this.getCreateCustomerRequestMsg()));
		assertNotNull(response);
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
	}

	public String getCreateCustomerRequestMsg() throws JAXBException {

		final ObjectFactory factory = new ObjectFactory();

		final CustBasicInfo custBasicInfo = new CustBasicInfo();
		custBasicInfo.setCustSegment(AdapterTest.custSegment);
		custBasicInfo.setDFTPwd(AdapterTest.dftPwd);
		custBasicInfo.setDFTWrittenLang(AdapterTest.languageCode);
		custBasicInfo.setDFTIVRLang(AdapterTest.languageCode);
		custBasicInfo.setDFTCurrencyID(BigInteger.valueOf(Integer.parseInt(AdapterTest.dftCurrencyID)));
		custBasicInfo.setCustLevel(factory.createCustBasicInfoCustLevel(AdapterTest.custLevel));
		custBasicInfo.setCustLoyalty(AdapterTest.custLoyalty);

		final CustInfo custInfo = new CustInfo();
		custInfo.setCustType(AdapterTest.custType);
		custInfo.setCustNodeType(AdapterTest.custNodeType);
		custInfo.setCustClass(AdapterTest.custClass);
		custInfo.setCustCode(AdapterTest.customerId);
		custInfo.setCustBasicInfo(custBasicInfo);

		final IndividualInfo individualInfo = new IndividualInfo();
		individualInfo.setIDType(factory.createIndividualInfoIDType(AdapterTest.idType));
		individualInfo.setIDNumber(AdapterTest.idNumber);
		individualInfo.setIDValidity(AdapterTest.idValidity);
		individualInfo.setTitle(factory.createIndividualInfoTitle(AdapterTest.title));
		individualInfo.setFirstName(AdapterTest.firstName);
		individualInfo.setMiddleName(AdapterTest.middleName);
		individualInfo.setLastName(AdapterTest.lastName);
		individualInfo.setGender(factory.createIndividualInfoGender(AdapterTest.gender));
		individualInfo.setNationality(factory.createIndividualInfoNationality(AdapterTest.nationality));
		individualInfo.setBirthday(AdapterTest.birthday);
		individualInfo.setHomeAddressKey(AdapterTest.addressKey);

		final Customer customer = new Customer();
		customer.setCustInfo(custInfo);
		customer.setCustKey(AdapterTest.customerId);
		customer.setIndividualInfo(individualInfo);

		final Address address = new Address();
		address.setAddressKey(AdapterTest.addressKey);
		address.setAddress1(AdapterTest.country);
		address.setAddress2(AdapterTest.department);
		address.setAddress3(AdapterTest.city);
		address.setAddress5(AdapterTest.addressValue);

		final CreateCustomerRequest request = new CreateCustomerRequest();
		request.setRegisterCustKey(AdapterTest.customerId);
		request.setCustomer(customer);
		request.getAddressInfo().add(address);

		return super.marshall(request);
	}
	
}
