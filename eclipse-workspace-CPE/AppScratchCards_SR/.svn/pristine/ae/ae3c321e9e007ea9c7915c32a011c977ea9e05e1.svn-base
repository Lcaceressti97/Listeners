package hn.com.tigo.ne.test;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import hn.com.tigo.ne.bean.ScratchCardsSRBean;
import hn.com.tigo.ne.common.nevents.ScratchCardsEvent;
import hn.com.tigo.ne.common.utils.RechargeAmount;

public class ScratchCardsSRBeanTest {

	private ScratchCardsSRBean scratchCardsSRBean = new ScratchCardsSRBean();
	@Test
	public void test() {
		final ScratchCardsEvent scratchCardsEvent = new ScratchCardsEvent();
		scratchCardsEvent.setEventType("SUPERRECARGA_25");
		scratchCardsEvent.setChannelId("4");
		scratchCardsEvent.setOrderType("ACTIVATE");
		scratchCardsEvent.setProductId(9001207);
		scratchCardsEvent.setSubscriberId("95666510");
		scratchCardsEvent.setDate("20361231180000");
		scratchCardsEvent.setTransactionId("12135");
		
		List<RechargeAmount> additionalsParams = new ArrayList<RechargeAmount>();
		RechargeAmount rechargeAmount = new RechargeAmount();
		rechargeAmount.setRechargeAmount("10000");
		additionalsParams.add(rechargeAmount);
		scratchCardsEvent.setAdditionalsParams(additionalsParams);
		
		scratchCardsSRBean.onInsertEvent(scratchCardsEvent);
	}
	
}
