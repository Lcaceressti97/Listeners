package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import java.math.BigInteger;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.huawei.bme.cbsinterface.bccommon.SimpleProperty;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest;
import com.huawei.bme.cbsinterface.bcservices.QueryPaymentRelationRequest;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest.DeductInfo;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest.DeductObj;
import com.huawei.bme.cbsinterface.bcservices.QueryPaymentRelationRequest.PaymentObj;

import hn.com.tigo.josm.common.exceptions.AdapterException;

public class QueryPaymentRelationTaskTest extends AbstractTest{

	public QueryPaymentRelationTaskTest() throws Exception {
		super("java:global/CBSAdapter/QueryPaymentRelationTask!hn.com.tigo.josm.common.adapter.task.Task");
		
	}

	@Test
	public void test() throws JAXBException, JsonProcessingException {
		try {
			task.executeTask(super.getTaskRequestType(this.generateRequest()));
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
   private String generateRequest() throws JAXBException, JsonProcessingException {
		

		SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity("97799973");
		PaymentObj paymentObj = new PaymentObj();
		paymentObj.setSubAccessCode(subAccessCode);
		
		QueryPaymentRelationRequest queryPaymentRelationRequest = new QueryPaymentRelationRequest();
		queryPaymentRelationRequest.setPaymentObj(paymentObj);
      
		return super.marshall(queryPaymentRelationRequest);
	}
}
