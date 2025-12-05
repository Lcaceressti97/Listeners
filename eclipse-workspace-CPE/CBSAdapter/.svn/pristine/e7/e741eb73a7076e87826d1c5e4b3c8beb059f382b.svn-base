package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class AddChangeOfferingPropertyTaskTest extends AbstractTest {

	private String subscriber = AdapterTest.subscriber;

	private String offeringId = AdapterTest.suplementaryOfferingId;

	public AddChangeOfferingPropertyTaskTest() throws Exception {
		super("java:global/CBSAdapter/AddChangeOfferingPropertyTask");
	}

	@Test(expected = AdapterException.class)
	public void testA() throws AdapterException {
		this.subscriber = "94505541";
		this.offeringId = "569728761";
		task.executeTask(geTaskRequestType());
	}

	public TaskRequestType geTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		final ParameterType subprimaryIdentity = getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				this.subscriber);
		parameters.getParameter().add(subprimaryIdentity);
		final ParameterType offeringId = getParameterType(CbsAdapterConstants.OFFERING_ID_PARAM, this.offeringId);
		parameters.getParameter().add(offeringId);
				
		parameters.getParameter().add(getParameterType("Product#1_ProductID", "1023"));
		
		parameters.getParameter().add(getParameterType("Product#1_PP#1_PropCode", "C_FNINFO"));
		parameters.getParameter().add(getParameterType("Product#1_PP#1_PropType", "2"));
		
		parameters.getParameter().add(getParameterType("Product#1_PP#1_SP_CFNSERIALNO", "C_FN_SERIAL_NO"));
		parameters.getParameter().add(getParameterType("Product#1_PP#1_SP_CFNSERIALNO_Value", "4"));
		
		parameters.getParameter().add(getParameterType("Product#1_PP#1_SP_CFNNUMBER", "C_FN_NUMBER"));
		parameters.getParameter().add(getParameterType("Product#1_PP#1_SP_CFNNUMBER_Value", "50496304850"));	
		
		parameters.getParameter().add(getParameterType("Product#1_PP#1_SP_CFNGROUP", "C_FN_GROUP"));
		parameters.getParameter().add(getParameterType("Product#1_PP#1_SP_CFNGROUP_Value", "1"));
		
		parameters.getParameter().add(getParameterType("Product#1_PP#1_EFFECTIVE_MODE", AdapterTest.effectiveMode));
		

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
	}
}
