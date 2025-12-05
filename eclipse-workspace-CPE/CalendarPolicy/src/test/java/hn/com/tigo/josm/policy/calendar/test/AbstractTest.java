package hn.com.tigo.josm.policy.calendar.test;

import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.interfaces.GatewayPolicyRemote;

/**
 * This class instantiates the object driver for the Zero Balance Adapter task
 * tests.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 2.0.0
 * @see
 * @since 17/07/2018 08:03:23 AM 2018
 */
public class AbstractTest {

	/** Attribute that determine a Constant of LOGGER. */
	protected static final Logger LOGGER = Logger.getLogger(AbstractTest.class);

	/** Attribute that determine container. */
	protected static EJBContainer container;

	/** Attribute that determine calendarPolicy. */
	protected GatewayPolicyRemote calendarPolicy;

	/**
	 * Instantiates a new abstract test.
	 *
	 * @param jndi
	 *            the jndi
	 * @throws Exception
	 *             the exception
	 */
	public AbstractTest() throws Exception {
		container = EjbContainerContext.INSTANCE.getContainer();
		calendarPolicy = (GatewayPolicyRemote) container.getContext().lookup(
				"java:global/CalendarPolicy/CalendarPolicyImpl!hn.com.tigo.josm.common.interfaces.GatewayPolicyRemote");
	}

}
