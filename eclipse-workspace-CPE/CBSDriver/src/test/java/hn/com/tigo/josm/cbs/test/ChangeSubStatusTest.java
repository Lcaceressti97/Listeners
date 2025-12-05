package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubStatusRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubStatusRequestMsg;

import hn.com.tigo.josm.cbs.driver.common.StatusOpType;
import hn.com.tigo.josm.cbs.driver.operations.ChangeSubStatusOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * ChangeSubStatusTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 12/04/2018 03:12:18 PM 2018
 */
public class ChangeSubStatusTest extends AbstractTest {

	private String subscriber;

	/**
	 * Instantiates a new change sub status test.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public ChangeSubStatusTest() throws AdapterException {
		super();
	}

	/**
	 * DriverTest change status test.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 * @throws UnknownHostException
	 *             the unknown host exception
	 */
	@Test
	public void test() throws AdapterException, UnknownHostException {
		this.subscriber = DriverTest.subscriber;
		final ChangeSubStatusOperation operation = new ChangeSubStatusOperation(this.generateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Test(expected = AdapterException.class)
	public void testFail() throws AdapterException, UnknownHostException {
		this.subscriber = null;
		final ChangeSubStatusOperation operation = new ChangeSubStatusOperation(this.generateRequest());
		driver.executeDriver(operation);

	}

	/**
	 * Generate request.
	 *
	 * @return the change sub status request msg
	 * @throws UnknownHostException
	 *             the unknown host exception
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private ChangeSubStatusRequestMsg generateRequest() throws UnknownHostException, AdapterException {

		final ChangeSubStatusRequestMsg request = new ChangeSubStatusRequestMsg();
		request.setRequestHeader(createRequestHeader());
		request.setChangeSubStatusRequest(this.createRequestChangeSubStatusTask(this.subscriber));

		return request;
	}

	/**
	 * Creates the request change sub status task.
	 *
	 * @param subscriberKey
	 *            the subscriber key
	 * @return the change sub status request
	 */
	private ChangeSubStatusRequest createRequestChangeSubStatusTask(String subscriberKey) {

		final ChangeSubStatusRequest req = new ChangeSubStatusRequest();
		final SubAccessCode subAccesCode = new SubAccessCode();
		subAccesCode.setSubscriberKey(subscriberKey);
		req.setSubAccessCode(subAccesCode);
		req.setOpType(StatusOpType.CUSTOMERBYPASSREVOCATION.getValue());
		req.setNewStatus(DriverTest.status);
		req.setOldStatus(DriverTest.status);

		return req;
	}

}
