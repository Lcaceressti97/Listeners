package hn.com.tigo.cpe.siebel.adapter.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.siebel.common.SiebelAdapterConstant;

public class SiebelCreateAssetMockTaskTest extends SiebelAbstractTest{

	public SiebelCreateAssetMockTaskTest() throws Exception {
		super("java:global/siebel-ejb/SiebelCreateAssetMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	
	@Test
	public void test() {
		try {
			TaskResponseType response = new TaskResponseType();
			final ParameterArray params = new ParameterArray();
			final TaskRequestType request = new TaskRequestType();
			request.setTransactionId("123");
			
			ParameterType param = new ParameterType();
			param.setName(SiebelAdapterConstant.ACTIVATION_TYPE);
			param.setValue("PREPAGO");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.PLATFORM);
			param.setValue("CBS");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.ASSET);
			param.setValue("6000287163");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.SIMCARD_ID);
			param.setValue("8950402502373792768");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.MSISDN);
			param.setValue("50430041140");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.BILLING);
			param.setValue("6006161843");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.DOC_TYPE);
			param.setValue("CEDULADEIDENTIDADPERSONAL");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.DOC_COUNTRY);
			param.setValue("HONDURAS");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.CLIENT_TYPE);
			param.setValue("PERSONANATURAL");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.LAST_NAME);
			param.setValue("DEARCO");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.FIRST_NAME);
			param.setValue("JUANA");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.TYPE_CLIENT);
			param.setValue("ID");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.VALUE_CLIENT);
			param.setValue("1014885288");
			params.getParameter().add(param);
			
			param = new ParameterType();
			param.setName(SiebelAdapterConstant.TRANSACTION_ID);
			param.setValue("123456");
			params.getParameter().add(param);
			
			request.setParameters(params);
			response = task.executeTask(request);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
}
