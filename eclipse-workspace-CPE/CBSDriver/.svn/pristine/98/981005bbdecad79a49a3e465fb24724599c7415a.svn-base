package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.math.BigInteger;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.AccountBasicInfo;
import com.huawei.bme.cbsinterface.bccommon.AccountInfo;
import com.huawei.bme.cbsinterface.bccommon.AccountInfo.CreditLimit;
import com.huawei.bme.cbsinterface.bccommon.Contact;
import com.huawei.bme.cbsinterface.bcservices.CreateAccountRequest;
import com.huawei.bme.cbsinterface.bcservices.CreateAccountRequest.Account;
import com.huawei.bme.cbsinterface.bcservices.CreateAccountRequestMsg;

import hn.com.tigo.josm.cbs.driver.common.DunningFlag;
import hn.com.tigo.josm.cbs.driver.operations.CreateAccountOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class CreateAccountOperationTest extends AbstractTest {
	
	private String custumerId = "";

	public CreateAccountOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void test() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		this.custumerId = DriverTest.customerId;
		final CreateAccountRequestMsg msg = getCreateAccountRequestMsg(DriverTest.billCycleType, DriverTest.acctType,
				DriverTest.paymentType, DriverTest.acctClass, DriverTest.initBalance, DriverTest.acctPayMethod,
				DriverTest.limitType, DriverTest.limitValue);
		final CreateAccountOperation operation = new CreateAccountOperation(msg);
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);

	}

	@Test(expected = AdapterException.class)
	public void testFail() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		final CreateAccountRequestMsg msg = getCreateAccountRequestMsg(DriverTest.billCycleType, DriverTest.acctType,
				DriverTest.paymentType, DriverTest.acctClass, DriverTest.initBalance, DriverTest.acctPayMethod,
				DriverTest.limitType, DriverTest.limitValue);
		final CreateAccountOperation operation = new CreateAccountOperation(msg);
		driver.executeDriver(operation);

	}

	public CreateAccountRequestMsg getCreateAccountRequestMsg(final String billCycleType, final String acctType,
			final String paymentType, final String acctClass, final long initBalance, final String acctPayMethod,
			final String limitType, final long limitValue) throws UnknownHostException, AdapterException {

		final Contact contactInfo = new Contact();
		contactInfo.setTitle(DriverTest.title);
		contactInfo.setFirstName(DriverTest.firstName);
		contactInfo.setLastName(DriverTest.lastName);
		contactInfo.setMiddleName(DriverTest.middleName);

		final AccountBasicInfo acctBasicInfo = new AccountBasicInfo();
		acctBasicInfo.setAcctName(DriverTest.firstName + " " + DriverTest.middleName + " " + DriverTest.lastName);
		acctBasicInfo.setBillLang(DriverTest.Language);
		acctBasicInfo.setContactInfo(contactInfo);
		acctBasicInfo.setDunningFlag(DunningFlag.NOTIFICATION_AND_SUSPENSION_NOT_PERMITTED.getValue());

		final CreditLimit creditLimit = new CreditLimit();
		creditLimit.setLimitType(limitType);
		creditLimit.setLimitValue(limitValue);

		final SimpleDateFormat simpleDate = new SimpleDateFormat("YYYYMMDDHHmmSS");
		final AccountInfo acctInfo = new AccountInfo();
		acctInfo.setAcctCode(simpleDate.format(Calendar.getInstance().getTime()));
		acctInfo.setBillCycleType(billCycleType);
		acctInfo.setAcctType(acctType);
		acctInfo.setPaymentType(paymentType);
		acctInfo.setAcctClass(acctClass);
		acctInfo.setCurrencyID(BigInteger.valueOf(DriverTest.Currency));
		acctInfo.setInitBalance(initBalance);
		acctInfo.getCreditLimit().add(creditLimit);
		acctInfo.setAcctPayMethod(acctPayMethod);
		acctInfo.setAcctBasicInfo(acctBasicInfo);

		final Account account = new Account();
		account.setAcctKey(simpleDate.format(Calendar.getInstance().getTime()));
		account.setAcctInfo(acctInfo);

		final CreateAccountRequest request = new CreateAccountRequest();
		request.setRegisterCustKey(this.custumerId);
		request.setAccount(account);

		final CreateAccountRequestMsg msg = new CreateAccountRequestMsg();
		msg.setRequestHeader(createRequestHeader());
		msg.setCreateAccountRequest(request);

		return msg;
	}

}
