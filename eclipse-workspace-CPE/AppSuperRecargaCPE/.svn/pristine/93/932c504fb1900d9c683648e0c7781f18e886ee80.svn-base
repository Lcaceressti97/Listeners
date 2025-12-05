package hn.com.tigo.ne.test;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import hn.com.tigo.ne.bean.SuperRecargaCPEBean;
import hn.com.tigo.ne.common.nevents.SuperRecargaEvent;
import hn.com.tigo.ne.common.utils.AdittionalParams;

public class SuperRecargaCPEBeanTest {

	private SuperRecargaCPEBean superRecargaCPEBean = new SuperRecargaCPEBean();
	@Test
	public void test() {
		final SuperRecargaEvent superRecargaEvent = new SuperRecargaEvent();
		superRecargaEvent.setEventType("SUPERRECARGA_50");
		superRecargaEvent.setChannelId("15");
		superRecargaEvent.setOrderType("PURCHASE");
		superRecargaEvent.setProductId(600);
		superRecargaEvent.setSubscriberId("94300006");
		superRecargaEvent.setDate("Mar 13, 2018 4:22:34 PM");
		superRecargaEvent.setTransactionId("123");
		superRecargaEvent.setId("95218876");
		
		List<AdittionalParams> additionalsParams = new ArrayList<AdittionalParams>();
		AdittionalParams params = new AdittionalParams();
		params.setAttribute("ENTITLEMENT");
		params.setValue("PRE_LENDME_100MB");
		additionalsParams.add(params);
		
		AdittionalParams params2 = new AdittionalParams();
		params2.setAttribute("PRODUCTO");
		params2.setValue("1316");
		additionalsParams.add(params2);
		
		AdittionalParams params3 = new AdittionalParams();
		params3.setAttribute("transactionId");
		params3.setValue("e792270d-59cd-4339-a385-e481a30ce372");
		additionalsParams.add(params3);
		
		AdittionalParams params4 = new AdittionalParams();
		params4.setAttribute("EXTERNAL_TRANSACTION_ID");
		params4.setValue("e6aa72c1-2afd-4439-b3f6-aca6bc7f1d8e");
		additionalsParams.add(params4);
		
		AdittionalParams params5 = new AdittionalParams();
		params5.setAttribute("CI_EMISOR");
		params5.setValue("4e30");
		additionalsParams.add(params5);
		
		superRecargaEvent.setAdditionalsParams(additionalsParams);
		
		superRecargaCPEBean.onInsertEvent(superRecargaEvent);
	}
	
}
