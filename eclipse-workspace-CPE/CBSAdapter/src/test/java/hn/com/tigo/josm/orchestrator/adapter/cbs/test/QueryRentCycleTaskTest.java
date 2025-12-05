package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class QueryRentCycleTaskTest extends AbstractTest {

	public QueryRentCycleTaskTest() throws Exception {
		super("java:global/CBSAdapter/QueryRentCycleTask");
	}

	@Test
	public void testQueryUnbilledAmountTask() throws AdapterException {
		
		try {
			final TaskResponseType response = task.executeTask(this.generateRequest());
			System.out.println(response.getResponseCode());
			System.out.println(response.getResponseDescription());
		} catch (AdapterException e) {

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
