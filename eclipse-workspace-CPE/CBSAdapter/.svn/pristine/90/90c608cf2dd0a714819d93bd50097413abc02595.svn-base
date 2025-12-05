package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bcservices.ChangeAcctBillCycleRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeAcctBillCycleRequest.Account;
import com.huawei.bme.cbsinterface.bcservices.ChangeAcctBillCycleRequest.Account.RootAccount;

import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeBillCycleTaskTest extends AbstractTest {

	public ChangeBillCycleTaskTest() throws Exception {
		super("java:global/CBSAdapter/ChangeBillCycleTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void test() throws JAXBException {
		try {
			task.executeTask(super.getTaskRequestType(this.generateRequest()));
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	private String generateRequest() throws JAXBException {

		final RootAccount rootAccount = new RootAccount();
		rootAccount.setPrimaryIdentity(AdapterTest.subscriber);

		final Account account = new Account();
		account.setRootAccount(rootAccount);

		final EffectMode effectMode = new EffectMode();
		effectMode.setMode(AdapterTest.effectiveModeActtBillCycle);
		effectMode.setTime(AdapterTest.effectiveTime);

		final ChangeAcctBillCycleRequest changeAcctBillCycleRequest = new ChangeAcctBillCycleRequest();
		changeAcctBillCycleRequest.setAccount(account);
		changeAcctBillCycleRequest.setOldBillCycleType(AdapterTest.billCycleType);
		changeAcctBillCycleRequest.setNewBillCycleType("02");
		changeAcctBillCycleRequest.setEffectiveTime(effectMode);

		return super.marshall(changeAcctBillCycleRequest);
	}

}
