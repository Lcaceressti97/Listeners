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

public class SiebelCreateAssetTaskTest extends SiebelAbstractTest{

	public SiebelCreateAssetTaskTest() throws Exception {
		super("java:global/siebel-ejb/SiebelCreateAssetTask!hn.com.tigo.josm.common.adapter.task.Task");
	}
	
	@Test
	public void test() {
		try {
			TaskResponseType response = task.executeTask(createRequest("123", "PREPAGO", "CBS", "6000287163", "8950402502373792768", 
					"50430041140", "6006161843", "CEDULADEIDENTIDADPERSONAL", "HONDURAS", "PERSONANATURAL", "DEARCO", 
					"JUANA", "ID", "1014885288"));
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	@Test
	public void nullParam() {
		try {
			task.executeTask(createRequest(null, null, "CBS", "6000287163", "8950402502373792768", 
					"50430041140", "6006161843", "CEDULADEIDENTIDADPERSONAL", "HONDURAS", "PERSONANATURAL", "DEARCO", 
					"JUANA", "ID", "1014885288"));
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(202, e.getErrorCode());
		}
	}
	
	public TaskRequestType createRequest(String transactionId, String activationType, String platform, String asset, 
			String simcarId, String msisdn, String billing, String docType, String docCountry, String clientType, 
			String lastName, String firstName, String typeClient, String valueClient){
		final TaskRequestType request = new TaskRequestType();
		final ParameterArray params = new ParameterArray();
		
		request.setTransactionId(transactionId);
		
		ParameterType param = new ParameterType();
		param.setName(SiebelAdapterConstant.ACTIVATION_TYPE);
		param.setValue(activationType);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.PLATFORM);
		param.setValue(platform);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.ASSET);
		param.setValue(asset);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.SIMCARD_ID);
		param.setValue(simcarId);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.MSISDN);
		param.setValue(msisdn);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.BILLING);
		param.setValue(billing);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.DOC_TYPE);
		param.setValue(docType);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.DOC_COUNTRY);
		param.setValue(docCountry);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.CLIENT_TYPE);
		param.setValue(clientType);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.LAST_NAME);
		param.setValue(lastName);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.FIRST_NAME);
		param.setValue(firstName);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.TYPE_CLIENT);
		param.setValue(typeClient);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.VALUE_CLIENT);
		param.setValue(valueClient);
		params.getParameter().add(param);
		
		param = new ParameterType();
		param.setName(SiebelAdapterConstant.TRANSACTION_ID);
		param.setValue(transactionId);
		params.getParameter().add(param);
		
		request.setParameters(params);
		return request;
	}
	
}
