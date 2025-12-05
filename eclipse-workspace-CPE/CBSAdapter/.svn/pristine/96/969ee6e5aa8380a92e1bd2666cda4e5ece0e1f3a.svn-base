package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class QueryCustomerInfoBySusbKeyMockTaskTest extends AbstractTest {

	public QueryCustomerInfoBySusbKeyMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/QueryCustomerInfoBySusbKeyMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testA() throws AdapterException {

		task.executeTask(geTaskRequestType());

	}

	public TaskRequestType geTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter()
				.add(getParameterType(CbsAdapterConstants.SUBSCRIBER_KEY_PARAM, AdapterTest.subscriber));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
	}
}
