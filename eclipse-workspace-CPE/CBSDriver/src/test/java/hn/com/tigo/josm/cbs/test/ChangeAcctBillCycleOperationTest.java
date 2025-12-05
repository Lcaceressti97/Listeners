package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bcservices.ChangeAcctBillCycleRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeAcctBillCycleRequest.Account;
import com.huawei.bme.cbsinterface.bcservices.ChangeAcctBillCycleRequest.Account.RootAccount;
import com.huawei.bme.cbsinterface.bcservices.ChangeAcctBillCycleRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.ChangeAcctBillCycleOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeAcctBillCycleOperationTest extends AbstractTest {

	private String subscriber;

	public ChangeAcctBillCycleOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void test() throws UnknownHostException, AdapterException {
		this.subscriber = DriverTest.subscriber;
		final ChangeAcctBillCycleOperation operation = new ChangeAcctBillCycleOperation(this.generateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Test(expected = AdapterException.class)
	public void testFail() throws UnknownHostException, AdapterException {
		this.subscriber = null;
		final ChangeAcctBillCycleOperation operation = new ChangeAcctBillCycleOperation(this.generateRequest());
		driver.executeDriver(operation);
	}

	private ChangeAcctBillCycleRequestMsg generateRequest() throws UnknownHostException, AdapterException {

		final RootAccount rootAccount = new RootAccount();
		rootAccount.setPrimaryIdentity(this.subscriber);

		final Account account = new Account();
		account.setRootAccount(rootAccount);

		final EffectMode effectMode = new EffectMode();
		effectMode.setMode(DriverTest.effectiveModeActtBillCycle);
		effectMode.setTime(DriverTest.effectiveTime);

		final ChangeAcctBillCycleRequest changeAcctBillCycleRequest = new ChangeAcctBillCycleRequest();
		changeAcctBillCycleRequest.setAccount(account);
		changeAcctBillCycleRequest.setOldBillCycleType(DriverTest.billCycleType);
		changeAcctBillCycleRequest.setNewBillCycleType("02");
		changeAcctBillCycleRequest.setEffectiveTime(effectMode);

		final ChangeAcctBillCycleRequestMsg request = new ChangeAcctBillCycleRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setChangeAcctBillCycleRequest(changeAcctBillCycleRequest);
		return request;
	}

}
