package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.util.UUID;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class AddSuplementaryOfferingTaskTest extends AbstractTest {

	public AddSuplementaryOfferingTaskTest() throws Exception {
		super("java:global/CBSAdapter/AddSuplementaryOfferingTask");
	}

	@Test
	public void testA() throws AdapterException {
		
		try {
			task.executeTask(geTaskRequestType(AdapterTest.subscriber));
		} catch (AdapterException e) {
			
		}
	}
	
	/**
	 * http://jirahn.tigo.com.hn/browse/CC-3
	 * 
	 * Al ejecutar AddSuplementaryOfferingTask [validacion por longitud] del
	 * adapter, cuando se ingresa un valor de 20 digitos en el par�metro Offering_Id
	 * se muestra un error no parametrizado; el cual es un EJB Exception en la
	 * ejecuci�n.
	 */
	@Test
	public void cc3() { 
		try {
			final ParameterArray parameterArray = new ParameterArray();
			parameterArray.getParameter().add(getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, "90909063"));
			parameterArray.getParameter().add(getParameterType(CbsAdapterConstants.OFFERING_ID_PARAM, "158767190987654321"));
			parameterArray.getParameter().add(getParameterType(CbsAdapterConstants.PURCHASE_SEQ_PARAM, "pruebaAmigoTigo3"));
			parameterArray.getParameter().add(getParameterType(CbsAdapterConstants.STATUS_PARAM, "2"));
			parameterArray.getParameter().add(getParameterType(CbsAdapterConstants.EFFECTIVE_MODE_PARAM, "I"));
			parameterArray.getParameter().add(getParameterType(CbsAdapterConstants.EFFECTIVE_TIME_PARAM, "20180519114500"));
			parameterArray.getParameter().add(getParameterType(CbsAdapterConstants.EXPIRE_TIME_PARAM, "20370503183500"));
			parameterArray.getParameter().add(getParameterType(CbsAdapterConstants.ACTIVATION_MODE_PARAM, "A"));
			parameterArray.getParameter().add(getParameterType(CbsAdapterConstants.BUNDLE_FLAG, "S"));
			parameterArray.getParameter().add(getParameterType(CbsAdapterConstants.OFFERING_CLASS, "I"));
			parameterArray.getParameter().add(getParameterType("OIP#C_REMARKS", "C_REMARKS"));
			parameterArray.getParameter().add(getParameterType("OIP#C_REMARKS#Value", "CPE;1;prueba;0;"));
			parameterArray.getParameter().add(getParameterType("OIP#C_REMARKS#PropType", "1"));
			
			final TaskRequestType request = new TaskRequestType();
			request.setParameters(parameterArray);
			request.setTransactionId(UUID.randomUUID().toString());
			final TaskResponseType response = task.executeTask(request);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			
		}
	}

	public TaskRequestType geTaskRequestType(final String subscriber) {
		final ParameterArray parameters = new ParameterArray();
		final ParameterType subprimaryIdentity = getParameterType(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				subscriber);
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
