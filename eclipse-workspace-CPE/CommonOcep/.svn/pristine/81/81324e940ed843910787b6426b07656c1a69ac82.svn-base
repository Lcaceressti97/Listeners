package hn.com.tigo.ne.common.jms;

import javax.jms.Connection;
import javax.jms.JMSException;
import javax.jms.Queue;
import javax.jms.QueueConnection;
import javax.jms.QueueSender;
import javax.jms.QueueSession;
import javax.jms.Session;
import javax.jms.TextMessage;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.ede.api.EventRejectedException;
import com.fasterxml.jackson.core.JsonProcessingException;

import hn.com.tigo.ne.as400.configuration.AS400Config;
import hn.com.tigo.ne.as400.configuration.QueueConfig;
import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.common.cache.ObjectFactoryCache;
import hn.com.tigo.ne.common.exceptions.NotificationEngineException;
import hn.com.tigo.ne.common.utils.JmsConnectionFactory;
import weblogic.jms.extensions.WLMessageProducer;

/**
 * CustomQueue.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 23/03/2018 09:31:49 AM 2018
 */
public class CustomQueue {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(CustomQueue.class);

	/** Attribute that determine aS400Config. */
	private AS400Config aS400Config;

	/** Attribute that determine qsession. */
	private QueueSession qsession;

	/** Attribute that determine qsender. */
	private QueueSender qsender;

	/** Attribute that determine connection. */
	private Connection connection;

	/**
	 * Instantiates a new custom queue.
	 *
	 * @param aS400Config
	 *            the a S 400 config
	 * @param platform
	 *            the platform
	 * @throws NotificationEngineException
	 *             the ocep exception
	 */
	public CustomQueue(final AS400Config aS400Config, final String platform) throws NotificationEngineException {
		this.aS400Config = aS400Config;
		final JmsConnectionFactory jmsQueueClient = JmsConnectionFactory.getInstance();

		for (QueueConfig element : aS400Config.getOcepConfig().getQueueConfigList()) {
			if (element.getPlatform().equals(platform)) {
				this.connection = jmsQueueClient.getConnection(element.getUrl(), element.getConnection());
				final Queue queue = jmsQueueClient.getQueue(element.getUrl(), element.getDestination());
				try {
					this.qsession = ((QueueConnection) this.connection).createQueueSession(false,
							Session.AUTO_ACKNOWLEDGE);
					this.qsender = this.qsession.createSender(queue);
				} catch (JMSException e) {
					LOGGER.error(e.getMessage(), e);
					throw new NotificationEngineException(e.getMessage(), e);
				}

			}
		}

		if (this.qsession == null) {
			final String message = "Wrong queue configuration.";
			LOGGER.error(message);
			throw new NotificationEngineException(message);
		}

	}

	/**
	 * On insert event.
	 *
	 * @param event
	 *            the event
	 * @throws NotificationEngineException
	 *             the ocep exception
	 * @throws EventRejectedException
	 *             the event rejected exception
	 */
	public void onInsertEvent(final As400Event event) throws NotificationEngineException {

		try {
			final TextMessage message = qsession
					.createTextMessage(ObjectFactoryCache.getInstance().getMapper().writeValueAsString(event));
			final String transaction = event.getTransactionId();

			for (EventPriority element : this.aS400Config.getOcepConfig().getEventPriority()) {
				if (element.getEvent().equals(event.getEventType())) {
					final WLMessageProducer msgProducer = (WLMessageProducer) this.qsender;
					msgProducer.setPriority(element.getPriority());
					msgProducer.send(message);
					LOGGER.info("Transaction ::: " + transaction);
					return;
				}
			}

			this.qsender.send(message);
			LOGGER.info("Transaction ::: " + transaction);
		} catch (JsonProcessingException | JMSException e) {
			LOGGER.error(e.getMessage(), e);
			throw new NotificationEngineException(e.getMessage(), e);
		} finally {
			this.close();
		}

	}

	/**
	 * Close.
	 *
	 * @throws NotificationEngineException
	 *             the ocep exception
	 */
	private void close() throws NotificationEngineException {
		try {
			if (this.qsession != null) {
				this.qsession.close();
			}
			if (this.qsender != null) {
				this.qsender.close();
			}
			if (this.connection != null) {
				this.connection.close();
			}
		} catch (JMSException e) {
			LOGGER.error(e.getMessage(), e);
			throw new NotificationEngineException(e.getMessage(), e);
		}
	}

}
