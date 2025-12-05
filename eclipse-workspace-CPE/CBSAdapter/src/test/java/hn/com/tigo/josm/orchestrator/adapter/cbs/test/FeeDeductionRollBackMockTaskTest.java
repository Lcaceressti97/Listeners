package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class FeeDeductionRollBackMockTaskTest extends AbstractTest {

	public FeeDeductionRollBackMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/FeeDeductionRollBackMockTask!hn.com.tigo.josm.common.adapter.task.Task");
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
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, AdapterTest.subscriber));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.DEDUCT_SERIAL_NO_PARAM, AdapterTest.deductionSerialNo));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.PAY_TYPE_PARAM, AdapterTest.paymentType));
		
		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
	}
}
