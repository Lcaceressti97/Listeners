package com.millicom.rm.api.jms;

import java.io.DataInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.Map;

import javax.jms.BytesMessage;
import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.MapMessage;
import javax.jms.MessageProducer;
import javax.jms.ObjectMessage;
import javax.jms.Queue;
import javax.jms.Session;
import javax.jms.StreamMessage;
import javax.jms.TextMessage;
import javax.naming.InitialContext;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.DataStreamUtil;

/**
 * Utility class with functions to access the message queues (MDBs)
 * 
 * @author gquinones
 * 
 */
public final class SenderQueueMessage {

	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(SenderQueueMessage.class);
	
	/**
	 * 
	 */
	private final static String CONNECTION_FACTORY_QUEUE = "jms/ConnectionQueueFactory";

	/**
	 * The instance
	 */
	private static SenderQueueMessage instance;

	/**
	 * The connectionFactory
	 */
	private ConnectionFactory connectionFactory;

	/**
	 * Represents a queue object
	 */
	private Queue queue;

	/**
	 * The connection
	 */
	private Connection connection = null;

	/**
	 * Default constructor
	 */
	private SenderQueueMessage() {
	}

	/**
	 * Gets the unique instance of the class
	 * 
	 * @return
	 */
	public static SenderQueueMessage getInstance() {
		if (instance == null) {
			instance = new SenderQueueMessage();
		}
		return instance;
	}

	/**
	 * 
	 * Receive an object and the name of a queue, creates the connection and
	 * sends the received object
	 * 
	 * @param obj
	 * @param nameQueue
	 */
	public void sendMessage(Object obj, String nameQueue) {
		
		Session session =  null;
		MessageProducer messageProducer = null;
		
		try {
			// Properties necessary for connection
			InitialContext jndiContext = new InitialContext();
			queue = (Queue) jndiContext.lookup(nameQueue);
			connectionFactory = (ConnectionFactory) jndiContext.lookup(CONNECTION_FACTORY_QUEUE);

			connection = connectionFactory.createConnection();

			session = connection.createSession(false, Session.DUPS_OK_ACKNOWLEDGE);

			messageProducer = session.createProducer(queue);
			messageProducer.setDisableMessageID(Boolean.TRUE);
			messageProducer.setDisableMessageTimestamp(Boolean.TRUE);

			if (obj instanceof Map) {
				MapMessage mapMessage = session.createMapMessage();
				mapMessage.setObject("map", obj);
				messageProducer.send(mapMessage);
			} else if (obj instanceof String) {
				TextMessage textMessage = session.createTextMessage();
				textMessage.setText(obj.toString());
				messageProducer.send(textMessage);
			} else if (obj instanceof Byte) {
				BytesMessage bytesMessage = session.createBytesMessage();
				bytesMessage.setByteProperty("byte", (Byte) obj);
				messageProducer.send(bytesMessage);
			} else if ((obj instanceof DataInputStream) || (obj instanceof OutputStream)) {
				StreamMessage streamMessage = session.createStreamMessage();
				streamMessage.writeObject(obj);
				messageProducer.send(streamMessage);
			} else {
				ObjectMessage objectMessage = session.createObjectMessage();
				objectMessage.setObject((Serializable) obj);
				messageProducer.send(objectMessage);
			}

		

		} catch (Exception e) {
			logger.error("There was an error establishing the connection to the message queue " + nameQueue, e);
		}finally{
			DataStreamUtil.closeSessionQueue(session);
			DataStreamUtil.closeMessageProducerQueue(messageProducer);
			DataStreamUtil.closeConnectionQueue(connection);
		}
	}
}