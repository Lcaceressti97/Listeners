package hn.com.tigo.amsys.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.amsys.operations.LogRechargeOperation;
import hn.com.tigo.amsys.util.AmsysLogRequest;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class LogRechargeOperationTest extends AbstractTest<AmsysLogRequest> {

	public LogRechargeOperationTest() throws AdapterException {
		super();
	}
	
	@Test
	public void test() throws AdapterException {
		final LogRechargeOperation operation = new LogRechargeOperation(this.generateRequest());
		final TaskResponseType response = driver.execute(operation);
		assertEquals(response.getResponseCode(), 0);
	}

	@Override
	public AmsysLogRequest generateRequest() {
		final AmsysLogRequest request = new AmsysLogRequest();
		request.setCliente("2797061");
		request.setIdproducto("HN-Avanzado");
		request.setTag("2866598");
		request.setStatus("ACT");
		request.setDuration("1H");
		request.setPosition("3");
		request.setComentario("N");
		request.setUserId("AMSYS");
		request.setStartDate("11/09/2018 01:00:00");
		request.setEndDate("12/09/2018 01:00:00");
		request.setStatusSe("A");
		request.setGuid("3D4C8146-0DE1-4000-8EB6-859973379B67");
		request.setErrorStr("Operation Success");
		request.setIdError("0");
		return request;
	}

}
