package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class GetFreeUnitsByOfferingMockTaskTest extends AbstractTest {

	public GetFreeUnitsByOfferingMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/GetFreeUnitsByOfferingMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void test() throws AdapterException {
		try {
			task.executeTask(this.generateRequest());
		} catch (AdapterException e) {
			assertEquals(e.getMessage(), CbsDriverConstants.ERROR_MESSAGE_NO_DATA_FOUNT);
		}
	}

	private TaskRequestType generateRequest() {
		final TaskRequestType taskType = new TaskRequestType();
		taskType.setTransactionId(transactionId);

		final ParameterArray parameterArray = new ParameterArray();
		ParameterType parameterType = getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				AdapterTest.subscriber);
		parameterArray.getParameter().add(parameterType);

		parameterType = getParameterType(CbsAdapterConstants.OFFERING_ID_PARAM, AdapterTest.suplementaryOfferingId);
		parameterArray.getParameter().add(parameterType);

		parameterType = getParameterType(CbsAdapterConstants.PURCHASE_SEQ_PARAM, AdapterTest.offeringPurchase);
		parameterArray.getParameter().add(parameterType);

		taskType.setParameters(parameterArray);

		return taskType;
	}
}
