package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.SubDeactivationRequest;
import com.huawei.bme.cbsinterface.bcservices.SubDeactivationRequestMsg;

import hn.com.tigo.josm.cbs.driver.common.SubAccessCodeOpType;
import hn.com.tigo.josm.cbs.driver.operations.SubDeactivationOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * SubDeactivationTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 11/04/2018 08:32:57 AM 2018
 */
public class SubDeactivationTest extends AbstractTest {

	private String subscriber = "";

	/**
	 * Instantiates a new sub deactivation test.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public SubDeactivationTest() throws AdapterException {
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
		final SubDeactivationRequestMsg request = new SubDeactivationRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setSubDeactivationRequest(this.createRequest(SubAccessCodeOpType.PREDEACTIVATION.getValue()));

		final SubDeactivationOperation operation = new SubDeactivationOperation(request);

		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);

	}

	/**
	 * DriverTest.
	 *
	 * @throws UnknownHostException
	 *             the unknown host exception
	 * @throws AdapterException
	 *             the adapter exception
	 */
	@Test(expected = AdapterException.class)
	public void testFail() throws UnknownHostException, AdapterException {
		final SubDeactivationRequestMsg request = new SubDeactivationRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setSubDeactivationRequest(this.createRequest(SubAccessCodeOpType.PREDEACTIVATION.getValue()));

		final SubDeactivationOperation operation = new SubDeactivationOperation(request);
		driver.executeDriver(operation);

	}
	
	/**
	 * Creates the request.
	 *
	 * @return the sub deactivation request
	 */
	private SubDeactivationRequest createRequest(final String optType) {
		final SubDeactivationRequest value = new SubDeactivationRequest();
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(this.subscriber);
		value.setSubAccessCode(subAccessCode);
		value.setOpType(optType);
		return value;
	}

}
