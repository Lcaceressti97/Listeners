package hn.com.tigo.ne.bean;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hn.com.tigo.ne.as400.configuration.AS400Config;
import hn.com.tigo.ne.as400.configuration.ConfigurationUtil;
import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.common.utils.ConfigurationService;
import hn.com.tigo.ne.jmx.events.PerformanceEvent;
import hn.com.tigo.ne.jmx.monitoring.NotificationManager;
import redis.clients.jedis.Jedis;

/**
 *  This class manages the sending of messages in both Redis and CPE.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 
 * @see 
 * @since 09-18-2018 01:34:10 PM 2018
 */
public class MessageHandler {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(MessageHandler.class);
	
	/** Attribute that determine a Constant of COMPONENT. */
	private static final String COMPONENT = "ProvisioningConsumer";
	
	/** Attribute that determine configurationUtil. */
	private ConfigurationUtil configurationUtil;
	
	/** Attribute that determine aS400Config. */
	private AS400Config aS400Config;

	/** Attribute that determine performanceEvent. */
	private final PerformanceEvent performanceEvent;
	
	/**
	 * Instantiates a new message handler.
	 */
	public MessageHandler() {
	
		this.aS400Config = ConfigurationService.getAS400Config();
		this.configurationUtil = ConfigurationService.getConfiguration();
		this.performanceEvent = new PerformanceEvent();
		this.performanceEvent.setComponent(COMPONENT);
		this.performanceEvent.setObjectName(COMPONENT);
	}

	/**
	 * Message provisioning.
	 *
	 * @param as400Event the as 400 event
	 * @param notificationManager 
	 */
	public void messageProvisioning(As400Event as400Event, NotificationManager notificationManager) {

		final ProvisioningConsumer provisioningConsumer = new ProvisioningConsumer(as400Event);
		String eventPro, value, subEvent, transactionId, subscriber;

		eventPro = provisioningConsumer.getEvent();
		value = provisioningConsumer.getPaso();
		subEvent = provisioningConsumer.getSubEvent();
		transactionId = provisioningConsumer.getTransactionId();
		subscriber = provisioningConsumer.getSubscriber();

		if (value == null || value.equals("")) {
			LOGGER.error("Priority value can not be null");
		} else {
			final ProcessorRedis processorRedis = new ProcessorRedis();
			final Jedis timeAlive = new Jedis(this.configurationUtil.getAddress(),
					Integer.parseInt(this.configurationUtil.getPort()));

			timeAlive.select(1);
			if (!timeAlive.exists(transactionId) || timeAlive.get(transactionId)==null) {

				String timeMessage = processorRedis.timerMessage();
				timeAlive.set(transactionId,
						subscriber + "-" + eventPro + "-" + subEvent + "/" + value + "/" + timeMessage);
				timeAlive.expire(transactionId,
						Integer.parseInt(String.valueOf(this.configurationUtil.getTimeQueue())) / 1000);
			}
			timeAlive.close();
			processorRedis.responseEvent(subscriber, transactionId, eventPro, subEvent, value, as400Event,
					this.aS400Config, notificationManager);
		}

	}


}
