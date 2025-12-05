package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class GetOfferingsBySubscriberMockTaskTest extends AbstractTest {

	public GetOfferingsBySubscriberMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/GetOfferingsBySubscriberMockTask!hn.com.tigo.josm.common.adapter.task.Task");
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

		parameterType = getParameterType(CbsAdapterConstants.OFFERING_ID_PARAM, AdapterTest.offeringID);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.PURCHASE_SEQ_PARAM, AdapterTest.offeringPurchase);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.PRODUCT_ID_PARAM, AdapterTest.suplementaryOfferingId);
		parameterArray.getParameter().add(parameterType);

		taskType.setParameters(parameterArray);

		return taskType;
	}

}
