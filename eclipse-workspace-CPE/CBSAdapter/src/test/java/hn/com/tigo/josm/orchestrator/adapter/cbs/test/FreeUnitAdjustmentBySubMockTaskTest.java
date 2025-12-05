package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class FreeUnitAdjustmentBySubMockTaskTest extends AbstractTest {

	public FreeUnitAdjustmentBySubMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/FreeUnitAdjustmentBySubMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testA() {
		try {
			task.executeTask(geTaskRequestType());
		} catch (AdapterException e) {
			e.printStackTrace();
		}
	}

	public TaskRequestType geTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter()
				.add(getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, AdapterTest.subscriber));
		parameters.getParameter()
				.add(getParameterType(CbsAdapterConstants.ADJUSTMENT_SERIAL_PARAM, AdapterTest.adjustmentSerialNo));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.OPTYPE_PARAM, "1"));
		parameters.getParameter().add(
				getParameterType(CbsAdapterConstants.ADJUSTMENT_PROPERTY_PARAM, AdapterTest.adjustmentTypePropCode));
		parameters.getParameter()
				.add(getParameterType(CbsAdapterConstants.ADJUSTMENT_VALUE_PARAM, AdapterTest.adjustmentTypePropValue));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.UNIT_TYPE_PARAM, "C_PROMO_SEC"));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.ADJUSTMENT_TYPE_PARAM, AdapterTest.adjustmentType));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.AMOUNT_PARAM, "1"));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.EFFECTIVE_TIME_PARAM, AdapterTest.effectiveTime));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.EXPIRE_TIME_PARAM, AdapterTest.expireTime));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
	}
}
