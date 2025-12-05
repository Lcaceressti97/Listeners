package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class FreeUnitAdjustmentBySubTaskTest extends AbstractTest {

	public FreeUnitAdjustmentBySubTaskTest() throws Exception {
		super("java:global/CBSAdapter/FreeUnitAdjustmentBySubTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	//@Test
	public void testA() {
		try {
			task.executeTask(geTaskRequestType(AdapterTest.subscriber, AdapterTest.adjustmentSerialNo, "1",
					AdapterTest.adjustmentTypePropCode, AdapterTest.adjustmentTypePropValue, "C_PROMO_SEC",
					AdapterTest.adjustmentType, "1", AdapterTest.effectiveTime, AdapterTest.expireTime));
		} catch (AdapterException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * http://jirahn.tigo.com.hn/browse/CC-20
	 * @throws AdapterException 
	 */
	@Test
	public void c20() throws AdapterException {
		
		try {
			TaskResponseType response = task.executeTask(geTaskRequestType("97799973", "20151910", "1", "C_ADJUST_TYPE",
					"ADJ", "C_PROMO_SEC", "1", "27", "20181019114500", "20201019114500"));
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {

		}
	}

	public TaskRequestType geTaskRequestType(final String subscriber, final String adjustmentSerialNo, final String opType,
			final String adjustmentTypePropCode, final String adjustmentTypePropValue, final String unitType, final String adjustmentType,
			final String amount, final String effectiveTime, final String expireTime) {
		
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, subscriber));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.ADJUSTMENT_SERIAL_PARAM, adjustmentSerialNo));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.OPTYPE_PARAM, opType));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.ADJUSTMENT_PROPERTY_PARAM, adjustmentTypePropCode));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.ADJUSTMENT_VALUE_PARAM, adjustmentTypePropValue));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.UNIT_TYPE_PARAM, unitType));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.ADJUSTMENT_TYPE_PARAM, adjustmentType));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.AMOUNT_PARAM, amount));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.EFFECTIVE_TIME_PARAM, effectiveTime));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.EXPIRE_TIME_PARAM, expireTime));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
	}
}
