package hn.com.tigo.josm.monitor.listener;

import hn.com.tigo.josm.common.cache.JOSMMonitoringListenerCache;
import hn.com.tigo.josm.common.dto.ConfigurationListener;
import hn.com.tigo.josm.common.exceptions.BrokerException;
import hn.com.tigo.josm.common.exceptions.ConfigurationException;
import hn.com.tigo.josm.common.interfaces.BrokerRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.jmx.NotificationConstant;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.monitor.jmx.MonitoringManager;

import java.util.Calendar;

import javax.enterprise.inject.Default;
import javax.management.AttributeChangeNotification;
import javax.management.Notification;
import javax.management.NotificationListener;

import org.apache.log4j.Logger;

/**
 * The listener interface for receiving notification for JMX.
 *
 * @author harold.castillo
 * @version 1.0
 * @since October 17, 2016 2:28:48 PM
 */
@Default
public class NotificationListenerImpl implements NotificationListener {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(MonitoringManager.class);

	/** Attribute that determine listenerCache instance as Singleton pattern. */
	private static JOSMMonitoringListenerCache listenerCache = JOSMMonitoringListenerCache.getInstance();

	/**
	 * Construct method that instantiates a new notification listener impl.
	 */
	public NotificationListenerImpl() {
		LOGGER.info("Init NotificationListenerImpl");
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * javax.management.NotificationListener#handleNotification(javax.management
	 * .Notification, java.lang.Object)
	 */
	@Override
	public void handleNotification(final Notification notification, final Object handback) {

		ConfigurationListener configuration = null;

		try {

			configuration = listenerCache.getConfiguration(notification.getSource().toString());

			if (configuration != null && notification instanceof AttributeChangeNotification) {

				final Calendar deltaTime = Calendar.getInstance();
				deltaTime.setTime(configuration.getLastExecution());
				deltaTime.add(Calendar.MILLISECOND, configuration.getDeltaTimeMillis());

				if (deltaTime.after(Calendar.getInstance())) {

					final AttributeChangeNotification acn = (AttributeChangeNotification) notification;

					if (acn.getAttributeName().equals(NotificationConstant.FAILED)) {

						if (configuration.getCounter().get() >= configuration.getThreshold()) {
							final BrokerRemote brokerRemote = ServiceLocator.getInstance().getService(InterfaceFactory.BROKER_REMOTE_JNDI);
							brokerRemote.changeStatusProduct(configuration.getProductId(), EnumOrderType.valueOf(configuration.getOrderType()), false);
							configuration.reset();
						} else {
							configuration.getCounter().incrementAndGet();
						}
					} else {
						configuration.getCounter().set(NotificationConstant.INITIAL_VALUE);
					}

				} else {
					configuration.reset();
				}
			}

		} catch (ConfigurationException | BrokerException | ServiceLocatorException e) {
			LOGGER.warn(e.getMessage(), e);
			if (configuration != null) {
				configuration.reset();
			}
		}

	}

	/**
	 * Gets the listener cache.
	 *
	 * @return the listener cache
	 */
	public static JOSMMonitoringListenerCache getListenerCache() {
		return listenerCache;
	}

}
