package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.math.BigInteger;
import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.POfferingInst;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest.PaymentModeChange;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest.PaymentModeChange.PrimaryOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest.PaymentModeChange.SubDFTAccount;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest.PaymentModeChange.SubDFTAccount.NewDFTAcct;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest.PaymentModeChange.SubDFTAccount.OldDFTAcct;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest.SupplementaryOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest.SupplementaryOffering.DelOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.ChangeSubPaymentModeOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeSubPaymentModeOperationTest extends AbstractTest {

	public ChangeSubPaymentModeOperationTest() throws AdapterException {
		super();

	}

	@Test
	public void test() throws UnknownHostException, AdapterException {
		generateMessageSeq();
		try {
			final ChangeSubPaymentModeOperation operation = new ChangeSubPaymentModeOperation(this.generateRequest());
			final TaskResponseType response = driver.executeDriver(operation);
			assertEquals(response.getResponseCode(), 0);
		} catch (AdapterException e) {

		}
	}

	private ChangeSubPaymentModeRequestMsg generateRequest() throws UnknownHostException, AdapterException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity("94517536");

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
		oldDFTAcct.setPostPaidAcctKey("6006198475");

		final NewDFTAcct newDFTAcct = new NewDFTAcct();
		newDFTAcct.setPostPaidAcctKey("6006198476");
		newDFTAcct.setDFTAcctKey("6006198476");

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
		OfferingKeyDel.setOfferingID((BigInteger.valueOf(1705877173)));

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

		final ChangeSubPaymentModeRequestMsg request = new ChangeSubPaymentModeRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setChangeSubPaymentModeRequest(changeSubPaymentModeRequest);

		return request;
	}
}
