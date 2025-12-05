package hn.com.tigo.josm.calllocking.driver.test;

import javax.ejb.embeddable.EJBContainer;

import hn.com.tigo.josm.calllocking.driver.core.CallLockingDriver;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;

/**
 * AbstractTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 27/08/2018 10:26:57 AM 2018
 */
public abstract class AbstractTest {

	/** Attribute that determine container. */
	protected static EJBContainer container;

	/** Attribute that determine driver. */
	protected CallLockingDriver driver;

	/**
	 * Instantiates a new abstract test.
	 */
	public AbstractTest() {
		container = EjbContainerContext.INSTANCE.getContainer();
		driver = new CallLockingDriver("10.11.204.135", 31114, "userwebserver", "T1g0#17RA");
	}

	/**
	 * Imprimir.
	 *
	 * @param response
	 *            the response
	 */
	protected void imprimir(final TaskResponseType response) {
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
		System.out.println(response.getParameters().getParameter().get(0).getName());
		System.out.println(response.getParameters().getParameter().get(0).getValue());
		System.out.println(response.getParameters().getParameter().get(1).getName());
		System.out.println(response.getParameters().getParameter().get(1).getValue());

	}

}
