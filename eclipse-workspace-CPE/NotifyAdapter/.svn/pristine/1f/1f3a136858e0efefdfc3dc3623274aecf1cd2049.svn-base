package hn.com.tigo.josm.orchestrator.adapter.notify.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.notifyadapter.utils.NotifyAdapterConstants;

public class NotifyEmailTaskTest extends AbstractTest {

	public NotifyEmailTaskTest() throws Exception {
		super("java:global/NotifyAdapter/NotifyEmailTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void test() throws AdapterException {
		final TaskResponseType response = task.executeTask(getTaskRequestType());
		LOGGER.info(response.getParameters().getParameter().get(0).getValue());
		assertEquals(response.getResponseCode(), 0);
	}

	@Override
	public TaskRequestType getTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter().add(getParameterType(NotifyAdapterConstants.JSON,
				"{\"basicRequest\":{\"externalApplicationID\":\"1234\",\"externalTransactionID\":\"2134\",\"utiReference\":\"\"},\"notificationRequest\":{\"from\":\"MDW\",\"sendTo\":{\"send\":[{\"to\":\"garygonzalezzepeda@gmail.com\"}]},\"cc\":null,\"subject\":\"Email  á, é, í, ó, ú, ñ, Á, É, Í, Ó, Ú, Ñ0000° ¬¡ ¿\",\"body\":\"This is an email of test no attachment\",\"attachaments\":[]},\"parameters\":null}"));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(TRANSACTION);
		return taskRequestType;
	}

}
