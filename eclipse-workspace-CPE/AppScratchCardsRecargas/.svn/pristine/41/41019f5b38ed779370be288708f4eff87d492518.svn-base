package hn.com.tigo.ne.test;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import hn.com.tigo.ne.bean.ScratchCardsRecargasBean;
import hn.com.tigo.ne.common.nevents.CbsOcepEvent;
import hn.com.tigo.ne.common.nevents.ScratchCardsEvent;
import hn.com.tigo.ne.common.utils.AdittionalParams;
import hn.com.tigo.ne.common.utils.RechargeAmount;

public class ScratchCardsRecargasBeanTest {

	private ScratchCardsRecargasBean scratchCardsSRBean = new ScratchCardsRecargasBean();
	@Test
	public void test() {
		final CbsOcepEvent scratchCardsEvent = new CbsOcepEvent();
		scratchCardsEvent.setCoreBalance(0.0);
		scratchCardsEvent.setNotificationType("recharge");
		scratchCardsEvent.setPrimaryOfferingName("");
		scratchCardsEvent.setSubscriberNumber("94585275");
		
		AdittionalParams additionalsParams = new AdittionalParams();
		additionalsParams.setAttribute("RechargeAmount");
		additionalsParams.setValue("10000");		
		scratchCardsEvent.getAdditionalsParams().add(additionalsParams);
		AdittionalParams additionalsParams2 = new AdittionalParams();
		additionalsParams2.setAttribute("Recharge Type");
		additionalsParams2.setValue("0");		
		scratchCardsEvent.getAdditionalsParams().add(additionalsParams2);
		System.out.println(scratchCardsEvent);
		scratchCardsSRBean.onInsertEvent(scratchCardsEvent);
	}
	
}
