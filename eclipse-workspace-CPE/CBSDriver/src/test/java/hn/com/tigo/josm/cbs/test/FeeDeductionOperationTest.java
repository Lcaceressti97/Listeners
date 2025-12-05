package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.math.BigInteger;
import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest.DeductInfo;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest.DeductObj;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest.DeductObj.AcctAccessCode;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.FeeDeductionOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * FeeDeductionOperationTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 12/04/2018 03:23:29 PM 2018
 */
public class FeeDeductionOperationTest extends AbstractTest {

	private String subscriber;

	/**
	 * Instantiates a new fee deduction operation test.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public FeeDeductionOperationTest() throws AdapterException {
		super();
	}

	/**
	 * DriverTest.
	 *
	 * @throws UnknownHostException
	 *             the unknown host exception
	 * @throws AdapterException
	 *             the adapter exception
	 */
	@Test
	public void test() throws UnknownHostException, AdapterException {
		this.subscriber = DriverTest.subscriber;
		final FeeDeductionOperation operation = new FeeDeductionOperation(this.generateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Test(expected = AdapterException.class)
	public void testFail() throws UnknownHostException, AdapterException {
		this.subscriber = null;
		final FeeDeductionOperation operation = new FeeDeductionOperation(this.generateRequest());
		driver.executeDriver(operation);
	}

	/**
	 * Generate request.
	 *
	 * @return the fee deduction request msg
	 * @throws UnknownHostException
	 *             the unknown host exception
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private FeeDeductionRequestMsg generateRequest() throws UnknownHostException, AdapterException {

		final AcctAccessCode acctAccessCode = new AcctAccessCode();
		acctAccessCode.setPrimaryIdentity(this.subscriber);

		final DeductObj deductObj = new DeductObj();
		deductObj.setAcctAccessCode(acctAccessCode);

		final DeductInfo deductInfo = new DeductInfo();
		deductInfo.setChargeCode(DriverTest.deductionChargeCode);
		deductInfo.setChargeAmt(DriverTest.deductionChargeAtm);
		deductInfo.setCurrencyID(BigInteger.valueOf(DriverTest.Currency));

		final FeeDeductionRequest feeDeductionRequest = new FeeDeductionRequest();
		feeDeductionRequest.setDeductSerialNo(DriverTest.deductionSerialNo);
		feeDeductionRequest.setDeductObj(deductObj);
		feeDeductionRequest.getDeductInfo().add(deductInfo);

		final FeeDeductionRequestMsg request = new FeeDeductionRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setFeeDeductionRequest(feeDeductionRequest);

		return request;
	}

}
