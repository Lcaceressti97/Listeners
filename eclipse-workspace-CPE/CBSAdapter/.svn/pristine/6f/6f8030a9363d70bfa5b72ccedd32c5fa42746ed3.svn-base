package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import org.junit.Test;

import hn.com.tigo.josm.cbs.driver.common.PaymentType;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class QueryUnbilledAmountMockTaskTest extends AbstractTest {

	public QueryUnbilledAmountMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/QueryUnbilledAmountMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testQueryUnbilledAmountTask() throws AdapterException {
		final TaskResponseType response = task.executeTask(this.generateRequest());
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
	}

	private TaskRequestType generateRequest() {
		final TaskRequestType taskType = new TaskRequestType();
		taskType.setTransactionId(transactionId);

		final ParameterArray parameterArray = new ParameterArray();
		ParameterType parameterType = getParameterType(CbsAdapterConstants.ACCOUNT_KEY_PARAM,
				"acctpos2018testkey94505541");
		parameterArray.getParameter().add(parameterType);

		parameterType = getParameterType(CbsAdapterConstants.PAY_TYPE_PARAM, PaymentType.HIBRATE.getValue());
		parameterArray.getParameter().add(parameterType);

		taskType.setParameters(parameterArray);

		return taskType;
	}
}
