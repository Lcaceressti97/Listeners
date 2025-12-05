package hn.com.tigo.ne.bean;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.ede.api.StreamSink;

import hn.com.tigo.ne.as400.cassandra.CassandraServices;
import hn.com.tigo.ne.as400.configuration.AS400Config;
import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.common.exceptions.NotificationEngineException;
import hn.com.tigo.ne.common.jms.CustomQueue;
import hn.com.tigo.ne.common.utils.ConfigurationService;
import hn.com.tigo.ne.jmx.events.PerformanceEvent;
import hn.com.tigo.ne.jmx.monitoring.NotificationManager;

/**
 * CpeGateway.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 7/05/2018 03:02:56 PM 2018
 */
public class AmsysGateway implements StreamSink {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(AmsysGateway.class);

	/** Attribute that determine conf. */
	private final AS400Config aS400Config;

	/** Attribute that determine performanceEvent. */
	private final PerformanceEvent performanceEvent;

	/** Attribute that determine notificationManager. */
	private NotificationManager notificationManager;

	/**
	 * Instantiates a new as 400 bean.
	 */
	public AmsysGateway() {
		this.aS400Config = ConfigurationService.getAS400Config();
		this.performanceEvent = new PerformanceEvent();
		this.performanceEvent.setComponent(AmsysGateway.class.getSimpleName());
		this.performanceEvent.setObjectName(AmsysGateway.class.getSimpleName());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.bea.wlevs.ede.api.StreamSink#onInsertEvent(java.lang.Object)
	 */
	public void onInsertEvent(Object event) {
		if (event instanceof As400Event) {
			final long timeInit = System.currentTimeMillis();
			final As400Event as400Event = (As400Event) event;
			try {
				final CustomQueue queue = new CustomQueue(this.aS400Config, "as400");
				queue.onInsertEvent(as400Event);
				CassandraServices.createTransaction(as400Event);
				this.performanceEvent.setResult(true, System.currentTimeMillis() - timeInit);
				LOGGER.info("Transaction processed successfully.");
			} catch (Exception e) {
				if (e instanceof NotificationEngineException) {
					this.performanceEvent.setResult(false, System.currentTimeMillis() - timeInit);
				}
				LOGGER.error(e.getMessage(), e);
			} finally {
				this.notificationManager.receiveEvent(performanceEvent);
				LOGGER.info("TPS " + AmsysGateway.class.getSimpleName() + " :: " + notificationManager
						.getTPS(performanceEvent.getComponent(), performanceEvent.getObjectName()));
			}

		}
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
