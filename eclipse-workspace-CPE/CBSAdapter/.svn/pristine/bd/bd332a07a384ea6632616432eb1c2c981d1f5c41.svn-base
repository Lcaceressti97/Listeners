package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class CreateSubscriberMockTaskTest extends AbstractTest {

	public CreateSubscriberMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/CreateSubscriberMockTaskTest!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testA() throws AdapterException {
		final TaskResponseType response = task.executeTask(geTaskRequestType());
		assertEquals(0, response.getResponseCode());
	}

	private TaskRequestType geTaskRequestType() {
		return null;
	}

}
