package hn.com.tigo.ne.cbs.test;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.Test;

import com.huawei.crm.bss.basetype.RequestHeader;
import com.huawei.oss.webservice.bss.services.CRMForBSSPortTypeImpl;
import com.huawei.oss.webservice.bss.services.TagTriggerRequest;
import com.huawei.oss.webservice.bss.services.TagTriggerRequest.TagTrigger;


public class TagTriggerTest {

	//private static final Log LOGGER = LogFactory.getFactory().getInstance(TagTriggerTest.class);

	@Test
	public void test() {
		
		final CRMForBSSPortTypeImpl CRMForBSSPortTypeImpl = new CRMForBSSPortTypeImpl();
		final TagTriggerRequest tagTriggerRequest = new TagTriggerRequest();
		final RequestHeader requestHeader = new RequestHeader();
		final TagTrigger tagTrigger = new TagTrigger();
		
		requestHeader.setVersion("1");
		requestHeader.setBEId("1");
		requestHeader.setTransactionId("1");
		requestHeader.setSessionId("1");
		requestHeader.setChannelId("1");
		requestHeader.setProcessTime("");
		requestHeader.setAccessUser("102");
		requestHeader.setAccessPwd("xyYSFeOUi5DagegPuCQmUQ==");
		requestHeader.setTimeType("1");
		
		tagTrigger.setContent("SubscriberPrimaryID = 94585275\r\n" + 
				"                     |RechargeAmount = 10000\r\n" + 
				"                     |subaccount_1_ID=701000000012791742\r\n" + 
				"                     |subaccount_1_value=4010000\r\n" + 
				"                     |subaccount_1_expiryDate=20361231180000\r\n" + 
				"                     |userdefinedstring1 = T4\r\n" + 
				"                     |Recharge Type = 0\r\n" + 
				"                     |userdefinedstring2 = UVC\r\n" + 
				"                     |VoucherBatchNumber = 180176\r\n" + 
				"                     |VoucherSerialNumber = 180176000000\r\n" + 
				"                     |eventname = recharge");
			
		tagTriggerRequest.setRequestHeader(requestHeader);
		tagTriggerRequest.setTagTrigger(tagTrigger);
		System.out.println(tagTriggerRequest.getTagTrigger().getContent());
		System.out.println(tagTriggerRequest);
		CRMForBSSPortTypeImpl.tagTrigger(tagTriggerRequest);
	}
}
