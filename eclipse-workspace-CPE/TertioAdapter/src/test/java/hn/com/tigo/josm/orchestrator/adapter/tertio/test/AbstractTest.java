package hn.com.tigo.josm.orchestrator.adapter.tertio.test;

import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.orchestrator.adapter.tertio.core.TertioAdapter;

/**
 * AbstractTest.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 
 * @see 
 * @since 05-23-2019 02:41:56 PM 2019
 */
public class AbstractTest {

	/** Attribute that determine container. */
	protected static EJBContainer container;


	/** Attribute that determine tertioAdapter. */
	protected static TertioAdapter tertioAdapter;

	/** Attribute that determine task. */
	protected Task task;

	/** Attribute that determine a Constant of LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractTest.class);

	/**
	 * Instantiates a new abstract test.
	 *
	 * @param jndi the jndi
	 * @throws Exception the exception
	 */
	public AbstractTest(final String jndi) throws Exception {
		container = EjbContainerContext.INSTANCE.getContainer();
		tertioAdapter = (TertioAdapter) container.getContext().lookup(
				"java:global/TertioAdapter/TertioAdapter!hn.com.tigo.josm.orchestrator.adapter.tertio.core.TertioAdapter");
		task = (Task) container.getContext().lookup(jndi);
	}

}
