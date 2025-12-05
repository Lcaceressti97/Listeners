package hn.com.tigo.josm.drivers.as400.entity.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.core.QueueReaderOperation;
import hn.com.tigo.josm.drivers.as400.core.ExchangeAS400Request;

public class QueueReaderOperationTest extends AbstractDriverTest {

	public QueueReaderOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void test() throws AdapterException {
		final QueueReaderOperation operation = new QueueReaderOperation(
				this.generateExchangeAS400RequestRequest());
		final TaskResponseType response = driver.execute(operation);
		assertEquals(0, response.getResponseCode());

		if (!response.getParameters().getParameter().isEmpty()) {
			for (ParameterType element : response.getParameters().getParameter()) {
				System.out.println(element.getName() + " :::" + element.getValue());
			}
		}
	}

	private ExchangeAS400Request generateExchangeAS400RequestRequest() throws AdapterException {
		final ExchangeAS400Request request = new ExchangeAS400Request();
		request.setQueueMode("read");
		request.setQueueName("MOTSUSQ01");
		request.setQueueUser("USRCPE");
		request.setQueuePassword("SRCP2015");
		request.setQueueIPAddress("192.168.0.7");
		request.setQueuelibName("V4STCD");
		request.setQueueDefinition("trama");
		request.setQueueSplit(";");
		return request;
	}

}
