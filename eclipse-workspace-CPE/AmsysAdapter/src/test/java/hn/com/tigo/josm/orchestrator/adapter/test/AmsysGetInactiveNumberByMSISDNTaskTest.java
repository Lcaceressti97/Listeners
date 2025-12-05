package hn.com.tigo.josm.orchestrator.adapter.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.amsys.constants.AmsysConstantsAdapter;

public class AmsysGetInactiveNumberByMSISDNTaskTest extends AbstractTest {

	public AmsysGetInactiveNumberByMSISDNTaskTest() throws Exception {
		super("java:global/AmsysAdapter/AmsysGetInactiveNumberByMSISDNTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	
	@Test
	public void testA() throws AdapterException {
		final TaskResponseType response = task.executeTask(geTaskRequestType());
		assertEquals(response.getResponseCode(), 0);
		for (ParameterType element : response.getParameters().getParameter()) {
			System.out.println("Key :::" + element.getName() + " Value :::" + element.getValue());
		}
	}

	@Override
	public TaskRequestType geTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_ID, "97134097"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDTYPE, "SN"));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(TRANSACTION);
		return taskRequestType;
	}

}
