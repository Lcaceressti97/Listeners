package hn.com.tigo.josm.monitor.test;

import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.interfaces.MonitoringListenerCacheMXBean;
import hn.com.tigo.josm.common.interfaces.MonitoringManagerLocal;
import hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote;

/**
 * The class AbstractTest contains the <Usage of this class> for PromotionEngine
 * project.
 *
 * @author Gary Gonzalez Zepeda <ggzepeda@latam.stefanini.com/>
 * @version 1.0.0
 * @since Feb 11, 2017
 */
public abstract class AbstractTest {

	/** The Constant LOGGER. */
	protected static final Logger LOGGER = Logger.getLogger(AbstractTest.class);

	/** Attribute that determine a Constant of COMPONENT. */
	protected static final String COMPONENT = "MonitoringManagerTest";

	/** The Constant OBJECT_NAME. */
	protected static final String OBJECT_NAME = "Product_21_PURCHASE";

	/** The container. */
	protected static EJBContainer container;

	/** The monitoring listener cache MX bean. */
	protected static MonitoringListenerCacheMXBean monitoringListenerCacheMXBean;

	/** The monitoring manager local. */
	protected static MonitoringManagerLocal monitoringManagerLocal;

	/** The monitoring manager remote. */
	protected static MonitoringManagerRemote monitoringManagerRemote;

	/**
	 * Instantiates a new abstract test.
	 *
	 * @throws Exception
	 *             the exception
	 */
	public AbstractTest() throws Exception {
		container = EjbContainerContext.INSTANCE.getContainer();
		monitoringListenerCacheMXBean = (MonitoringListenerCacheMXBean) container.getContext()
				.lookup("java:global/MonitoringManager/NotificationListenerCacheManager");
		monitoringManagerLocal = (MonitoringManagerLocal) container.getContext().lookup("java:global/MonitoringManager/MonitoringManager");
		monitoringManagerRemote = (MonitoringManagerRemote) container.getContext().lookup("java:global/MonitoringManager/MonitoringManagerExternal");
	}

}
