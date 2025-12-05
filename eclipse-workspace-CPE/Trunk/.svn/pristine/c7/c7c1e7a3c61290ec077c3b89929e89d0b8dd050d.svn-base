package hn.com.tigo.cpe.siebel.driver.operation.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.cpe.siebel.driver.operation.UpdateStatusNotification;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class UpdateStatusNotificationTest extends AbstractTest {
	

	public UpdateStatusNotificationTest() throws AdapterException {
		
	}

	@Test
	public void execute() {
		
		try {
			final UpdateStatusNotification updateStatusNotification = new UpdateStatusNotification(suscriber, currentStatus, previousStatus, annex);
			TaskResponseType reponse = driver.executeDriver(updateStatusNotification);
			assertEquals(0, reponse.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

}
