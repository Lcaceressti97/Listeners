package hn.com.tigo.test;


import javax.ejb.embeddable.EJBContainer;


/**
 * This class instantiates the object driver for the Tigo API task
 * tests.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @see
 * @since 10/10/2018
 */
public abstract class AbstractTest {

	/** The container. */
	protected static EJBContainer container;

	/**
	 * Instantiates a new abstract test.
	 *
	 * @throws Exception
	 *             the exception
	 */
	public AbstractTest() throws Exception {
		container = EjbContainerContext.INSTANCE.getContainer();
	}

}
