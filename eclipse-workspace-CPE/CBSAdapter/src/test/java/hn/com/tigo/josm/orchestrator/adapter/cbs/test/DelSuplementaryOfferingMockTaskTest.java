package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class DelSuplementaryOfferingMockTaskTest extends AbstractTest {

	public DelSuplementaryOfferingMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/DelSuplementaryOfferingMockTask!hn.com.tigo.josm.common.adapter.task.Task");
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
		final ParameterType subprimaryIdentity = getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, "96203788");
		parameters.getParameter().add(subprimaryIdentity);
		final ParameterType offeringId = getParameterType(CbsAdapterConstants.OFFERING_ID_PARAM, "1895687233");
		parameters.getParameter().add(offeringId);
		final ParameterType purchaseSeq = getParameterType(CbsAdapterConstants.PURCHASE_SEQ_PARAM, "TEST_QA_03");
		parameters.getParameter().add(purchaseSeq);
		
		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
	}
}
