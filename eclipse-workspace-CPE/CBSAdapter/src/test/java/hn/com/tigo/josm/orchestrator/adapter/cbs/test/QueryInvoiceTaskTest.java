package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import org.junit.Assert;
import org.junit.Test;

import hn.com.tigo.josm.cbs.driver.common.PaymentType;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class QueryInvoiceTaskTest extends AbstractTest {

	public QueryInvoiceTaskTest() throws Exception {
		super("java:global/CBSAdapter/QueryInvoiceTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testQueryInvoiceTask() throws AdapterException {
		try {
		final TaskResponseType response = task.executeTask(createRequestQueryInvoiceTask(AdapterTest.acctKey));
		Assert.assertEquals(0, response.getResponseCode());
		}catch (AdapterException e) {
			
		}
	}

	/**
	 * Creates the request query invoice task.
	 *
	 * @param acctKey
	 *            the subscriber key
	 * @return the task request type
	 */
	protected TaskRequestType createRequestQueryInvoiceTask(String acctKey) {
		final TaskRequestType req = new TaskRequestType();
		req.setTransactionId(transactionId);
		
		final ParameterArray parr = new ParameterArray();
		parr.getParameter().add(getParameterType(CbsAdapterConstants.ACCOUNT_KEY_PARAM, acctKey));
		parr.getParameter().add(getParameterType(CbsAdapterConstants.PAY_TYPE_PARAM, PaymentType.POSTPAID.getValue()));
		parr.getParameter().add(getParameterType(CbsAdapterConstants.START_TIME, "20170101000000"));
		parr.getParameter().add(getParameterType(CbsAdapterConstants.END_TIME, "20180430150000"));
		req.setParameters(parr);
		return req;
	}

}
