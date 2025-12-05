package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import org.junit.Test;

import hn.com.tigo.josm.cbs.driver.common.BalanceType;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class GetBalanceBySubIdentityMockTaskTest extends AbstractTest {

	public GetBalanceBySubIdentityMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/GetBalanceBySubIdentityMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void test() throws AdapterException {

		final TaskResponseType response = task.executeTask(this.generateRequest());
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());

	}

	private TaskRequestType generateRequest() {
		final TaskRequestType taskType = new TaskRequestType();
		taskType.setTransactionId(transactionId);

		final ParameterArray parameterArray = new ParameterArray();
		ParameterType parameterType = getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				AdapterTest.subscriber);
		parameterArray.getParameter().add(parameterType);

		parameterType = getParameterType(CbsAdapterConstants.BALANCE_TYPE_PARAM, BalanceType.PREPAID_MAIN.getValue());
		parameterArray.getParameter().add(parameterType);

		taskType.setParameters(parameterArray);

		return taskType;
	}
}
