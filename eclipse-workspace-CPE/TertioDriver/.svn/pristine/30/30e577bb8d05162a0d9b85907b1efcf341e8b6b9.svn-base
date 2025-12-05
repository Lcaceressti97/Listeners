package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.test;

import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.core.TertioDriver;

/**
 * AbstractTest.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 
 * @see 
 * @since 05-23-2019 02:32:24 PM 2019
 */
public class AbstractTest {

	/** Attribute that determine container. */
	protected static EJBContainer container;

	/** Attribute that determine driver. */
	protected static TertioDriver driver;

	/** Attribute that determine a Constant of LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractTest.class);
	
	/** Attribute that determine endpoint. */
	final String ip = "http://192.168.7.10:21550/ServiceRequestResponse";

	/**
	 * Instantiates a new abstract test.
	 *
	 * @throws AdapterException the adapter exception
	 */
	public AbstractTest() throws AdapterException {
		container = EjbContainerContext.INSTANCE.getContainer();
		driver = new TertioDriver(ip);
	}

}
