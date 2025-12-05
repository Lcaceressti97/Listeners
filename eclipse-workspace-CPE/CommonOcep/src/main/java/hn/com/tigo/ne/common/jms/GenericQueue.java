package hn.com.tigo.ne.common.jms;

import java.util.List;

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

import com.fasterxml.jackson.core.JsonProcessingException;

import hn.com.tigo.ne.as400.configuration.QueueConfig;
import hn.com.tigo.ne.as400.configuration.GenericQueueConfiguration;
import hn.com.tigo.ne.common.cache.ObjectFactoryCache;
import hn.com.tigo.ne.common.exceptions.NotificationEngineException;
import hn.com.tigo.ne.common.nevents.CbsOcepEvent;
import hn.com.tigo.ne.common.nevents.ScratchCardsEvent;
import hn.com.tigo.ne.common.nevents.SuperRecargaEvent;
import hn.com.tigo.ne.common.utils.AdittionalParams;
import hn.com.tigo.ne.common.utils.JmsConnectionFactory;

/**
 * GenericQueue.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 
 * @see 
 * @since 03-27-2019 03:46:32 PM 2019
 */
/**
 * @author yunir
 *
 */
public class GenericQueue {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(GenericQueue.class);

	/** Attribute that determine queueConfiguration. */
	private GenericQueueConfiguration queueConfiguration;

	/** Attribute that determine qsession. */
	private QueueSession qsession;

	/** Attribute that determine qsender. */
	private QueueSender qsender;

	/** Attribute that determine connection. */
	private Connection connection;

	/**
	 * Instantiates a new generic queue.
	 *
	 * @param queueConfiguration the queue configuration
	 * @param platform the platform
	 * @throws NotificationEngineException the notification engine exception
	 */
	public GenericQueue(final GenericQueueConfiguration queueConfiguration, final String platform)
			throws NotificationEngineException {
		this.queueConfiguration = queueConfiguration;
		final JmsConnectionFactory jmsQueueClient = JmsConnectionFactory.getInstance();

		for (QueueConfig element : queueConfiguration.getOcepQueueConfig().getQueueConfigList()) {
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
	}

	/**
	 * On insert scratch cards event.
	 *
	 * @param event the event
	 * @throws NotificationEngineException the notification engine exception
	 */
	public void onInsertScratchCardsEvent(final ScratchCardsEvent event) throws NotificationEngineException {

		try {
			final TextMessage message = qsession
					.createTextMessage(ObjectFactoryCache.getInstance().getMapper().writeValueAsString(event));
			final String transaction = event.getTransactionId();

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
	 * On insert super recarga event.
	 *
	 * @param event the event
	 * @throws NotificationEngineException the notification engine exception
	 */
	public void onInsertSuperRecargaEvent(final SuperRecargaEvent event) throws NotificationEngineException {

		try {
			final TextMessage message = qsession
					.createTextMessage(ObjectFactoryCache.getInstance().getMapper().writeValueAsString(event));
			final String transaction = event.getTransactionId();

			this.qsender.send(message);
			LOGGER.info("Transaction ::: " + transaction);
		} catch (JsonProcessingException | JMSException e) {
			LOGGER.error(e.getMessage(), e);
			throw new NotificationEngineException(e.getMessage(), e);
		} finally {
			this.close();
		}

	}
	
	
	public void onInsertCbsOcepEvent(final CbsOcepEvent event) throws NotificationEngineException {

		try {
			final TextMessage message = qsession
					.createTextMessage(ObjectFactoryCache.getInstance().getMapper().writeValueAsString(event));
			final String transaction = obtainValueAddParams(event.getAdditionalsParams(), "transactionId");

			this.qsender.send(message);
			LOGGER.info("Transaction ::: " + transaction);
		} catch (JsonProcessingException | JMSException e) {
			LOGGER.error(e.getMessage(), e);
			throw new NotificationEngineException(e.getMessage(), e);
		} finally {
			this.close();
		}

	}
	
	
	private String obtainValueAddParams(List<AdittionalParams> adittionalParams, String attribute) {
		String value = "";

		for (int i = 0; i < adittionalParams.size(); i++) {
			if (adittionalParams.get(i).getAttribute().equals(attribute)) {
				return adittionalParams.get(i).getValue();
			}
		}

		return value;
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
