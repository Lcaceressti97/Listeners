package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.test;

import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.ZeroBalanceDriver;

/**
 * This class instantiates the object driver for the Zero Balance Driver task tests.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 2.0.0
 * @see 
 * @since 16/07/2018 05:55:03 PM 2018
 */
public class AbstractTest {
	
	protected static EJBContainer container;

	/** Attribute that determine driver. */
	protected static ZeroBalanceDriver driver;

	/** Attribute that determine a Constant of LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractTest.class);
	
	/**
	 * Instantiates a new abstract test.
	 */
	public AbstractTest() {
		container = EjbContainerContext.INSTANCE.getContainer();
		driver = new ZeroBalanceDriver("https://testapi.tigo.com.hn/ZBPGateway/zbpgw/api/v1/{{action}}/{{method}}{{parameters}}");
	}

}
