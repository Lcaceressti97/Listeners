package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class QueryAdjustLogMockTaskTest extends AbstractTest {

	public QueryAdjustLogMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/QueryAdjustLogMockTask!hn.com.tigo.josm.common.adapter.task.Task");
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
		parameters.getParameter()
				.add(getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, AdapterTest.subscriber));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.TOTAL_NUM, "2"));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.FETCH_NUM, "2"));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.START_TIME, "20170101000000"));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.END_TIME, "20181231000000"));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
	}
}
