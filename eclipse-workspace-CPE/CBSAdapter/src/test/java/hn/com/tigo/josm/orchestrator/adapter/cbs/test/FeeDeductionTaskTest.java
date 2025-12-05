/**
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.*;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class FeeDeductionTaskTest extends AbstractTest {

	public FeeDeductionTaskTest() throws Exception {
		super("java:global/CBSAdapter/FeeDeductionTask");
	}

	//@Test
	public void testA() {
		try {
			task.executeTask(geTaskRequestType(AdapterTest.subscriber, AdapterTest.deductionSerialNo,
					AdapterTest.deductionChargeCode, AdapterTest.deductionChargeAtm, AdapterTest.Currency, "PRUEBA"));
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	/**
	 * http://jirahn.tigo.com.hn/browse/CC-22
	 */
	@Test
	public void c22() {
		try {
			task.executeTask(geTaskRequestType("97799973", "jira_c20_junit", "C_FEE_DEDUCTION_CHARGE_CODE", "62", "1061", null));
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	public TaskRequestType geTaskRequestType(String subscriber, String deductionserialno, String deductionchargecode, String deductionchargeatm, String currency, String cRemarcks) {
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, subscriber));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.DEDUCT_SERIAL_NO_PARAM, deductionserialno));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.CHARGE_CODE_PARAM, deductionchargecode));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.CHARGE_AMT_PARAM, deductionchargeatm));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.CURRENCY_ID_PARAM, currency));
		if(cRemarcks != null)
			parameters.getParameter().add(getParameterType(CbsAdapterConstants.C_REMARCKS_PARAM, cRemarcks));
		
		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
	}
	
}
