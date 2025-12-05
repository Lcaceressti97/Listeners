package hn.com.tigo.josm.orchestrator.adapter.notify.test;

import java.util.UUID;

import javax.ejb.embeddable.EJBContainer;
import javax.naming.NamingException;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.orchestrator.adapter.notify.NotifyAdapter;

/**
 * AbstractTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 10/05/2018 03:36:45 PM 2018
 */
public abstract class AbstractTest {
	
	/** The Constant LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractTest.class);

	/** Attribute that determine a Constant of TRANSACTION. */
	protected static final String TRANSACTION = UUID.randomUUID().toString();

	/** The container. */
	protected static EJBContainer container;

	/** Attribute that determine task. */
	protected Task task;

	/** Attribute that determine adapter. */
	protected NotifyAdapter adapter;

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
		task = (Task) container.getContext().lookup(jndi);
		adapter = (NotifyAdapter) container.getContext().lookup("java:global/NotifyAdapter/NotifyAdapter");
	}

	/**
	 * Gets the task.
	 *
	 * @return the task
	 * @throws NamingException
	 *             the naming exception
	 */
	protected Task getTask() throws NamingException {
		return task;
	}

	/**
	 * Gets the parameter type.
	 *
	 * @param name
	 *            the name
	 * @param value
	 *            the value
	 * @return the parameter type
	 */
	protected ParameterType getParameterType(final String name, final String value) {
		final ParameterType pt = new ParameterType();
		pt.setName(name);
		pt.setValue(value);
		return pt;
	}

	/**
	 * Get task request type.
	 *
	 * @return the task request type
	 */
	public abstract TaskRequestType getTaskRequestType();
}
