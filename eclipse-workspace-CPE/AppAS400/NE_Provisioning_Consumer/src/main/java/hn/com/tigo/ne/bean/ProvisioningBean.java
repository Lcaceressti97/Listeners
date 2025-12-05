/* (c) 2006-2014 Oracle.  All rights reserved. */
package hn.com.tigo.ne.bean;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.ede.api.RunnableBean;
import com.bea.wlevs.ede.api.StreamSink;
import com.tigo.josm.gateway.services.order.orderresponse.v1.OrderResponse;

import hn.com.tigo.ne.as400.configuration.As400AgentConfiguration;
import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.common.exceptions.NotificationEngineException;
import hn.com.tigo.ne.common.utils.ConfigurationService;
import hn.com.tigo.ne.cpe.controller.Driver;
import hn.com.tigo.ne.jmx.events.PerformanceEvent;
import hn.com.tigo.ne.jmx.monitoring.NotificationManager;

/**
 * This class has the methods of obtaining messages from the queue and execution
 * to CPE.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com /> Gary
 *         Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 09-04-2018 04:22:33 PM 2018
 */
public class ProvisioningBean implements StreamSink, RunnableBean {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(ProvisioningBean.class);

	/** Attribute that determine a Constant of COMPONENT. */
	private static final String COMPONENT = "ProvisioningConsumer";

	/** Attribute that determine conf. */
	private final As400AgentConfiguration conf;

	/** Attribute that determine performanceEvent. */
	private final PerformanceEvent performanceEvent;

	/** Attribute that determine notificationManager. */
	private NotificationManager notificationManager;

	/** Attribute that determine messageHandler. */
	private MessageHandler messageHandler = new MessageHandler();

	/** Attribute that determine suspended. */
	private boolean suspended = false;

	/**
	 * Instantiates a new provisioning bean.
	 */
	public ProvisioningBean() {
		this.conf = ConfigurationService.getProvisioningAgentConfiguration();
		this.performanceEvent = new PerformanceEvent();
		this.performanceEvent.setComponent(COMPONENT);
		this.performanceEvent.setObjectName(COMPONENT);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.bea.wlevs.ede.api.StreamSink#onInsertEvent(java.lang.Object)
	 */
	public void onInsertEvent(Object event) {
		if (event instanceof As400Event) {
			final As400Event as400Event = (As400Event) event;
			accessMessage(as400Event, this.notificationManager);

		}
	}

	/**
	 * Access message.
	 *
	 * @param as400Event
	 *            the as 400 event
	 * @param notificationManager
	 *            the notification manager
	 */
	public void accessMessage(As400Event as400Event, NotificationManager notificationManager) {

		if (!this.suspended) {
			messageHandler.messageProvisioning(as400Event, notificationManager);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Runnable#run()
	 */
	@Override
	public void run() {

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.bea.wlevs.ede.api.SuspendableBean#suspend()
	 */
	@Override
	public void suspend() throws Exception {

		LOGGER.info("Stopped Consumer Provisioning");
		this.suspended = true;
	}

	/**
	 * Event add.
	 *
	 * @param as400Event
	 *            the as 400 event
	 * @param notificationManager
	 *            the notification manager
	 * @return the string
	 */
	public void executeEvent(As400Event as400Event, NotificationManager notificationManager) {

		final long timeInit = System.currentTimeMillis();
		try {

			final OrderResponse response = new Driver(this.conf, as400Event).executeSingleDriver();

			if (response != null) {
				LOGGER.info("Order processed.");
				LOGGER.info("Response code :: " + response.getCode());
				LOGGER.info("Response description :: " + response.getMessage());
			}
			this.performanceEvent.setResult(true, System.currentTimeMillis() - timeInit);
		} catch (NotificationEngineException e) {
			this.performanceEvent.setResult(false, System.currentTimeMillis() - timeInit);
			LOGGER.error(e.getMessage(), e);
		} finally {
			notificationManager.receiveEvent(performanceEvent);
			LOGGER.info("TPS " + COMPONENT + " :: "
					+ notificationManager.getTPS(performanceEvent.getComponent(), performanceEvent.getObjectName()));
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
