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

public class SiebelUpsertServiceRequestMockTaskTest extends SiebelAbstractTest{

	public SiebelUpsertServiceRequestMockTaskTest() throws Exception {
		super("java:global/siebel-ejb/SiebelUpsertServiceRequestMockTask!hn.com.tigo.josm.common.adapter.task.Task");
		
	}

	@Test
	public void test() {
		try {
			TaskResponseType response = task.executeTask(createRequest());
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	public TaskRequestType createRequest(){
		final TaskRequestType request = new TaskRequestType();
		final ParameterArray params = new ParameterArray();
		
		ParameterType param = new ParameterType();
		param.setName(SiebelAdapterConstant.JSON);
		param.setValue("{\r\n" + 
				"	\"upsertServiceRequest_Input\": {\r\n" + 
				"		\"sRNumber\": \"0a6389330000016b3fbed3b2ffffc140\",\r\n" + 
				"		\"primaryOrganization\": \"HONDURAS\",\r\n" + 
				"		\"integrationId\": \"0501197103200CCHN\",\r\n" + 
				"		\"account\": \"DENNIS ANTONIO CARVAJAL PADILLA\",\r\n" + 
				"		\"accountLocation\": \"0501197103200CCHN\",\r\n" + 
				"		\"status\": \"Cerrado\",\r\n" + 
				"		\"subStatus\": \"Resuelto\",\r\n" + 
				"		\"area\": \"AYUDA SOBRE EL PRODUCTO\",\r\n" + 
				"		\"subArea\": \"ACTUALIZA DATOS CLIENTE\",\r\n" + 
				"		\"iNSProduct\": \"GENERAL\",\r\n" + 
				"		\"abstractU\": \"SRT: ACTUALIZA DATOS CLIENTE\",\r\n" + 
				"		\"description\": \"SRT Actualizacion Datos:\\n- Fecha:10/06/2019 13:20:59\\n- Cuenta: 0501197103200CCHN\\n- Id Contacto: 0501197103200CCHN\\n- Apellido: CARVAJAL\\n- Resultado: Cliente Creado Correctamente\"\r\n" + 
				"	}\r\n" + 
				"}");
		params.getParameter().add(param);
		
		request.setParameters(params);
		return request;
	}

}
