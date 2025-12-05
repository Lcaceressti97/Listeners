package hn.com.tigo.josm.orchestrator.adapter.tigomoney.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;


import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class TigoMoneyQueryMockTaskTest extends AbstractTest{

	/** Attribute that determine ATTRIBUTE_TRANSACTIONID. */
	private static final String ATTRIBUTE_TRANSACTIONID = "PRUEBAS";

	/** Attribute that determine ATTRIBUTE_MSISDN. */
	private static final String ATTRIBUTE_MSISDN = "MSISDN";

	/** Attribute that determine ATTRIBUTE_KEYWORD. */
	private static final String ATTRIBUTE_KEYWORD = "KEYWORD";

	/** Attribute that determine ATTRIBUTE_PRODUCTID. */
	private static final String ATTRIBUTE_PRODUCTID = "PRODUCTID";

	/** Attribute that determine ATTRIBUTE_PARAM1. */
	private static final String ATTRIBUTE_PARAM1 = "PARAM1";

	public TigoMoneyQueryMockTaskTest() throws Exception {
		super("java:global/TigoMoneyConfigurationAdapter/TigoMoneyQueryMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testAction()  {
		
		try {
			final TaskResponseType response = task.executeTask(buildTaskRequestAction(Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE));
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	private TaskRequestType buildTaskRequestAction(final boolean hasMsisdn,
			final boolean hasKeyword, final boolean hasProductId, final boolean hasParam) {		
		
		final ParameterType parameterMsisdn = new ParameterType();
		parameterMsisdn.setName(ATTRIBUTE_MSISDN);
		parameterMsisdn.setValue("99999999");

		final ParameterType parameterKeyword = new ParameterType();
		parameterKeyword.setName(ATTRIBUTE_KEYWORD);
		parameterKeyword.setValue("CONSULTA");

		final ParameterType parameterProductId = new ParameterType();
		parameterProductId.setName(ATTRIBUTE_PRODUCTID);
		parameterProductId.setValue("1");

		final ParameterType parameterParam1 = new ParameterType();
		parameterParam1.setName(ATTRIBUTE_PARAM1);
		parameterParam1.setValue("12346789");

		final ParameterArray array = new ParameterArray();
		if (hasMsisdn) {
			array.getParameter().add(parameterMsisdn);
		}
		if (hasKeyword) {
			array.getParameter().add(parameterKeyword);
		}
		if (hasProductId) {
			array.getParameter().add(parameterProductId);
		}
		if (hasParam) {
			array.getParameter().add(parameterParam1);
		}
		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId(ATTRIBUTE_TRANSACTIONID);
		request.setParameters(array);

		return request;
	}
	
	
}
