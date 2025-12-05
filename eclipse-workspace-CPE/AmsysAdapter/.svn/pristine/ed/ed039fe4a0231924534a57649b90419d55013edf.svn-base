package hn.com.tigo.josm.orchestrator.adapter.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.amsys.constants.AmsysConstantsAdapter;

public class AmsysLogRecargaTaskTest extends AbstractTest {

	public AmsysLogRecargaTaskTest() throws Exception {
		super("java:global/AmsysAdapter/AmsysLogRecargaTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	
	@Test
	public void testA() throws AdapterException {
		final TaskResponseType response = task.executeTask(geTaskRequestType());
		assertEquals(response.getResponseCode(), 0);
	}

	@Override
	public TaskRequestType geTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_CLIENTE, "2797061"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDPRODUCTO, "HN-Avanzado"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_TAG, "2866598"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_STATUS, "ACT"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_DURATION, "1H"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_POSITION, "3"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_COMENTARIO, "N"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_USERID, "AMSYS"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_STARTDATE, "11/09/2018 01:00:00"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_ENDDATE, "12/09/2018 01:00:00"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_STATUSSE, "A"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_GUID, "3D4C8146-0DE1-4000-8EB6-859973379B67"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_ERRORSTR, "Operation Success"));
		parameters.getParameter().add(getParameterType(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDERROR, "0"));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(TRANSACTION);
		return taskRequestType;
	}

}
