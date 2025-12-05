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

public class PretupsDirectTransferMockTaskTest extends AbstractTest{
	
	public PretupsDirectTransferMockTaskTest() throws Exception {
		super("java:global/PretupsAdapter/PretupsDirectTransferMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	
	@Test
	public void successTest() {
		try {
			TaskResponseType response = task.executeTask(buildTaskRequestTypeCompleteDirectTransfer());
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	private TaskRequestType buildTaskRequestTypeCompleteDirectTransfer() {
		final ParameterArray parameterArray = new ParameterArray();
		ParameterType parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_TYPE);
		parameterTypeReq.setValue("O2CINTREQ");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_EXTNWCODE);
		parameterTypeReq.setValue("TH");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_MSISDN);
		parameterTypeReq.setValue("94527729");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_EXTCODE);
		parameterTypeReq.setValue("1541275144");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_PRODUCTCODE);
		parameterTypeReq.setValue("110");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_QTY);
		parameterTypeReq.setValue("2.0");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_TRFCATEGORY);
		parameterTypeReq.setValue("SALE");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_REFNUMBER);
		parameterTypeReq.setValue("C2SCV-R151");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_PAYMENTTYPE);
		parameterTypeReq.setValue("CASH");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_REMARKS);
		parameterTypeReq.setValue("Recarga por Comission POS");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_EXTSEQUENCENAME);
		parameterTypeReq.setValue("SEQ_REV_EPIN");
		parameterArray.getParameter().add(parameterTypeReq);

		parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(PretupsConstantsAdapter.ATTRIBUTE_EXTPREFIX);
		parameterTypeReq.setValue("PR");
		parameterArray.getParameter().add(parameterTypeReq);

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameterArray);
		return taskRequestType;
	}
}
