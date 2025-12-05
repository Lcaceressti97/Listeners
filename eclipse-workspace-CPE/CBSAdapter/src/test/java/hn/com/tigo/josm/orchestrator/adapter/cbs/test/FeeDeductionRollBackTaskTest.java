package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class FeeDeductionRollBackTaskTest extends AbstractTest {

	public FeeDeductionRollBackTaskTest() throws Exception {
		super("java:global/CBSAdapter/FeeDeductionRollBackTask");
	}

	@Test
	public void testA() {
		try {
			task.executeTask(geTaskRequestType());
		} catch (AdapterException e) {
		
		}
	}
	
	public TaskRequestType geTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, AdapterTest.subscriber));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.DEDUCT_SERIAL_NO_PARAM, AdapterTest.deductionSerialNo));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.PAY_TYPE_PARAM, AdapterTest.paymentType));
		
		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
	}
}
