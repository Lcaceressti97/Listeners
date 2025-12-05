package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class QueryFreeUnitTaskTest extends AbstractTest {

	public QueryFreeUnitTaskTest() throws Exception {
		super("java:global/CBSAdapter/QueryFreeUnitTask");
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

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
	}

}
