package hn.com.tigo.josm.orchestrator.adapter.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.amsys.constants.AmsysConstantsAdapter;

public class AmsysLowProcessTaskTest extends AbstractTest {

	public AmsysLowProcessTaskTest() throws Exception {
		super("java:global/AmsysAdapter/AmsysLowProcessTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testA() throws AdapterException {
		final TaskResponseType response = task.executeTask(geTaskRequestType());
		assertEquals(response.getResponseCode(), 0);
	}

	@Override
	public TaskRequestType geTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_APPLICATION_ID, "CPE"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_SUBSCRIBER_NUMBER, "99945832"));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(TRANSACTION);
		return taskRequestType;
	}

}
