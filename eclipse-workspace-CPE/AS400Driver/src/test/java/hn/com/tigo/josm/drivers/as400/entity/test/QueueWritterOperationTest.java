package hn.com.tigo.josm.drivers.as400.entity.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.core.ExchangeAS400Request;
import hn.com.tigo.josm.drivers.as400.core.QueueWritterOperation;

public class QueueWritterOperationTest extends AbstractDriverTest {

	public QueueWritterOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void test() throws AdapterException {
		final QueueWritterOperation operation = new QueueWritterOperation(
				this.generateExchangeAS400RequestRequest(), this.generateValues());
		final TaskResponseType response = driver.execute(operation);
		assertEquals(0, response.getResponseCode());
	}

	private ExchangeAS400Request generateExchangeAS400RequestRequest() throws AdapterException {
		final ExchangeAS400Request request = new ExchangeAS400Request();
		request.setQueueMode("write");
		request.setQueueName("MOTSUSQ01");
		request.setQueueUser("USRCPE");
		request.setQueuePassword("SRCP2015");
		request.setQueueIPAddress("192.168.0.7");
		request.setQueuelibName("V4STCD");
		request.setQueueDefinition("trama");
		request.setQueueSplit(";");
		return request;
	}

	private String[] generateValues() {
		final String[] values = { "Pruebas Stefanini" };
		return values;
	}

}
