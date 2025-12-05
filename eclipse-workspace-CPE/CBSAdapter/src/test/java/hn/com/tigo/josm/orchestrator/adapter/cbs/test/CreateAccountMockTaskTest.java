package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.assertTrue;

import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.AccountBasicInfo;
import com.huawei.bme.cbsinterface.bccommon.AccountInfo;
import com.huawei.bme.cbsinterface.bccommon.AccountInfo.CreditLimit;
import com.huawei.bme.cbsinterface.bccommon.Contact;
import com.huawei.bme.cbsinterface.bcservices.CreateAccountRequest;
import com.huawei.bme.cbsinterface.bcservices.CreateAccountRequest.Account;

import hn.com.tigo.josm.cbs.driver.common.DunningFlag;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class CreateAccountMockTaskTest extends AbstractTest {

	public CreateAccountMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/CreateAccountMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void test() throws AdapterException, JAXBException {
		try {
			final TaskResponseType response = task.executeTask(super.getTaskRequestType(this.getCreateAccountRequestMsg()));
			System.out.println(response.getResponseCode());
			System.out.println(response.getResponseDescription());
		} catch (AdapterException e) {
			assertTrue(e.getPlatformError().equals("118030200"));
		}
	}

	public String getCreateAccountRequestMsg() throws JAXBException {

		final Contact contactInfo = new Contact();
		contactInfo.setTitle(AdapterTest.title);
		contactInfo.setFirstName(AdapterTest.firstName);
		contactInfo.setLastName(AdapterTest.lastName);
		contactInfo.setMiddleName(AdapterTest.middleName);

		final AccountBasicInfo acctBasicInfo = new AccountBasicInfo();
		acctBasicInfo.setAcctName(AdapterTest.firstName + " " + AdapterTest.middleName + " " + AdapterTest.lastName);
		acctBasicInfo.setBillLang(AdapterTest.Language);
		acctBasicInfo.setContactInfo(contactInfo);
		acctBasicInfo.setDunningFlag(DunningFlag.NOTIFICATION_AND_SUSPENSION_NOT_PERMITTED.getValue());

		final CreditLimit creditLimit = new CreditLimit();
		creditLimit.setLimitType(AdapterTest.limitType);
		creditLimit.setLimitValue(Long.parseLong(AdapterTest.limitValue));

		final SimpleDateFormat simpleDate = new SimpleDateFormat("YYYYMMDDHHmmSS");
		final AccountInfo acctInfo = new AccountInfo();
		acctInfo.setAcctCode(simpleDate.format(Calendar.getInstance().getTime()));
		acctInfo.setBillCycleType(AdapterTest.billCycleType);
		acctInfo.setAcctType(AdapterTest.acctType);
		acctInfo.setPaymentType(AdapterTest.paymentType);
		acctInfo.setAcctClass(AdapterTest.acctClass);
		acctInfo.setCurrencyID(BigInteger.valueOf(Integer.parseInt(AdapterTest.Currency)));
		acctInfo.setInitBalance(Long.parseLong(AdapterTest.initBalance));
		acctInfo.getCreditLimit().add(creditLimit);
		acctInfo.setAcctPayMethod(AdapterTest.acctPayMethod);
		acctInfo.setAcctBasicInfo(acctBasicInfo);

		final Account account = new Account();
		account.setAcctKey(simpleDate.format(Calendar.getInstance().getTime()));
		account.setAcctInfo(acctInfo);

		final CreateAccountRequest request = new CreateAccountRequest();
		request.setRegisterCustKey(AdapterTest.customerId);
		request.setAccount(account);

		return super.marshall(request);
	}
}
