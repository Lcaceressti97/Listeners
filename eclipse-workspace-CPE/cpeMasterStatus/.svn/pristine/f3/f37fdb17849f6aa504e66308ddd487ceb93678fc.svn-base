package hn.com.tigo.josm.orchestrator.adapter.ms.test;

import java.util.UUID;

import javax.ejb.embeddable.EJBContainer;

import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.orchestrator.adapter.ms.CpeMasterStatusAdapter;

/**
 * The class AbstractTest contains the <Usage of this class> for PromotionEngine
 * project.
 *
 * @author Gary Gonzalez Zepeda <ggzepeda@latam.stefanini.com/>
 * @version 1.0.0
 * @since Feb 11, 2017
 */
public abstract class AbstractTest {

	/** The container. */
	private static EJBContainer container;

	/** Attribute that determine a Constant of TRANSACTION. */
	protected static final String TRANSACTION = UUID.randomUUID().toString();

	/** Attribute that determine task. */
	protected Task task;
	
	/** Attribute that determine adapter. */
	protected CpeMasterStatusAdapter adapter;

	/**
	 * Instantiates a new abstract test.
	 *
	 * @param jndi the jndi
	 * @throws Exception             the exception
	 */
	public AbstractTest(final String jndi) throws Exception {
		container = EjbContainerContext.INSTANCE.getContainer();
		task = (Task) container.getContext().lookup(jndi);
		adapter = (CpeMasterStatusAdapter) container.getContext().lookup("java:global/cpeMasterStatus-ejb/MasterStatusAdapter");
	}

	/**
	 * Gets the parameter type.
	 *
	 * @param name the name
	 * @param value the value
	 * @return the parameter type
	 */
	protected ParameterType getParameterType(final String name, final String value) {
		final ParameterType pt = new ParameterType();
		pt.setName(name);
		pt.setValue(value);
		return pt;
	}
	
	public abstract TaskRequestType geTaskRequestType();

	/**
	 * Method responsible to gets the container.
	 *
	 * @return the container
	 */
	public static EJBContainer getContainer() {
		return container;
	}

}
