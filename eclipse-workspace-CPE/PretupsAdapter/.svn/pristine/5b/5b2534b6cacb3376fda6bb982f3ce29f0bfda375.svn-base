package hn.com.tigo.josm.orchestrator.pretups.test;

import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.orchestrator.adapter.pretups.PretupsAdapter;


/**
 * AbstractTest.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 2.0.0
 * @see 
 * @since 01-09-2019 04:00:34 PM 2019
 */
public class AbstractTest {

	
	/** Attribute that determine a Constant of LOGGER. */
	protected static final Logger LOGGER = Logger.getLogger(AbstractTest.class);

	/** Attribute that determine container. */
	protected static EJBContainer container;

	/** Attribute that determine task. */
	protected Task task;

	/** Attribute that determine zeroBalanceAdapter. */
	protected PretupsAdapter pretupsAdapter;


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
		pretupsAdapter = (PretupsAdapter) container.getContext().lookup(
				"java:global/PretupsAdapter/PretupsAdapter!hn.com.tigo.josm.orchestrator.adapter.pretups.PretupsAdapter");
		task = (Task) container.getContext().lookup(jndi);
	}
}
