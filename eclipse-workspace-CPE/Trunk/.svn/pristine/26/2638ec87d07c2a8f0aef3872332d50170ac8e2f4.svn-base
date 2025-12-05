package hn.com.tigo.cpe.siebel.driver.operation.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import com.google.gson.Gson;

import hn.com.tigo.cpe.siebel.driver.operation.UpsertServiceRequestOperation;
import hn.com.tigo.cpe.siebel.driver.request.UpsertServiceRequest;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class UpsertServiceRequestTest extends AbstractTest{

	
	public UpsertServiceRequestTest() throws AdapterException {
				
	}

	@Test
	public void execute() {
		
		try {
			final UpsertServiceRequestOperation getUpsertServiceRequestOperation = new UpsertServiceRequestOperation(getUpsertServiceRequest());
			TaskResponseType reponse = driver.executeDriver(getUpsertServiceRequestOperation);
			assertEquals(0, reponse.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	private UpsertServiceRequest getUpsertServiceRequest() {
		String json = "{\r\n" + 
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
				"}";
		Gson gson = new Gson();
		return gson.fromJson(json, UpsertServiceRequest.class);
		
	}

}
