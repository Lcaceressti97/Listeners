package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.josm.cbs.driver.common.BalanceType;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class GetBalanceBySubIdentityTaskTest extends AbstractTest {

	public GetBalanceBySubIdentityTaskTest() throws Exception {
		super("java:global/CBSAdapter/GetBalanceBySubIdentityTask");
	}

	@Test
	public void test() throws AdapterException {
		final TaskResponseType response = task.executeTask(this.generateRequest(AdapterTest.subscriber, BalanceType.PREPAID_MAIN.getValue()));
		assertEquals(0, response.getResponseCode());
	}
	
	/**
	 * http://jirahn.tigo.com.hn/browse/CC-10
	 * @throws AdapterException
	 */
	@Test
	public void c10() {
		try {
			task.executeTask(this.generateRequest("97799973", "C_INS_ACCOUNT_191"));
		} catch (AdapterException e) {
		
		}
	}

	private TaskRequestType generateRequest(final String subscriber, final String balanceType) {
		final TaskRequestType taskType = new TaskRequestType();
		taskType.setTransactionId(transactionId);

		final ParameterArray parameterArray = new ParameterArray();
		ParameterType parameterType = getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, subscriber);
		parameterArray.getParameter().add(parameterType);
		parameterType = getParameterType(CbsAdapterConstants.BALANCE_TYPE_PARAM, balanceType);
		parameterArray.getParameter().add(parameterType);

		taskType.setParameters(parameterArray);

		return taskType;
	}

}
