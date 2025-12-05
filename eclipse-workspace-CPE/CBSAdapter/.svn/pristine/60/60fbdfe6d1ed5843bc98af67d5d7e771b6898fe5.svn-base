package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bcservices.ChangeAcctBillCycleRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeAcctBillCycleRequest.Account;
import com.huawei.bme.cbsinterface.bcservices.ChangeAcctBillCycleRequest.Account.RootAccount;

import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeBillCycleMockTaskTest extends AbstractTest {

	public ChangeBillCycleMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/ChangeBillCycleMockTask!hn.com.tigo.josm.common.adapter.task.Task");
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

		final ChangeAcctBillCycleRequest request = new ChangeAcctBillCycleRequest();
		request.setAccount(account);
		request.setOldBillCycleType(AdapterTest.billCycleType);
		request.setNewBillCycleType("02");
		request.setEffectiveTime(effectMode);

		return super.marshall(request);
	}
	
}
