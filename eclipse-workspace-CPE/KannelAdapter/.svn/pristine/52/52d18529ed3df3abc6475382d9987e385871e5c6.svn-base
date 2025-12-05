package hn.com.tigo.josm.orchestrator.adapter.kannel.test;

import javax.ejb.embeddable.EJBContainer;

import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.orchestrator.adapter.kannel.KannelAdapter;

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

	/** Attribute that determine kannelAdapter. */
	protected static KannelAdapter kannelAdapter;

	/** Attribute that determine kannelSendSMSTask. */
	protected Task kannelSendSMSTask;
	
	protected Task kannelSendSMSMockTask;

	/**
	 * Instantiates a new abstract test.
	 *
	 * @throws Exception
	 *             the exception
	 */
	public AbstractTest() throws Exception {
		container = EjbContainerContext.INSTANCE.getContainer();
		kannelAdapter = (KannelAdapter) AbstractTest.getContainer().getContext()
				.lookup("java:global/KannelAdapter/KannelAdapter");
		kannelSendSMSTask = (Task) AbstractTest.getContainer().getContext()
				.lookup("java:global/KannelAdapter/KannelSendSMSTask!hn.com.tigo.josm.common.adapter.task.Task");
		kannelSendSMSMockTask = (Task) AbstractTest.getContainer().getContext()
				.lookup("java:global/KannelAdapter/KannelSendSMSMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	/**
	 * Method responsible to gets the container.
	 *
	 * @return the container
	 */
	public static EJBContainer getContainer() {
		return container;
	}

}
