package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class BalanceAdjustmentBySubMockTaskTest extends AbstractTest {

	public BalanceAdjustmentBySubMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/BalanceAdjustmentBySubMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testA() {
		try {
			task.executeTask(geTaskRequestType());
		} catch (AdapterException e) {
			fail();
		}
	}
	
	public TaskRequestType geTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		final ParameterType subprimaryIdentity = getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, AdapterTest.subscriber);
		parameters.getParameter().add(subprimaryIdentity);
		final ParameterType adjustmentSerial = getParameterType(CbsAdapterConstants.ADJUSTMENT_SERIAL_PARAM, AdapterTest.adjustmentSerialNo);
		parameters.getParameter().add(adjustmentSerial);
		final ParameterType optype = getParameterType(CbsAdapterConstants.OPTYPE_PARAM, "1");
		parameters.getParameter().add(optype);
		final ParameterType balance = getParameterType(CbsAdapterConstants.BALANCE_PARAM, AdapterTest.balanceType);
		parameters.getParameter().add(balance);
		final ParameterType currency = getParameterType(CbsAdapterConstants.CURRENCY_PARAM, AdapterTest.Currency);
		parameters.getParameter().add(currency);
		final ParameterType adjustmentType = getParameterType(CbsAdapterConstants.ADJUSTMENT_TYPE_PARAM, AdapterTest.adjustmentType);
		parameters.getParameter().add(adjustmentType);
		final ParameterType amount = getParameterType(CbsAdapterConstants.AMOUNT_PARAM, "100.00");
		parameters.getParameter().add(amount);
		final ParameterType expireTime = getParameterType(CbsAdapterConstants.EXPIRE_TIME_PARAM, AdapterTest.expireTime);
		parameters.getParameter().add(expireTime);
		final ParameterType effectiveTime = getParameterType(CbsAdapterConstants.EFFECTIVE_TIME_PARAM, AdapterTest.effectiveTime);
		parameters.getParameter().add(effectiveTime);		
		parameters.getParameter().add(getParameterType("AP_C_ADJUST_TYPE", AdapterTest.adjustmentTypePropCode));
		parameters.getParameter().add(getParameterType("AP_2", AdapterTest.adjustmentTypePropValue));
		
		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
	}
}
