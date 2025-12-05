package hn.com.tigo.josm.orchestrator.pretups.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.constants.PretupsConstantsAdapter;

public class ApplyRechargeMockTaskTest extends AbstractTest{

	public ApplyRechargeMockTaskTest() throws Exception {
		super("java:global/PretupsAdapter/PretupsApplyRechargeMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	

	@Test
	public void successTest() {
		try {
			TaskResponseType response = task.executeTask(buildTaskRequestTypeApplyRecharge());
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	
	private TaskRequestType buildTaskRequestTypeApplyRecharge() {
		final ParameterArray parameterArray = new ParameterArray();
		ParameterType parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_TYPE);
		parameterTypeReq.setValue("EXUSRBALREQ");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_EXTNWCODE);
		parameterTypeReq.setValue("TH");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_MSISDN);
		parameterTypeReq.setValue("94511390");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_PIN);
		parameterTypeReq.setValue("");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_LOGINID);
		parameterTypeReq.setValue("");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_PASSWORD);
		parameterTypeReq.setValue("");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_EXTCODE);
		parameterTypeReq.setValue("22635720");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_EXTREFNUM);
		parameterTypeReq.setValue("201914010012");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_MSISDN2);
		parameterTypeReq.setValue("94519008");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_AMOUNT);
		parameterTypeReq.setValue("5");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_SELECTOR);
		parameterTypeReq.setValue("1");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_LANGUAGE1);
		parameterTypeReq.setValue("");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_LANGUAGE2);
		parameterTypeReq.setValue("");
		parameterArray.getParameter().add(parameterTypeReq);

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameterArray);
		return taskRequestType;
	}
}
