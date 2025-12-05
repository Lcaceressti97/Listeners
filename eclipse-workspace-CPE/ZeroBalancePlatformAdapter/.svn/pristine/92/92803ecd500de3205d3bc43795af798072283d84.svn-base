package hn.com.tigo.josm.orchestrator.adapter.zerobalance;

import java.util.UUID;
import javax.ejb.embeddable.EJBContainer;
import org.apache.log4j.Logger;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.EjbContainerContext;

/**
 * This class instantiates the object driver for the Zero Balance Adapter task
 * tests.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 2.0.0
 * @see
 * @since 17/07/2018 08:03:23 AM 2018
 */
public class AbstractTest {

	/** Attribute that determine a Constant of LOGGER. */
	protected static final Logger LOGGER = Logger.getLogger(AbstractTest.class);

	/** Attribute that determine container. */
	protected static EJBContainer container;

	/** Attribute that determine task. */
	protected Task task;

	/** Attribute that determine zeroBalanceAdapter. */
	protected ZeroBalanceAdapter zeroBalanceAdapter;

	/** Attribute that determine a Constant of transactionId. */
	protected static final String transactionId = UUID.randomUUID().toString();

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
		zeroBalanceAdapter = (ZeroBalanceAdapter) container.getContext().lookup(
				"java:global/ZeroBalancePlatformAdapter/ZeroBalanceAdapter!hn.com.tigo.josm.orchestrator.adapter.zerobalance.ZeroBalanceAdapter");
		task = (Task) container.getContext().lookup(jndi);
	}

	/**
	 * Generate transaction.
	 *
	 * @return the string
	 */
	protected String generateTransaction() {
		return UUID.randomUUID().toString();
	}

}
