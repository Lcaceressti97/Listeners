package hn.com.tigo.queue.listener;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Hashtable;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import javax.jms.Connection;
import javax.jms.Destination;
import javax.jms.JMSException;
import javax.jms.MessageConsumer;
import javax.jms.Queue;
import javax.jms.QueueConnectionFactory;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.queue.dto.AdditionalProperties;
import hn.com.tigo.queue.dto.EirEventDTO;
import hn.com.tigo.queue.exception.CoreErrors;
import hn.com.tigo.queue.exception.CoreException;
import hn.com.tigo.queue.manager.QueueProcessManager;
import hn.com.tigo.queue.utils.ConstansListener;
import hn.com.tigo.queue.utils.EirEventValidator;
import hn.com.tigo.queue.utils.ReadFilesConfig;
import hn.com.tigo.queue.dto.ParametersDTO;

/**
 * QueueProcessImeiControlListenerThread
 * 
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 11/08/2023
 */
public class QueueProcessImeiControlListenerThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for
	 * QueueProcessImeiControlListenerThread class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(QueueProcessImeiControlListenerThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;

	/** The queue. */
	Queue queue;

	/** The queue conn. */
	Connection queueConn;

	/** The consumer. */
	MessageConsumer consumer;

	/** The prop. */
	private AdditionalProperties prop;

	private int thread;

	public QueueProcessImeiControlListenerThread(final int thread) throws CoreException {
		try {
			initialize();
			this.thread = thread;
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error(ConstansListener.UNABLE_INIZIALIZE + e.getMessage(), e);
			System.out.println(e.getMessage());
			throw new CoreException(CoreErrors.CREATETHREAD, e);
		}

	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(1);
		LOGGER.info(ConstansListener.WORKING_CORRECTLY);
		executorService = new ThreadPoolExecutor(1, 1, 1, TimeUnit.MILLISECONDS, workingQueue);
		state = States.STARTED;
		LOGGER.info(ConstansListener.INIZIALIZE_FINALIZED);
	}

	/**
	 * Shutdown.
	 */
	public void shutdown() {
		state = States.SHUTTINGDOWN;
		executorService.shutdownNow();
	}

	/**
	 * Startup queue connection.
	 *
	 * @return true, if successful
	 */
	/**
	 * Startup queue connection.
	 *
	 * @return true if the connection was successfully established, false otherwise
	 */
	@SuppressWarnings("unchecked")
	private boolean startupQueueConnection() {

		QueueProcessManager managerParams = null;

		if (this.queueConn != null) {
			try {
				this.queueConn.close();
				this.queueConn = null;
			} catch (JMSException e) {
				LOGGER.error("Error closing existing queue connection: " + e.getMessage(), e);
			}
		}

		try {
			ServiceSessionEJBLocal<QueueProcessManager> serviceSession = ServiceSessionEJB.getInstance();
			managerParams = serviceSession.getSessionDataSource(QueueProcessManager.class, "asdcmmssi");
			final HashMap<String, String> params = managerParams.listAllParamByProcess(1000);

			String initialCF = params.get("INITITAL_CTX_CF");
			String t3Queue = params.get("T3_QUEUE");
			String connectionCF = params.get("CONNECTION_QUEUE_CF_QR");
			String connectionDQ = params.get("CONNECTION_QUEUE_DQ_QR");

			Hashtable<String, String> properties = new Hashtable<>();
			properties.put("java.naming.factory.initial", initialCF);
			properties.put("java.naming.provider.url", t3Queue);

			InitialContext ctx = null;
			QueueConnectionFactory qcf = null;

			try {
				ctx = new InitialContext(properties);
				qcf = (QueueConnectionFactory) ctx.lookup(connectionCF);
				this.queue = (Queue) ctx.lookup(connectionDQ);
				this.queueConn = qcf.createConnection();
				this.queueConn.start();
				ctx.close();
				return true;
			} catch (NamingException e) {
				LOGGER.error("JNDI-related problems while trying to retrieve Queue/QueueConnectionFactory: "
						+ e.getMessage(), e);
				return false;
			} catch (JMSException e) {
				LOGGER.error("Problems while trying to establish connection to the queue: " + e.getMessage(), e);
				return false;
			}
		} catch (PersistenceException e) {
			e.printStackTrace();
		} finally {
			if (managerParams != null) {
				try {
					managerParams.close();
				} catch (PersistenceException e) {
					LOGGER.error(
							ConstansListener.THREAD_NAME + e.getMessage() + ConstansListener.THREAD_NAME + this.thread,
							e);
				}
			}
		}

		return false;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Thread#run()
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void run() {
		while (state == States.STARTED) {
			QueueProcessManager manager = null;
			EirEventDTO eirEvent = new EirEventDTO();
			startupQueueConnection();

			try {
				Session session = this.queueConn.createSession(false, 1);
				this.consumer = session.createConsumer((Destination) this.queue);
			} catch (JMSException e) {
				LOGGER.error("Error ocurred while attempting creation of queue session.");
				return;
			}

			try {
				ServiceSessionEJBLocal<QueueProcessManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (QueueProcessManager) serviceSession.getSessionDataSource(QueueProcessManager.class,
						"asdcmmssi");

				TextMessage message = (TextMessage) this.consumer.receive();
				String mensaje = message.getText();

				System.out.println(mensaje);

				Map<String, String> trama = parseJsonString(mensaje);

				eirEvent.setTransactionId(trama.get("transactionId"));
				eirEvent.setImei(trama.get("imei"));
				eirEvent.setImsi(trama.get("imsi"));
				eirEvent.setMsisdn(trama.get("msisdn"));

				EirEventValidator.validateJson(eirEvent);
				EirEventValidator.validateLength(eirEvent);
				Date currentDate = new Date();

				boolean imeiExists = manager.checkExistsPhone(eirEvent.getMsisdn());

				if (imeiExists) {
					manager.updateStatus(0, eirEvent.getMsisdn());
				}

				manager.saveImeiControlFile(eirEvent.getTransactionId(), eirEvent.getMsisdn(), eirEvent.getImei(),
						eirEvent.getImsi(), 1, currentDate);

			} catch (Exception e) {
				NewRelicImpl.addNewRelicError(e.getMessage());
				LOGGER.error(ConstansListener.THREAD_NAME + thread + " " + this.getClass().getName(), e);
			} finally {
				if (manager != null) {
					try {
						manager.close();
					} catch (PersistenceException e) {
						LOGGER.error(ConstansListener.THREAD_NAME + e.getMessage() + ConstansListener.THREAD_NAME
								+ this.thread, e);
					}
				}
				this.sleepThread(10000);
			}

		}
		executorService.shutdown();
	}

	public static Map<String, String> parseJsonString(String jsonString) {
		try {
			jsonString = jsonString.substring(1, jsonString.length() - 1);
			String[] keyValuePairs = jsonString.split(",");

			Map<String, String> jsonMap = new HashMap<>();
			for (String pair : keyValuePairs) {
				String[] keyValue = pair.split(":");
				String key = keyValue[0].replaceAll("\"", "").trim();
				String value = keyValue[1].replaceAll("\"", "").trim();
				jsonMap.put(key, value);
			}

			return jsonMap;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	private void sleepThread(final int milliSecounds) {
		try {
			Thread.sleep(milliSecounds);
		} catch (InterruptedException e) {
			LOGGER.error(ConstansListener.THREAD_NAME + e.getMessage(), e);
		}
	}
}
