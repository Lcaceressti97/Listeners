package hn.com.tigo.ne.bean;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hn.com.tigo.ne.as400.configuration.AS400Config;
import hn.com.tigo.ne.as400.configuration.ConfigurationUtil;
import hn.com.tigo.ne.as400.configuration.ExclusionEvents;
import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.common.exceptions.NotificationEngineException;
import hn.com.tigo.ne.common.jms.CustomQueue;
import hn.com.tigo.ne.common.utils.ConfigurationService;
import hn.com.tigo.ne.jmx.monitoring.NotificationManager;
import redis.clients.jedis.Jedis;

/**
 * This class executes and validates the messages that are saved in Redis before
 * being passed to CPE.
 *
 * @author Cindy Sarahi Lopez Argueta <mailto:csargueta@stefanini.com /> Yuny
 *         Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version
 * @see
 * @since 09-07-2018 08:57:24 AM 2018
 */
public class ProcessorRedis {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(ProcessorRedis.class);

	/** Attribute that determine execute. */
	private ProvisioningBean execute = new ProvisioningBean();

	/** Attribute that determine configurationUtil. */
	private ConfigurationUtil configurationUtil;

	/** Attribute that determine exclusionEvents. */
	private ExclusionEvents exclusionEvents;

	/**
	 * Instantiates a new processor redis.
	 */
	public ProcessorRedis() {

		this.configurationUtil = ConfigurationService.getConfiguration();
		this.exclusionEvents = ConfigurationService.getEvent();
	}

	/**
	 * Verification event.
	 *
	 * @param event
	 *            the event
	 * @return the string
	 */

	private String verificationEvent(String event) {

		for (int i = 0; i < this.exclusionEvents.getEvent().size(); i++) {
			if (event.contains(this.exclusionEvents.getEvent().get(i).getName())) {
				return this.exclusionEvents.getEvent().get(i).getName();
			}
		}
		return null;
	}

	/**
	 * Response event.
	 *
	 * @param subscriber
	 *            the subscriber
	 * @param transactionId
	 *            the transaction id
	 * @param event
	 *            the event
	 * @param subEvent
	 *            the sub event
	 * @param value
	 *            the value
	 * @param as400Event
	 *            the as 400 event
	 * @param aS400Config
	 *            the a S 400 config
	 * @param notificationManager
	 *            the notification manager
	 */
	public void responseEvent(String subscriber, String transactionId, String event, String subEvent, String value,
			As400Event as400Event, AS400Config aS400Config, NotificationManager notificationManager) {

		if (verificationEvent(event) == null) {
			processor(subscriber, transactionId, event, subEvent, value, as400Event, aS400Config, notificationManager);
		} else {
			processor(subscriber, transactionId, event, "", value, as400Event, aS400Config, notificationManager);
		}

	}

	/**
	 * Processor.
	 *
	 * @param subscriber
	 *            the subscriber
	 * @param transactionId
	 *            the transaction id
	 * @param event
	 *            the event
	 * @param subEvent
	 *            the sub event
	 * @param value
	 *            the value
	 * @param as400Event
	 *            the as 400 event
	 * @param aS400Config
	 *            the a S 400 config
	 * @param notificationManager
	 *            the notification manager
	 */
	private void processor(String subscriber, String transactionId, String event, String subEvent, String value,
			As400Event as400Event, AS400Config aS400Config, NotificationManager notificationManager) {

		int valueP = Integer.parseInt(value) - 1;
		final String key = subscriber + "/" + event + "/" + subEvent;

		final Jedis eventPriority = new Jedis(this.configurationUtil.getAddress(),
				Integer.parseInt(this.configurationUtil.getPort()));

		try {
		if (eventPriority.exists(subscriber)) {

			final String eventExample = eventPriority.hget(subscriber, key);
			
			
			if (eventExample == null) {
				firstStep(value, as400Event, eventPriority, subscriber, key, transactionId, event, aS400Config,
						notificationManager);

				
			} else if (Integer.parseInt(value) != 1 && Integer.parseInt(eventExample) == valueP) {

			
				execute.executeEvent(as400Event, notificationManager);
				eventPriority.hset(subscriber, key, value);
				eventPriority.expire(subscriber,
						Integer.parseInt(String.valueOf(this.configurationUtil.getTimeRedis())) / 1000);

				eventPriority.select(1);
				eventPriority.del(transactionId);

			} else {
				firstStep2(value, as400Event, eventPriority, subscriber, key, transactionId, event, aS400Config,
						notificationManager);
			}
		} else {
			firstStep(value, as400Event, eventPriority, subscriber, key, transactionId, event, aS400Config,
					notificationManager);
		}
		}catch(Exception e) {
			LOGGER.error(e.getMessage(), e);
		
		}

		eventPriority.close();
	}

