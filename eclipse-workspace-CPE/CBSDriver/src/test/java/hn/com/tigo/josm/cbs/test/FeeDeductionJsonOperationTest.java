package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.math.BigInteger;
import java.net.UnknownHostException;

import org.junit.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.huawei.bme.cbsinterface.bccommon.SimpleProperty;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest.DeductInfo;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest.DeductObj;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.FeeDeductionJsonOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * FeeDeductionJsonOperationTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 22/10/2018 05:06:38 PM 2018
 */
public class FeeDeductionJsonOperationTest extends AbstractTest {

	/**
	 * Instantiates a new fee deduction json operation test.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public FeeDeductionJsonOperationTest() throws AdapterException {
		super();

	}

	/**
	 * Test.
	 *
	 * @throws UnknownHostException
	 *             the unknown host exception
	 * @throws AdapterException
	 *             the adapter exception
	 * @throws JsonProcessingException
	 *             the json processing exception
	 */
	@Test
	public void test() throws UnknownHostException, AdapterException, JsonProcessingException {
		generateMessageSeq();
		final FeeDeductionJsonOperation operation = new FeeDeductionJsonOperation(this.generateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	/**
	 * Generate request.
	 *
	 * @return the fee deduction request msg
	 * @throws UnknownHostException
	 *             the unknown host exception
	 * @throws AdapterException
	 *             the adapter exception
	 * @throws JsonProcessingException
	 *             the json processing exception
	 */
	private FeeDeductionRequestMsg generateRequest()
			throws UnknownHostException, AdapterException, JsonProcessingException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity("97549352");

		final DeductObj deductObj = new DeductObj();
		deductObj.setSubAccessCode(subAccessCode);

		final DeductInfo deductInfo = new DeductInfo();
		deductInfo.setChargeCode("C_Cargo_por_Seguro_Celular");
		deductInfo.setChargeAmt(1500000);
		deductInfo.setCurrencyID(BigInteger.valueOf(1153));

		final SimpleProperty simpleProperty = new SimpleProperty();
		simpleProperty.setCode("C_REMARKS");
		simpleProperty.setValue("123_pruebas");

		final SimpleProperty simpleProperty2 = new SimpleProperty();
		simpleProperty2.setCode("C_DEDUCT_MODE");
		simpleProperty2.setValue("POS_ONLY");

		final FeeDeductionRequest feeDeductionRequest = new FeeDeductionRequest();
		feeDeductionRequest.setDeductSerialNo("123_manual_remark_1");
		feeDeductionRequest.setDeductObj(deductObj);
		feeDeductionRequest.getDeductInfo().add(deductInfo);
		feeDeductionRequest.getAdditionalProperty().add(simpleProperty);
		feeDeductionRequest.getAdditionalProperty().add(simpleProperty2);

		final FeeDeductionRequestMsg request = new FeeDeductionRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setFeeDeductionRequest(feeDeductionRequest);

		return request;

	}

}
