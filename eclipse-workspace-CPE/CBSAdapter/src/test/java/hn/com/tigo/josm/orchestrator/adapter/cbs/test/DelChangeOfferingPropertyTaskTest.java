package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class DelChangeOfferingPropertyTaskTest extends AbstractTest {

	public DelChangeOfferingPropertyTaskTest() throws Exception {
		super("java:global/CBSAdapter/DelChangeOfferingPropertyTask");
	}

	@Test
	public void testA() throws AdapterException {

		try {
			task.executeTask(geTaskRequestType());
		} catch (AdapterException e) {
			
		}

	}

	public TaskRequestType geTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		final ParameterType subprimaryIdentity = getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				AdapterTest.subscriber);
		parameters.getParameter().add(subprimaryIdentity);
		final ParameterType offeringId = getParameterType(CbsAdapterConstants.OFFERING_ID_PARAM,
				AdapterTest.suplementaryOfferingId);
		parameters.getParameter().add(offeringId);
		final ParameterType purchaseSeq = getParameterType(CbsAdapterConstants.PURCHASE_SEQ_PARAM,
				AdapterTest.offeringPurchase);
		parameters.getParameter().add(purchaseSeq);

		parameters.getParameter().add(getParameterType("Product#1_PP#1_PropCode", AdapterTest.propCode + "2"));
		parameters.getParameter().add(getParameterType("Product#1_PP#1_PropType", AdapterTest.propType));
		parameters.getParameter().add(getParameterType("Product#1_PP#1_PropValue", AdapterTest.propValue));
		parameters.getParameter().add(getParameterType("Product#1_PP#1_EFFECTIVE_MODE", AdapterTest.effectiveMode));
		parameters.getParameter().add(getParameterType("Product#1_PP#1_EFFECTIVE_TIME", AdapterTest.effectiveTime));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
	}

}
