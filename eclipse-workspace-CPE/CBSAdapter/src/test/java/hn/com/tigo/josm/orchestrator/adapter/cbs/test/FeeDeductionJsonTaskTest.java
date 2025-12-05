package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import java.math.BigInteger;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.huawei.bme.cbsinterface.bccommon.SimpleProperty;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest.DeductInfo;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest.DeductObj;

import hn.com.tigo.josm.common.exceptions.AdapterException;

public class FeeDeductionJsonTaskTest extends AbstractTest {

	public FeeDeductionJsonTaskTest() throws Exception {
		super("java:global/CBSAdapter/FeeDeductionJsonTask!hn.com.tigo.josm.common.adapter.task.Task");
		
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
		
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity("66160026");

		final DeductObj deductObj = new DeductObj();
		deductObj.setSubAccessCode(subAccessCode);

		final DeductInfo deductInfo = new DeductInfo();
		deductInfo.setChargeCode("C_Cargo_por_Seguro_Celular");
		deductInfo.setChargeAmt((long)(10.02));
		deductInfo.setCurrencyID(BigInteger.valueOf(1153));

		final SimpleProperty simpleProperty = new SimpleProperty();
		simpleProperty.setCode("C_REMARKS");
		simpleProperty.setValue("QA_pruebas");

		final SimpleProperty simpleProperty2 = new SimpleProperty();
		simpleProperty2.setCode("C_DEDUCT_MODE");
		simpleProperty2.setValue("POS_ONLY");

		final FeeDeductionRequest feeDeductionRequest = new FeeDeductionRequest();
		feeDeductionRequest.setDeductSerialNo("123_manual_remark_1");
		feeDeductionRequest.setDeductObj(deductObj);
		feeDeductionRequest.getDeductInfo().add(deductInfo);
		feeDeductionRequest.getAdditionalProperty().add(simpleProperty);
		feeDeductionRequest.getAdditionalProperty().add(simpleProperty2);

      
		return super.marshall(feeDeductionRequest);
	}
}
