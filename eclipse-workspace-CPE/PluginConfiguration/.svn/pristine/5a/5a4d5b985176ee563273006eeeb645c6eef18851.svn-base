/**
 * PluginConfigurationTest.java
 * PluginConfiguration
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.plugin.configuration.test;

import static org.junit.Assert.assertTrue;
import hn.com.tigo.josm.common.exceptions.GatewayPolicyException;
import hn.com.tigo.josm.common.interfaces.PluginConfigurationRemote;
import hn.com.tigo.josm.plugin.configuration.dto.SubscriberACLPolicyConfig;
import hn.com.tigo.josm.plugin.configuration.jmx.PluginConfigurationMonitoring;
import hn.com.tigo.josm.plugin.configuration.util.PluginConfigurationCache;

import java.io.IOException;
import java.lang.management.ManagementFactory;

import javax.ejb.embeddable.EJBContainer;
import javax.management.InstanceAlreadyExistsException;
import javax.management.MBeanRegistrationException;
import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.NotCompliantMBeanException;
import javax.management.ObjectName;
import javax.naming.NamingException;

import org.apache.log4j.Logger;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 * The Class ConfigurationTest.
 * 
 * @author Alexis Berrio
 * @version 1.0
 * @since 23/01/2015 12:01:16 PM 2015
 */
public class PluginConfigurationTest {

	/**
	 * This attribute will store an instance of log4j for
	 * PluginConfigurationTest class.
	 */
	private static final transient Logger LOGGER = Logger.getLogger(PluginConfigurationTest.class);

	/** Constant that determine the test package. */
	private static final String TEST_PACKAGE = "subscriber.SubscriberACLPolicyWhiteList";

	/** Attribute that determine the ejb container for test. */
	private static EJBContainer _ejbContainer;

	/**
	 * Attribute that determine the object reference RMI for plugin
	 * configurations.
	 */
	private PluginConfigurationRemote _pluginConfigurationRemote;

	/**
	 * Starts and creates the EJB container.
	 * 
	 * @throws NamingException
	 *             the naming exception
	 */
	@BeforeClass
	public static void startTheContainer() throws NamingException {
		_ejbContainer = EJBContainer.createEJBContainer();
	}

	/**
	 * Método que permite obtener contexto de la configuración del plugin.
	 *
	 * @throws NamingException
	 *             the naming exception.
	 * @throws IOException
	 *             the exception throw when the file is not found.
	 */
	@Before
	public void lookupEJB() throws NamingException, IOException {
		final Object object = _ejbContainer
				.getContext()
				.lookup("java:global/PluginConfiguration/PluginConfiguration!hn.com.tigo.josm.common.interfaces.PluginConfigurationRemote");
		assertTrue(object instanceof PluginConfigurationRemote);
		_pluginConfigurationRemote = (PluginConfigurationRemote) object;
	}

	/**
	 * Test method for get the configuration at plugin
	 * SubscriberACLPolicyConfig.
	 */
	@Test
	public void test() {

		SubscriberACLPolicyConfig response = null;

		try {
			response = (SubscriberACLPolicyConfig) _pluginConfigurationRemote.getConfiguration(TEST_PACKAGE,
					"test");
		} catch (GatewayPolicyException e) {
			LOGGER.error("Error loading config", e);
		}

		assertTrue(response.getListType() != null);

	}

	/**
	 * Test method to visualize the behavior of jmx exposed for this project.
	 * 
	 * @author Harold Castillo
	 * @since 2/02/2015 03:17:31 PM
	 */
	@Test
	public void testJMX() {

		try {
			final PluginConfigurationCache pluginConfigurationCache = PluginConfigurationCache.getInstance();
			_pluginConfigurationRemote.getConfiguration(TEST_PACKAGE, "test");

			final PluginConfigurationMonitoring pluginConfigurationMonitoring = new PluginConfigurationMonitoring();
			final MBeanServer mBeanServer = ManagementFactory.getPlatformMBeanServer();
			final ObjectName objectName = new ObjectName("org.javalobby.tnt.jmx:type=PluginMonitoringMXBean");
			mBeanServer.registerMBean(pluginConfigurationMonitoring, objectName);

			LOGGER.info("Size of map before ".concat(String.valueOf(pluginConfigurationCache
					.getPluginConfigurationPolicyMap().size())));

			pluginConfigurationMonitoring.removePolicy(TEST_PACKAGE);

			LOGGER.info("Size of map after ".concat(String.valueOf(pluginConfigurationCache
					.getPluginConfigurationPolicyMap().size())));

			// Reset data cache
			pluginConfigurationMonitoring.resetPolicies();

		} catch (MalformedObjectNameException | InstanceAlreadyExistsException | MBeanRegistrationException
				| NotCompliantMBeanException | GatewayPolicyException e) {
			LOGGER.error("Failed test JMX", e);
		}

	}

}
