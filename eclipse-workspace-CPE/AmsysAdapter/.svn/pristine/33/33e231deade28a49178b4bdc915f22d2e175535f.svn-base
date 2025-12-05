package hn.com.tigo.josm.orchestrator.adapter.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.amsys.constants.AmsysConstantsAdapter;

public class AmsysGetContractsTaskTest extends AbstractTest {

	public AmsysGetContractsTaskTest() throws Exception {
		super("java:global/AmsysAdapter/AmsysGetContractsTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testA() throws AdapterException {
		final TaskResponseType response = task.executeTask(geTaskRequestType());
		assertEquals(response.getResponseCode(), 0);
	}

	@Override
	public TaskRequestType geTaskRequestType() {

		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_SERVICIO, "NA"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDPRODUCTO, "NA"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_CLIENTE, "32409"));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(TRANSACTION);
		return taskRequestType;
	}

}
