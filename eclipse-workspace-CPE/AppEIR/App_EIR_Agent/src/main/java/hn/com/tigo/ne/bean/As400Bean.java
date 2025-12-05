/* (c) 2006-2014 Oracle.  All rights reserved. */
package hn.com.tigo.ne.bean;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.ede.api.StreamSink;

import hn.com.tigo.ne.as400.cassandra.CassandraServices;
import hn.com.tigo.ne.as400.exceptions.AS400ServiceException;
import hn.com.tigo.ne.common.exceptions.NotificationEngineException;
import hn.com.tigo.ne.common.nevents.EirEvent;
import hn.com.tigo.ne.jmx.events.PerformanceEvent;
import hn.com.tigo.ne.jmx.monitoring.NotificationManager;
import hn.com.tigo.ne.validator.EirValidator;

/**
 * As400Bean.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 16/03/2018 05:16:53 PM 2018
 */
public class As400Bean implements StreamSink {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(As400Bean.class);

	/** Attribute that determine a Constant of COMPONENT. */
	private static final String COMPONENT = "EirAgent";

	/** Attribute that determine performanceEvent. */
	private final PerformanceEvent performanceEvent;

	/** Attribute that determine notificationManager. */
	private NotificationManager notificationManager;

	/**
	 * Instantiates a new as 400 bean.
	 */
	public As400Bean() {
		this.performanceEvent = new PerformanceEvent();
		this.performanceEvent.setComponent(COMPONENT);
		this.performanceEvent.setObjectName(COMPONENT);
	}

	/* (non-Javadoc)
	 * @see com.bea.wlevs.ede.api.StreamSink#onInsertEvent(java.lang.Object)
	 */
	public void onInsertEvent(Object event) {
		if (event instanceof EirEvent) {
			final EirEvent eirEvent = (EirEvent) event;
			final long timeInit = System.currentTimeMillis();
			try {
				EirValidator.validateJson(eirEvent);
				EirValidator.validateLength(eirEvent);
				final String data = new EirPipeConverter().getEirPipe(eirEvent);
				new As400Driver().writeQueue(data);
				this.performanceEvent.setResult(true, System.currentTimeMillis() - timeInit);	
				CassandraServices.updateTransaction(0, "Operation Successful", "", eirEvent.getTransactionId());
			} catch (AS400ServiceException | NotificationEngineException e) {
				this.performanceEvent.setResult(false, System.currentTimeMillis() - timeInit);
				LOGGER.error(e.getMessage(), e);
				CassandraServices.updateTransaction(-2, e.getMessage(), "", eirEvent.getTransactionId());
			} finally {
				this.notificationManager.receiveEvent(performanceEvent);
				LOGGER.info("TPS " + COMPONENT + " :: " + notificationManager.getTPS(performanceEvent.getComponent(),
						performanceEvent.getObjectName()));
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
