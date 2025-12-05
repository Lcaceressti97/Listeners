package hn.com.tigo.ocep.client.queue;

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

import hn.com.tigo.ocep.common.util.NEConstant;
import hn.com.tigo.ocep.exception.NotificationEngineException;

public class JmsQueueClient {

	private static final Log LOGGER = LogFactory.getFactory().getInstance(JmsQueueClient.class);

	private static JmsQueueClient _jmsQueueClient = new JmsQueueClient();

	private Map<String, QueueConnectionFactory> _connectionFactoryMap;

	private Map<String, InitialContext> _initialContextMap;

	private JmsQueueClient() {
		_connectionFactoryMap = new Hashtable<String, QueueConnectionFactory>();
		_initialContextMap = new Hashtable<String, InitialContext>();
	}

	public static JmsQueueClient getInstance() {
		return _jmsQueueClient;
	}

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

	public Connection getConnection(final String url, final String connectionFactory)
			throws NotificationEngineException {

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

	private InitialContext getInitialContext(final String url) throws NamingException {

		if (!_initialContextMap.containsKey(url)) {
			final Hashtable<String, String> properties = new Hashtable<String, String>();
			properties.put(Context.INITIAL_CONTEXT_FACTORY, NEConstant.INITIAL_CONTEXT);
			properties.put(Context.PROVIDER_URL, url);
			final InitialContext ctx = new InitialContext(properties);
			_initialContextMap.put(url, ctx);
		}

		return _initialContextMap.get(url);
	}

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

	@Override
	protected void finalize() throws Throwable {
		close();
		super.finalize();
	}

}
