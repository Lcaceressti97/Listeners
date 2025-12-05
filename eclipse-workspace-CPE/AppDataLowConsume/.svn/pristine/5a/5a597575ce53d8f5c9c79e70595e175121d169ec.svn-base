package hn.com.tigo.ne.test;

import org.junit.Test;

import hn.com.tigo.ne.bean.DataLowConsumeBean;
import hn.com.tigo.ne.common.nevents.CbsOcepEvent;
import hn.com.tigo.ne.common.utils.AdittionalParams;

public class DataLowConsumeBeanTest {

	private DataLowConsumeBean dataLowConsumeBean = new DataLowConsumeBean();
	@Test
	public void test() {
		final CbsOcepEvent scratchCardsEvent = new CbsOcepEvent();
		scratchCardsEvent.setCoreBalance(0.0);
		scratchCardsEvent.setNotificationType("Low balance 0");
		scratchCardsEvent.setPrimaryOfferingName("");
		scratchCardsEvent.setSubscriberNumber("98010802");
		
		AdittionalParams additionalsParams = new AdittionalParams();
		additionalsParams.setAttribute("RechargeAmount");
		additionalsParams.setValue("10000");		
		scratchCardsEvent.getAdditionalsParams().add(additionalsParams);
		AdittionalParams additionalsParams2 = new AdittionalParams();
		additionalsParams2.setAttribute("Recharge Type");
		additionalsParams2.setValue("0");		
		scratchCardsEvent.getAdditionalsParams().add(additionalsParams2);
		System.out.println(scratchCardsEvent);
		dataLowConsumeBean.onInsertEvent(scratchCardsEvent);
	}
	
}
