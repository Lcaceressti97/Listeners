package hn.com.tigo.ne.common.utils;

import java.util.Hashtable;
import java.util.Map;

import javax.jms.Connection;
import javax.jms.JMSException;
import javax.jms.Queue;
import javax.jms.QueueConnectionFactory;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hn.com.tigo.ne.common.exceptions.NotificationEngineException;

/**
 * A factory for creating JmsConnection objects.
 */
public class JmsConnectionFactory {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(JmsConnectionFactory.class);

	/** Attribute that determine a Constant of INITIAL_CONTEXT. */
	public static final String INITIAL_CONTEXT = "weblogic.jndi.WLInitialContextFactory";

	/** Attribute that determine _jmsQueueClient. */
	private static JmsConnectionFactory _jmsQueueClient = new JmsConnectionFactory();

	/** Attribute that determine _connectionFactoryMap. */
	private Map<String, QueueConnectionFactory> _connectionFactoryMap;

	/** Attribute that determine _initialContextMap. */
	private Map<String, InitialContext> _initialContextMap;

	/**
	 * Instantiates a new jms connection factory.
	 */
	private JmsConnectionFactory() {
		_connectionFactoryMap = new Hashtable<String, QueueConnectionFactory>();
		_initialContextMap = new Hashtable<String, InitialContext>();
	}

	/**
	 * Gets the single instance of JmsConnectionFactory.
	 *
	 * @return single instance of JmsConnectionFactory
	 */
	public static JmsConnectionFactory getInstance() {
		return _jmsQueueClient;
	}

	/**
	 * Gets the queue.
	 *
	 * @param url
	 *            the url
	 * @param queueName
	 *            the queue name
	 * @return the queue
	 * @throws NotificationEngineException
	 */
	public Queue getQueue(final String url, final String queueName) throws NotificationEngineException {

		Queue queue = null;

		try {
			final InitialContext ctx = getInitialContext(url);
			queue = (Queue) ctx.lookup(queueName);
		} catch (NamingException e) {
			LOGGER.error(e.getMessage(), e);
			throw new NotificationEngineException(e.getMessage(), e);
		}

		return queue;
	}

	/**
	 * Gets the connection.
	 *
	 * @param url
	 *            the url
	 * @param connectionFactory
	 *            the connection factory
	 * @return the connection
	 * @throws NotificationEngineException
	 */
	public Connection getConnection(final String url, final String connectionFactory) throws NotificationEngineException {

		Connection queueConn = null;

		try {

			final InitialContext ctx = getInitialContext(url);

			if (!_connectionFactoryMap.containsKey(connectionFactory)) {
				final QueueConnectionFactory qcf = (QueueConnectionFactory) ctx.lookup(connectionFactory);
				_connectionFactoryMap.put(connectionFactory, qcf);
			}

			final QueueConnectionFactory qcf = _connectionFactoryMap.get(connectionFactory);
			queueConn = qcf.createQueueConnection();
			queueConn.start();

		} catch (NamingException | JMSException e) {
			LOGGER.error(e.getMessage(), e);
			throw new NotificationEngineException(e.getMessage(), e);
		}

		return queueConn;
	}

	/**
	 * Gets the initial context.
	 *
	 * @param url
	 *            the url
	 * @return the initial context
	 * @throws NotificationEngineException
	 * @throws NamingException
	 *             the naming exception
	 */
	private InitialContext getInitialContext(final String url) throws NotificationEngineException {

		if (!_initialContextMap.containsKey(url)) {
			final Hashtable<String, String> properties = new Hashtable<String, String>();
			properties.put(Context.INITIAL_CONTEXT_FACTORY, INITIAL_CONTEXT);
			properties.put(Context.PROVIDER_URL, url);
			InitialContext ctx;
			try {
				ctx = new InitialContext(properties);
				_initialContextMap.put(url, ctx);
			} catch (NamingException e) {
				LOGGER.error(e.getMessage(), e);
				throw new NotificationEngineException(e.getMessage(), e);
			}

		}

		return _initialContextMap.get(url);
	}

	/**
	 * Close.
	 * 
	 * @throws NotificationEngineException
	 */
	public void close() throws NotificationEngineException {
		for (InitialContext ctx : _initialContextMap.values()) {
			try {
				ctx.close();
			} catch (NamingException e) {
				LOGGER.error(e.getMessage(), e);
				throw new NotificationEngineException(e.getMessage(), e);
			}
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#finalize()
	 */
	@Override
	protected void finalize() throws Throwable {
		close();
		super.finalize();
	}

}
