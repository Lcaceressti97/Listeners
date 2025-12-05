package hn.com.tigo.ne.cpe.controller.test;

import java.io.IOException;

import org.junit.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.ne.as400.configuration.As400AgentConfiguration;
import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.common.exceptions.NotificationEngineException;
import hn.com.tigo.ne.common.utils.ConfigurationService;
import hn.com.tigo.ne.provisioning.utils.Driver;

/**
 * As400Test.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 15/03/2018 09:05:18 AM 2018
 */
public class ControllerTest {

	/** Attribute that determine conf. */
	private final As400AgentConfiguration conf;

	/** Attribute that determine aS400Config. */
	private As400Event event;

	/**
	 * Instantiates a new as 400 test.
	 */
	public ControllerTest() {
		final ObjectMapper mapper = new ObjectMapper();
		final byte[] result = ConfigurationService
				.getFileFromSystem("./properties/NE_AS400_Consumer/NE_AS400_Consumer.json");

		try {
			final String s = new String(result, "UTF-8");
			this.conf = mapper.readValue(s, As400AgentConfiguration.class);
		} catch (IOException e) {
			throw new IllegalArgumentException(e);
		}
	}

	/**
	 * Test.
	 * 
	 * @throws NotificationEngineException
	 */
	@Test
	public void test() throws NotificationEngineException {
		this.getEvent();
		final Driver driver = new Driver(this.conf, this.event);
		driver.executeDriver();
	}

	/**
	 * Gets the event.
	 *
	 * @return the event
	 */
	private void getEvent() {
		final ObjectMapper mapper = new ObjectMapper();
		final byte[] result = ConfigurationService.getFileFromSystem("./src/test/resources/config.json");

		try {
			final String s = new String(result, "UTF-8");
			this.event = mapper.readValue(s, As400Event.class);
		} catch (IOException e) {
			throw new IllegalArgumentException(e);
		}
	}

}
