package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.math.BigInteger;
import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.arservices.AdjustmentRequest;
import com.huawei.bme.cbsinterface.arservices.AdjustmentRequest.AdjustmentObj;
import com.huawei.bme.cbsinterface.arservices.AdjustmentRequestMsg;
import com.huawei.cbs.ar.wsservice.arcommon.BalanceAdjustment;
import com.huawei.cbs.ar.wsservice.arcommon.SimpleProperty;
import com.huawei.cbs.ar.wsservice.arcommon.SubAccessCode;

import hn.com.tigo.josm.cbs.driver.operations.AdjustmentOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * BalanceAdjustmentOperationTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 12/04/2018 01:55:06 PM 2018
 */
public class BalanceAdjustmentOperationTest extends AbstractTest {

	private String subscriber;

	/**
	 * Instantiates a new balance adjustment operation test.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public BalanceAdjustmentOperationTest() throws AdapterException {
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
		final AdjustmentOperation operation = new AdjustmentOperation(this.generateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Test(expected = AdapterException.class)
	public void testFail() throws UnknownHostException, AdapterException {
		this.subscriber = null;
		final AdjustmentOperation operation = new AdjustmentOperation(this.generateRequest());
		driver.executeDriver(operation);
	}

	/**
	 * Generate request.
	 *
	 * @return the adjustment request msg
	 * @throws UnknownHostException
	 *             the unknown host exception
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private AdjustmentRequestMsg generateRequest() throws UnknownHostException, AdapterException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(this.subscriber);

		final AdjustmentObj adjustmentObj = new AdjustmentObj();
		adjustmentObj.setSubAccessCode(subAccessCode);

		final BalanceAdjustment balanceAdjustment = new BalanceAdjustment();
		balanceAdjustment.setBalanceType(DriverTest.balanceType);
		balanceAdjustment.setAdjustmentType(DriverTest.adjustmentType);
		balanceAdjustment.setCurrencyID(BigInteger.valueOf(DriverTest.Currency));
		balanceAdjustment.setAdjustmentAmt(DriverTest.adjustmentAmt);
		balanceAdjustment.setExpireTime(DriverTest.expireTime);
		balanceAdjustment.setEffectiveTime(DriverTest.effectiveTime);

		final SimpleProperty property = new SimpleProperty();
		property.setCode(DriverTest.adjustmentTypePropCode);
		property.setValue(DriverTest.adjustmentTypePropValue);

		final AdjustmentRequest adjustmentRequest = new AdjustmentRequest();
		adjustmentRequest.setOpType("1");
		adjustmentRequest.setAdjustmentSerialNo(DriverTest.adjustmentSerialNo);
		adjustmentRequest.setAdjustmentObj(adjustmentObj);
		adjustmentRequest.getAdjustmentInfo().add(balanceAdjustment);
		adjustmentRequest.getAdditionalProperty().add(property);

		final AdjustmentRequestMsg request = new AdjustmentRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setAdjustmentRequest(adjustmentRequest);

		return request;
	}

}
