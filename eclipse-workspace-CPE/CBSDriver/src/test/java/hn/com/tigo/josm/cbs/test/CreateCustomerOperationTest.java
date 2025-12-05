package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.math.BigInteger;
import java.net.UnknownHostException;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import com.huawei.bme.cbsinterface.bccommon.Address;
import com.huawei.bme.cbsinterface.bccommon.CustBasicInfo;
import com.huawei.bme.cbsinterface.bccommon.CustInfo;
import com.huawei.bme.cbsinterface.bccommon.IndividualInfo;
import com.huawei.bme.cbsinterface.bccommon.ObjectFactory;
import com.huawei.bme.cbsinterface.bcservices.CreateCustomerRequest;
import com.huawei.bme.cbsinterface.bcservices.CreateCustomerRequest.Customer;
import com.huawei.bme.cbsinterface.bcservices.CreateCustomerRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.CreateCustomerOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class CreateCustomerOperationTest extends AbstractTest {

	public CreateCustomerOperationTest() throws AdapterException {
		super();
	}

	/**
	 * Create a customer
	 * 
	 * @throws AdapterException
	 */
	@Test
	public void testA() throws AdapterException {
		generateMessageSeq();
		final CreateCustomerRequestMsg msg = getCreateCustomerRequestMsg(DriverTest.customerId, DriverTest.custSegment,
				DriverTest.dftPwd, DriverTest.languageCode, DriverTest.dftCurrencyID, DriverTest.custLevel,
				DriverTest.custLoyalty, DriverTest.custType, DriverTest.custNodeType, DriverTest.custClass,
				DriverTest.idType, DriverTest.idNumber, DriverTest.idValidity, DriverTest.title, DriverTest.firstName,
				DriverTest.middleName, DriverTest.lastName, DriverTest.gender, DriverTest.nationality,
				DriverTest.birthday, DriverTest.country, DriverTest.department, DriverTest.city,
				DriverTest.addressValue);
		final CreateCustomerOperation createCustomerOperation = new CreateCustomerOperation(msg);

		final TaskResponseType response = driver.executeDriver(createCustomerOperation);
		assertEquals(response.getResponseCode(), 0);

	}

	@Test(expected = AdapterException.class)
	public void testC() throws AdapterException {
		generateMessageSeq();
		final CreateCustomerRequestMsg msg = getCreateCustomerRequestMsg(null, DriverTest.custSegment,
				DriverTest.dftPwd, DriverTest.languageCode, DriverTest.dftCurrencyID, DriverTest.custLevel,
				DriverTest.custLoyalty, DriverTest.custType, DriverTest.custNodeType, DriverTest.custClass,
				DriverTest.idType, DriverTest.idNumber, DriverTest.idValidity, DriverTest.title, DriverTest.firstName,
				DriverTest.middleName, DriverTest.lastName, DriverTest.gender, DriverTest.nationality,
				DriverTest.birthday, DriverTest.country, DriverTest.department, DriverTest.city,
				DriverTest.addressValue);
		final CreateCustomerOperation createCustomerOperation = new CreateCustomerOperation(msg);

		driver.executeDriver(createCustomerOperation);

	}

	public CreateCustomerRequestMsg getCreateCustomerRequestMsg(final String customerCode, final String custSegment,
			final String dftPwd, final String languageCode, final long dftCurrencyID, final String custLevel,
			final String custLoyalty, final String custType, final String custNodeType, final String custClass,
			final String idType, final String idNumber, final String idValidity, final String title,
			final String firstName, final String middleName, final String lastName, final String gender,
			final String nationality, final String birthday, final String country, final String department,
			final String city, final String addressValue) {

		final CreateCustomerRequestMsg msg = new CreateCustomerRequestMsg();

		try {

			final ObjectFactory factory = new ObjectFactory();

			final CustBasicInfo custBasicInfo = new CustBasicInfo();
			custBasicInfo.setCustSegment(custSegment);
			custBasicInfo.setDFTPwd(dftPwd);
			custBasicInfo.setDFTWrittenLang(languageCode);
			custBasicInfo.setDFTIVRLang(languageCode);
			custBasicInfo.setDFTCurrencyID(BigInteger.valueOf(dftCurrencyID));
			custBasicInfo.setCustLevel(factory.createCustBasicInfoCustLevel(custLevel));
			custBasicInfo.setCustLoyalty(custLoyalty);

			final CustInfo custInfo = new CustInfo();
			custInfo.setCustType(custType);
			custInfo.setCustNodeType(custNodeType);
			custInfo.setCustClass(custClass);
			custInfo.setCustCode(customerCode);
			custInfo.setCustBasicInfo(custBasicInfo);

			final IndividualInfo individualInfo = new IndividualInfo();
			individualInfo.setIDType(factory.createIndividualInfoIDType(idType));
			individualInfo.setIDNumber(idNumber);
			individualInfo.setIDValidity(idValidity);
			individualInfo.setTitle(factory.createIndividualInfoTitle(title));
			individualInfo.setFirstName(firstName);
			individualInfo.setMiddleName(middleName);
			individualInfo.setLastName(lastName);
			individualInfo.setGender(factory.createIndividualInfoGender(gender));
			individualInfo.setNationality(factory.createIndividualInfoNationality(nationality));
			individualInfo.setBirthday(birthday);
			individualInfo.setHomeAddressKey(DriverTest.addressKey);

			final Customer customer = new Customer();
			customer.setCustInfo(custInfo);
			customer.setCustKey(customerCode);
			customer.setIndividualInfo(individualInfo);

			final Address address = new Address();
			address.setAddressKey(DriverTest.addressKey);
			address.setAddress1(country);
			address.setAddress2(department);
			address.setAddress3(city);
			address.setAddress5(addressValue);

			final CreateCustomerRequest request = new CreateCustomerRequest();
			request.setRegisterCustKey(customerCode);
			request.setCustomer(customer);
			request.getAddressInfo().add(address);

			msg.setRequestHeader(createRequestHeader());
			msg.setCreateCustomerRequest(request);
		} catch (UnknownHostException | AdapterException e) {
			fail(e.getMessage());
		}

		return msg;
	}

}
