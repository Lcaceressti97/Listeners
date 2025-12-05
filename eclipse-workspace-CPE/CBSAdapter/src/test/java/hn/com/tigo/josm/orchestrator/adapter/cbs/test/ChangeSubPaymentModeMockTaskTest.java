package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import java.math.BigInteger;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.POfferingInst;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest.PaymentModeChange;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest.SupplementaryOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest.PaymentModeChange.PrimaryOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest.PaymentModeChange.SubDFTAccount;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest.PaymentModeChange.SubDFTAccount.NewDFTAcct;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest.PaymentModeChange.SubDFTAccount.OldDFTAcct;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest.SupplementaryOffering.DelOffering;

import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeSubPaymentModeMockTaskTest extends AbstractTest{

	public ChangeSubPaymentModeMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/ChangeSubPaymentModeMockTask!hn.com.tigo.josm.common.adapter.task.Task");
		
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

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity("94517538");

		final OfferingKey offeringKeyOld = new OfferingKey();
		offeringKeyOld.setOfferingID(BigInteger.valueOf(1586474054));

		final OfferingKey offeringKeyNew = new OfferingKey();
		offeringKeyNew.setOfferingID(BigInteger.valueOf(585284547));
		offeringKeyNew.setPurchaseSeq("1_POS_CB");

		final POfferingInst pOfferingInst = new POfferingInst();
		pOfferingInst.setOfferingKey(offeringKeyNew);
		pOfferingInst.setBundledFlag("S");
		pOfferingInst.setOfferingClass("I");
		pOfferingInst.setStatus("2");

		final OldDFTAcct oldDFTAcct = new OldDFTAcct();
		oldDFTAcct.setPostPaidAcctKey("6006198766");

		final NewDFTAcct newDFTAcct = new NewDFTAcct();
		newDFTAcct.setPostPaidAcctKey("6006198775");
		newDFTAcct.setDFTAcctKey("6006198775");

		final PrimaryOffering primaryOffering = new PrimaryOffering();
		primaryOffering.setOldPrimaryOffering(offeringKeyOld);
		primaryOffering.setNewPrimaryOffering(pOfferingInst);
		primaryOffering.setNewBrand("1066632215");

		final SubDFTAccount subDFTAccount = new SubDFTAccount();
		subDFTAccount.setOldDFTAcct(oldDFTAcct);
		subDFTAccount.setNewDFTAcct(newDFTAcct);

		final EffectMode effectMode = new EffectMode();
		effectMode.setMode("I");

		final OfferingKey OfferingKeyDel = new OfferingKey();
		OfferingKeyDel.setOfferingID((BigInteger.valueOf(105877297)));

		final DelOffering delOffering = new DelOffering();
		delOffering.setOfferingKey(OfferingKeyDel);

		final PaymentModeChange paymentModeChange = new PaymentModeChange();
		paymentModeChange.setPrimaryOffering(primaryOffering);
		paymentModeChange.setSubDFTAccount(subDFTAccount);
		paymentModeChange.setEffectiveTime(effectMode);

		final SupplementaryOffering supplementaryOffering = new SupplementaryOffering();
		supplementaryOffering.getDelOffering().add(delOffering);

		final ChangeSubPaymentModeRequest changeSubPaymentModeRequest = new ChangeSubPaymentModeRequest();
		changeSubPaymentModeRequest.setSubAccessCode(subAccessCode);
		changeSubPaymentModeRequest.setOpType("6");
		changeSubPaymentModeRequest.setPaymentModeChange(paymentModeChange);
		changeSubPaymentModeRequest.setSupplementaryOffering(supplementaryOffering);

		return super.marshall(changeSubPaymentModeRequest);
	}
}
