package hn.com.tigo.queue.listener;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.xml.transform.TransformerFactoryConfigurationError;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Class that allows you to start the process of Read Queue JMS.
 *
 * @author Yuny Rene Rodriguez Perez {@literal<mailto: yrodriguez@hightech-corp.com />}
 * @version  1.0.0
 * @since 08-25-2022 06:57:49 PM 2022
 */
@Singleton
@Startup
public class ReaderQueueDaemonThread {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(ReaderQueueDaemonThread.class);

	/** The thread. */
	private Thread thread;
	private Thread thread2;
	private Thread thread3;
	private Thread thread4;
	private Thread thread5;
	private Thread thread6;
	private Thread thread7;
	private Thread thread8;
	private Thread thread9;
	private Thread thread10;

	/** The runnable. */
	ReaderQueueMasterThread runnable = null;
	ReaderQueueMasterThread runnable2 = null;
	ReaderQueueMasterThread runnable3 = null;
	ReaderQueueMasterThread runnable4 = null;
	ReaderQueueMasterThread runnable5 = null;
	ReaderQueueMasterThread runnable6 = null;
	ReaderQueueMasterThread runnable7 = null;
	ReaderQueueMasterThread runnable8 = null;
	ReaderQueueMasterThread runnable9 = null;
	ReaderQueueMasterThread runnable10 = null;

	/**
	 * Initialize.
	 */
	@PostConstruct
	public void initialize() {
		try {
			runnable = new ReaderQueueMasterThread();
			thread = new Thread(runnable);
			thread.setName("ReaderQueueMasterThread_executor");
			thread.start();
			LOGGER.info("ReaderQueueMasterThread " + thread.hashCode() + " has been started");
			
			runnable2 = new ReaderQueueMasterThread();
			thread2 = new Thread(runnable2);
			thread2.setName("ReaderQueueMasterThread_executor_2");
			thread2.start();
			LOGGER.info("ReaderQueueMasterThread_2 " + thread2.hashCode() + " has been started");
			
			runnable3 = new ReaderQueueMasterThread();
			thread3 = new Thread(runnable3);
			thread3.setName("ReaderQueueMasterThread_executor_3");
			thread3.start();
			LOGGER.info("ReaderQueueMasterThread_3 " + thread3.hashCode() + " has been started");
			
			runnable4 = new ReaderQueueMasterThread();
			thread4 = new Thread(runnable4);
			thread4.setName("ReaderQueueMasterThread_executor_4");
			thread4.start();
			LOGGER.info("ReaderQueueMasterThread_4 " + thread4.hashCode() + " has been started");
			
			runnable5 = new ReaderQueueMasterThread();
			thread5 = new Thread(runnable5);
			thread5.setName("ReaderQueueMasterThread_executor_5");
			thread5.start();
			LOGGER.info("ReaderQueueMasterThread_5 " + thread5.hashCode() + " has been started");
			
			runnable6 = new ReaderQueueMasterThread();
			thread6 = new Thread(runnable6);
			thread6.setName("ReaderQueueMasterThread_executor_6");
			thread6.start();
			LOGGER.info("ReaderQueueMasterThread_6 " + thread6.hashCode() + " has been started");
			
			runnable7 = new ReaderQueueMasterThread();
			thread7 = new Thread(runnable7);
			thread7.setName("ReaderQueueMasterThread_executor_7");
			thread7.start();
			LOGGER.info("ReaderQueueMasterThread_7 " + thread7.hashCode() + " has been started");
			
			runnable8 = new ReaderQueueMasterThread();
			thread8 = new Thread(runnable8);
			thread8.setName("ReaderQueueMasterThread_executor_8");
			thread8.start();
			LOGGER.info("ReaderQueueMasterThread_8 " + thread8.hashCode() + " has been started");
			
			runnable9 = new ReaderQueueMasterThread();
			thread9 = new Thread(runnable9);
			thread9.setName("ReaderQueueMasterThread_executor_9");
			thread9.start();
			LOGGER.info("ReaderQueueMasterThread_9 " + thread9.hashCode() + " has been started");
			
			
			runnable10 = new ReaderQueueMasterThread();
			thread10 = new Thread(runnable10);
			thread10.setName("ReaderQueueMasterThread_executor_10");
			thread10.start();
			LOGGER.info("ReaderQueueMasterThread_10 " + thread10.hashCode() + " has been started");
			
		} catch (TransformerFactoryConfigurationError e) {
			LOGGER.info("Error al instanciar los Hilos: " + e.getMessage());
		}
	}

	/**
	 * Terminate.
	 */
	@PreDestroy
	public void terminate() {
		try {
			runnable.shutdown();
			this.thread.interrupt();
			LOGGER.info("ReaderQueueMasterThread " + thread.hashCode() + " has been stopped");
			
			runnable2.shutdown();
			this.thread2.interrupt();
			LOGGER.info("ReaderQueueMasterThread_2 " + thread2.hashCode() + " has been stopped");
			
			runnable3.shutdown();
			this.thread3.interrupt();
			LOGGER.info("ReaderQueueMasterThread_3 " + thread3.hashCode() + " has been stopped");
			
			runnable4.shutdown();
			this.thread4.interrupt();
			LOGGER.info("ReaderQueueMasterThread_4 " + thread4.hashCode() + " has been stopped");
			
			runnable5.shutdown();
			this.thread5.interrupt();
			LOGGER.info("ReaderQueueMasterThread_5 " + thread5.hashCode() + " has been stopped");
			
			runnable6.shutdown();
			this.thread6.interrupt();
			LOGGER.info("ReaderQueueMasterThread_6 " + thread6.hashCode() + " has been stopped");
			
			runnable7.shutdown();
			this.thread7.interrupt();
			LOGGER.info("ReaderQueueMasterThread_7 " + thread7.hashCode() + " has been stopped");
			
			runnable8.shutdown();
			this.thread8.interrupt();
			LOGGER.info("ReaderQueueMasterThread_8 " + thread8.hashCode() + " has been stopped");
			
			runnable9.shutdown();
			this.thread9.interrupt();
			LOGGER.info("ReaderQueueMasterThread_9 " + thread9.hashCode() + " has been stopped");
			
			runnable10.shutdown();
			this.thread10.interrupt();
			LOGGER.info("ReaderQueueMasterThread_10 " + thread10.hashCode() + " has been stopped");
		} catch (Exception e) {
			LOGGER.info("Error al cerrar los Hilos: " + e.getMessage());
		}
	}

	/**
	 * Gets the reader queue master thread.
	 *
	 * @return the reader queue master thread
	 */
	public Thread getReaderQueueMasterThread() {
		LOGGER.info("ReaderQueueMasterThread " + thread.hashCode());
		return thread;
	}
}
