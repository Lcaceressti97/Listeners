package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class AddSuplementaryOfferingMockTaskTest extends AbstractTest {

	public AddSuplementaryOfferingMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/AddSuplementaryOfferingMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testA() throws AdapterException {

		task.executeTask(geTaskRequestType());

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
		final ParameterType status = getParameterType(CbsAdapterConstants.STATUS_PARAM,
				AdapterTest.offeringInstanceStatus);
		parameters.getParameter().add(status);
		final ParameterType effectiveMode = getParameterType(CbsAdapterConstants.EFFECTIVE_MODE_PARAM,
				AdapterTest.effectiveMode);
		parameters.getParameter().add(effectiveMode);
		final ParameterType effectiveTime = getParameterType(CbsAdapterConstants.EFFECTIVE_TIME_PARAM,
				AdapterTest.effectiveTime);
		parameters.getParameter().add(effectiveTime);
		final ParameterType expireTime = getParameterType(CbsAdapterConstants.EXPIRE_TIME_PARAM,
				AdapterTest.expirationTime);
		parameters.getParameter().add(expireTime);
		final ParameterType activationMode = getParameterType(CbsAdapterConstants.ACTIVATION_MODE_PARAM,
				AdapterTest.activationMode);
		parameters.getParameter().add(activationMode);

		parameters.getParameter().add(getParameterType(CbsAdapterConstants.BUNDLE_FLAG, AdapterTest.bundleFlag));
		parameters.getParameter().add(getParameterType(CbsAdapterConstants.OFFERING_CLASS, AdapterTest.offeringClass));
		parameters.getParameter().add(getParameterType("OIP#C_REMARKS", AdapterTest.propCode));
		parameters.getParameter().add(getParameterType("OIP#C_REMARKS#PropType", AdapterTest.propType));
		parameters.getParameter().add(getParameterType("OIP#C_REMARKS#Value", AdapterTest.propValue));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(transactionId);

		return taskRequestType;
	}
}