	/**
	 * First step.
	 *
	 * @param value
	 *            the value
	 * @param as400Event
	 *            the as 400 event
	 * @param eventPriority
	 *            the event priority
	 * @param subscriber
	 *            the subscriber
	 * @param key
	 *            the key
	 * @param transactionId
	 *            the transaction id
	 * @param event
	 *            the event
	 * @param aS400Config
	 *            the a S 400 config
	 * @param notificationManager
	 *            the notification manager
	 */
	private void firstStep(String value, As400Event as400Event, Jedis eventPriority, String subscriber, String key,
			String transactionId, String event, AS400Config aS400Config, NotificationManager notificationManager) {

		if (Integer.parseInt(value) == 1) {
			execute.executeEvent(as400Event, notificationManager);
			eventPriority.hset(subscriber, key, value);
			eventPriority.expire(subscriber,
					Integer.parseInt(String.valueOf(this.configurationUtil.getTimeRedis())) / 1000);

			eventPriority.select(1);
			eventPriority.del(transactionId);

		} else {
			returnQueue(transactionId, event, as400Event, aS400Config);
		}

	}

	private void firstStep2(String value, As400Event as400Event, Jedis eventPriority, String subscriber, String key,
			String transactionId, String event, AS400Config aS400Config, NotificationManager notificationManager) {

		if (Integer.parseInt(value) == 1) {
			eventPriority.del(subscriber);
			execute.executeEvent(as400Event, notificationManager);
			eventPriority.hset(subscriber, key, value);
			eventPriority.expire(subscriber,
					Integer.parseInt(String.valueOf(this.configurationUtil.getTimeRedis())) / 1000);

			eventPriority.select(1);
			eventPriority.del(transactionId);

		} else {
			returnQueue(transactionId, event, as400Event, aS400Config);
		}

	}

	/**
	 * Return queue.
	 *
	 * @param transactionId
	 *            the transaction id
	 * @param event
	 *            the event
	 * @param as400Event
	 *            the as 400 event
	 * @param aS400Config
	 *            the a S 400 config
	 */
	private void returnQueue(String transactionId, String event, As400Event as400Event, AS400Config aS400Config) {

		Jedis connection = new Jedis(this.configurationUtil.getAddress(),
				Integer.parseInt(this.configurationUtil.getPort()));

		connection.select(1);
		Date date = new Date();
		if (date.before(dateMessage(connection.get(transactionId)))) {
			try {

				CustomQueue queue = new CustomQueue(aS400Config, "Provisioning");
				queue.onInsertEvent(as400Event);

			} catch (NotificationEngineException e) {
				LOGGER.error(e.getMessage(), e);
			}
		} else {
			connection.del(transactionId);
		}
		connection.close();

	}

	/**
	 * Timer message.
	 *
	 * @return the string
	 */
	public String timerMessage() {

		Date date = new Date();
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.add(Calendar.MILLISECOND, Integer.parseInt(String.valueOf(this.configurationUtil.getTimeQueue())));
		Date dateOut = calendar.getTime();
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String fechaFinal = dateFormat.format(dateOut);
		String timeAlive = fechaFinal;
		return timeAlive;
	}

	/**
	 * Date message.
	 *
	 * @param value
	 *            the value
	 * @return the date
	 */
	private Date dateMessage(String value) {

		String[] parts = value.split("/");

		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		try {
			Date convertDate = dateFormat.parse(parts[2]);
			return convertDate;
		} catch (ParseException e) {
			LOGGER.error(e.getMessage(), e);
		}
		return null;
	}

}
