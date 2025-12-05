package hn.com.tigo.ne.as400.tests;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

import org.junit.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.ne.as400.configuration.AS400Config;
import hn.com.tigo.ne.as400.configuration.As400AgentConfiguration;
import hn.com.tigo.ne.common.utils.ConfigurationService;

/**
 * ConfigurationServiceTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 23/03/2018 08:35:52 AM 2018
 */
public class ConfigurationServiceTest {

	/** Attribute that determine a Constant of PATH. */
	private static final String PATH = "./properties/NE_AS400/as400.properties";

	/**
	 * Test.
	 *
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	// @Test
	public void test() throws IOException {
		final Properties prop = ConfigurationService.load(PATH);
		final AS400Config aS400Config = new AS400Config();
		aS400Config.getAs400Configuration().setIp(prop.getProperty("as400.ip"));
		aS400Config.getAs400Configuration().setPass(prop.getProperty("as400.pass"));
		aS400Config.getAs400Configuration().setQueueLibName(prop.getProperty("as400.queuelib"));
		aS400Config.getAs400Configuration().setQueueName(prop.getProperty("as400.queue"));
		aS400Config.getAs400Configuration().setUser(prop.getProperty("as400.user"));

		System.out.println(prop.getProperty("as400.ip"));

	}

	/**
	 * Test as 400 agent.
	 *
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@Test
	public void testAs400Agent() throws IOException {
		final ObjectMapper mapper = new ObjectMapper();
		final byte[] result = ConfigurationService
				.getFileFromSystem("./properties/NE_AS400_Consumer/NE_AS400_Consumer.json");
		final String s = new String(result, StandardCharsets.UTF_8);
		final As400AgentConfiguration conf = mapper.readValue(s, As400AgentConfiguration.class);
		System.out.println(conf.getEvents().get(0).getEndpoint());
		System.out.println(conf.getEvents().get(0).getDefaultOrder());

	}

	/**
	 * Test as 400 config.
	 *
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@Test
	public void testAs400Config() throws IOException {
		final ObjectMapper mapper = new ObjectMapper();
		final byte[] result = ConfigurationService.getFileFromSystem("./properties/NE_AS400/NE_AS400.json");
		final String s = new String(result, StandardCharsets.UTF_8);
		final AS400Config conf = mapper.readValue(s, AS400Config.class);
		System.out.println(conf.getAs400Configuration().getIp());

	}

}
