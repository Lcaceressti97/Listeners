package hn.com.tigo.josm.orchestrator.adapter.notify.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.notifyadapter.utils.NotifyAdapterConstants;

public class NotifyTriggerMockTaskTest extends AbstractTest {

	public NotifyTriggerMockTaskTest() throws Exception {
		super("java:global/NotifyAdapter/NotifyTriggerMockTask!hn.com.tigo.josm.common.adapter.task.Task");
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
				.add(getParameterType(NotifyAdapterConstants.URL, "http://192.168.159.224:9002/cpeEvent"));
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.EVENT_TYPE, "PURCHASE_PR_24"));
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.SOURCE, "USSD"));
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.ORDER_TYPE, "PURCHASE"));
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.PRODUCT_ID, "7"));
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.SUBSCRIBER_ID, "99224293"));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(TRANSACTION);
		return taskRequestType;
	}

}
