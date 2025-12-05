package hn.com.tigo.josm.drivers.as400.entity.test;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.core.IndexedQueueReaderOperation;

public class IndexedQueueReadOperationTest extends AbstractDriverTest {

	public IndexedQueueReadOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void readingSuccessfully() {
		
		final String endPoint = "192.168.0.7";
		final String user = "USRCPE";
		final String password = "SRCP2015";
		final String queueName = "MGTEL003I";
		final String queueLibName = "V4STCD";
		final String key = "0000000001";
		try {
			final IndexedQueueReaderOperation operation = new IndexedQueueReaderOperation(endPoint, user, password, queueName, queueLibName, key);
			final TaskResponseType response = driver.execute(operation);
			assertNotNull(response);
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

}
