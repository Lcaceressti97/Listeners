package hn.com.tigo.ne.bean;

import hn.com.tigo.ne.as400.configuration.AS400Config;
import hn.com.tigo.ne.common.utils.ConfigurationService;
import hn.com.tigo.ne.jmx.events.PerformanceEvent;
import hn.com.tigo.ne.jmx.monitoring.NotificationManager;

/**
 * AbstractForwarder.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 12/06/2018 07:48:04 AM 2018
 */
public abstract class AbstractForwarder {

	/** Attribute that determine conf. */
	protected final AS400Config aS400Config;

	/** Attribute that determine performanceEvent. */
	protected final PerformanceEvent performanceEvent;

	/** Attribute that determine notificationManager. */
	protected NotificationManager notificationManager;

	/**
	 * Instantiates a new abstract forwarder.
	 */
	public AbstractForwarder() {
		this.aS400Config = ConfigurationService.getAS400Config();
		this.performanceEvent = new PerformanceEvent();
	}

	/**
	 * Gets the notification manager.
	 *
	 * @return the notification manager
	 */
	public NotificationManager getNotificationManager() {
		return notificationManager;
	}

	/**
	 * Sets the notification manager.
	 *
	 * @param notificationManager
	 *            the new notification manager
	 */
	public void setNotificationManager(NotificationManager notificationManager) {
		this.notificationManager = notificationManager;
	}
}
