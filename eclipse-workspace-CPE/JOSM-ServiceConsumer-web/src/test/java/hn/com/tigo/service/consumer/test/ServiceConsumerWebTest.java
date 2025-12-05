package hn.com.tigo.service.consumer.test;

import java.util.Properties;

import javax.ejb.embeddable.EJBContainer;
import javax.naming.NamingException;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;

/**
 * ServiceConsumerTest.
 *
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 3/05/2016 09:57:12 AM 2016
 */
public class ServiceConsumerWebTest {

	/**
	 * Attribute that determine the ejb container.
	 */
	private static EJBContainer ejbContainer;

	private static final String VERSION = "-1.0.0";
	// private static final String VERSION = "";

	private static NexusServiceEjb nexus;

	/**
	 * Instantiates a new service consumer test.
	 */
	public ServiceConsumerWebTest() {

	}

	/**
	 * Sets the up before class.
	 *
	 * @throws NamingException
	 *             the naming exception
	 */
	@BeforeClass
	public static void setUpBeforeClass() throws NamingException {
		final Properties prop = new Properties();
		ejbContainer = EJBContainer.createEJBContainer(prop);
	}

	/**
	 * Test.
	 */
	@Test
	public void test() {

		try {
			nexus = (NexusServiceEjb) ejbContainer.getContext()
					.lookup("java:global/JOSM-ServiceConsumer-ejb" + VERSION + "/NexusServiceEjb!hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb");
		} catch (NamingException e) {
			e.printStackTrace();
		}

		new Message(ejbContainer, VERSION, nexus).executeTests();
		new ProductMessage(ejbContainer, VERSION, nexus).executeTests();
		new Param(ejbContainer, VERSION, nexus).executeTests();
		new ProductParam(ejbContainer, VERSION, nexus).executeTests();
		new Policy(ejbContainer, VERSION, nexus).executeTests();
		new PolicyInstance(ejbContainer, VERSION, nexus).executeTests();
		new ProductPolicyInstance(ejbContainer, VERSION, nexus).executeTests();
		new ProductFamily(ejbContainer, VERSION, nexus).executeTests();
		new Converters(ejbContainer).executeTests();
		new Bpmn(ejbContainer, VERSION, nexus).executeTests();
		new DataTransfer(ejbContainer, VERSION, nexus).executeTests();
		new Product(ejbContainer, VERSION, nexus).executeTests();

	}

	/**
	 * Tear down after class.
	 */
	@AfterClass
	public static void tearDownAfterClass() {

		if (ejbContainer != null) {
			ejbContainer.close();
		}

	}
}
