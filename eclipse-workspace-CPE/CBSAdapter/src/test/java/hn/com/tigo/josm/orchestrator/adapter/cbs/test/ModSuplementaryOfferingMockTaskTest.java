package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import org.junit.Test;

import hn.com.tigo.josm.cbs.driver.common.OfferingExpireMode;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class ModSuplementaryOfferingMockTaskTest extends AbstractTest {

	public ModSuplementaryOfferingMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/ModSuplementaryOfferingMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testA() throws AdapterException {

		task.executeTask(geTaskRequestType());

	}

	public TaskRequestType geTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter()
				.add(getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, AdapterTest.subscriber));
		parameters.getParameter()
				.add(getParameterType(CbsAdapterConstants.OFFERING_ID_PARAM, AdapterTest.suplementaryOfferingId));
		parameters.getParameter()
				.add(getParameterType(CbsAdapterConstants.PURCHASE_SEQ_PARAM, AdapterTest.offeringPurchase));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.NEW_EXPIRATION_MODE_PARAM,
				OfferingExpireMode.SPECIFIED_DATE.getValue()));
		parameters.getParameter()
				.add(getParameterType(CbsAdapterConstants.NEW_EXPIRATION_TIME_PARAM, AdapterTest.expireTime));		

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
	}
}
