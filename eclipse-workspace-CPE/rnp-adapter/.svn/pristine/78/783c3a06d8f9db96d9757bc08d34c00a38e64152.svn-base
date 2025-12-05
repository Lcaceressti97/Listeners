package hn.com.tigo.josm.orchestrator.adapter.rnp;

import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.task.Task;


/**
 * AbstractTest.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 2.0.0
 * @see 
 * @since 01-09-2019 04:00:34 PM 2019
 */
public abstract class AbstractTest {

	
	/** Attribute that determine a Constant of LOGGER. */
	protected static final Logger LOGGER = Logger.getLogger(AbstractTest.class);

	/** Attribute that determine container. */
	protected static EJBContainer container;

	/** Attribute that determine task. */
	protected Task task;

	/** Attribute that determine RnpAdapter singleton. */
	protected RnpAdapter rnpAdapter;


	/**
	 * Instantiates a new abstract test.
	 *
	 * @param jndi
	 *            the jndi
	 * @throws Exception
	 *             the exception
	 */
	public AbstractTest(final String jndi) throws Exception {
		container = EjbContainerContext.INSTANCE.getContainer();
		rnpAdapter = (RnpAdapter) container.getContext().lookup("java:global/rnp-adapter/RnpAdapter!hn.com.tigo.josm.orchestrator.adapter.rnp.RnpAdapter");
		task = (Task) container.getContext().lookup(jndi);
	}
}
