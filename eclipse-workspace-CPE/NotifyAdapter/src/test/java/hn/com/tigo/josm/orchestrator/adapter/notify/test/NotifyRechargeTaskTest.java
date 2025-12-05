package hn.com.tigo.josm.orchestrator.adapter.notify.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.notifyadapter.utils.NotifyAdapterConstants;

public class NotifyRechargeTaskTest extends AbstractTest {

	public NotifyRechargeTaskTest() throws Exception {
		super("java:global/NotifyAdapter/NotifyRechargeTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	
	@Test
	public void test() throws AdapterException {
		final TaskResponseType response = task.executeTask(getTaskRequestType());
		assertEquals(response.getResponseCode(), 0);
	}

	@Override
	public TaskRequestType getTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter()
				.add(getParameterType(NotifyAdapterConstants.ATTRIBUTE_SERVICE_TYPE, "RC"));
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.ATTRIBUTE_TXN_ID, "R160630.1702.20001"));
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.ATTRIBUTE_SENDER_MSISDN, "99999999"));
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.ATTRIBUTE_RETAILER_ID, "THDR0000241053"));
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.ATTRIBUTE_SUBSCRIBER_MSISDN, "99999999"));
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.ATTRIBUTE_REQUESTED_AMOUNT, "5000000"));
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.ATTRIBUTE_RETAILER_DOMAIN, "DIST"));
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.ATTRIBUTE_C2S_DATETIME, "Thu Ago 11 11:13:20 CST 2018"));
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.ATTRIBUTE_RETAILER_HIERARCHY, "THDS0000011915"));
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.ATTRIBUTE_RETAILER_PREV_BALANCE, "2530646"));
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.ATTRIBUTE_RETAILER_POST_BALANCE, "2531146"));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(TRANSACTION);
		return taskRequestType;
	}

}
