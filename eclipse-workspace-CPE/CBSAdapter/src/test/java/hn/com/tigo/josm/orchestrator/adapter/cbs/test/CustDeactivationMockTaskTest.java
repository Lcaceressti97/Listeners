package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.CustAccessCode;
import com.huawei.bme.cbsinterface.bcservices.CustDeactivationRequest;

import hn.com.tigo.josm.common.exceptions.AdapterException;

public class CustDeactivationMockTaskTest extends AbstractTest {

	public CustDeactivationMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/CustDeactivationMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	
	@Test
	public void test() throws JAXBException {
		try {
			task.executeTask(super.getTaskRequestType(this.generateRequest()));
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	private String generateRequest() throws JAXBException {
		final CustAccessCode custAccessCode = new CustAccessCode();
		custAccessCode.setCustomerKey("1234Test");

		final CustDeactivationRequest custDeactivationRequest = new CustDeactivationRequest();
		custDeactivationRequest.setCustAccessCode(custAccessCode);
		custDeactivationRequest.setOpType("2");
		return super.marshall(custDeactivationRequest);
	}

}

