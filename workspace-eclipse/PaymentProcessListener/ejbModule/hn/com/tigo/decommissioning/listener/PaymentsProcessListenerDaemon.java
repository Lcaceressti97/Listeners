package hn.com.tigo.decommissioning.listener;

import java.io.IOException;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.xml.transform.TransformerFactoryConfigurationError;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.decommissioning.exception.CoreException;

@Singleton
@Startup
public class PaymentsProcessListenerDaemon {
	/** The Constant LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(PaymentsProcessListenerDaemon.class);

	/** The thread. */
	private Thread thread = null;

	PaymentsProcessListenerThread runnable = null;

	/** The thread. */
	private Thread thread2 = null;

	PaymentsProcessListenerThread runnable2 = null;

	/** The thread. */
	private Thread thread3 = null;

	PaymentsProcessListenerThread runnable3 = null;

	/** The thread. */
	private Thread thread4 = null;

	PaymentsProcessListenerThread runnable4 = null;

	/** The thread. */
	private Thread thread5 = null;

	PaymentsProcessListenerThread runnable5 = null;

	/** The thread. */
	private Thread thread6 = null;

	PaymentsProcessListenerThread runnable6 = null;

	/** The thread. */
	private Thread thread7 = null;

	PaymentsProcessListenerThread runnable7 = null;

	/** The thread. */
	private Thread thread8 = null;

	PaymentsProcessListenerThread runnable8 = null;

	/** The thread. */
	private Thread thread9 = null;

	PaymentsProcessListenerThread runnable9 = null;

	/** The thread. */
	private Thread thread10 = null;

	PaymentsProcessListenerThread runnable10 = null;

	/**
	 * Initialize.
	 * 
	 * @throws CoreException
	 * @throws IOException
	 */
	@PostConstruct
	public void initialize() {
		try {
			runnable = new PaymentsProcessListenerThread(1);
			thread = new Thread(runnable);
			thread.setName("PaymentsProcessListenerThread_executor");
			thread.start();
			LOGGER.info("PaymentsProcessListenerThread " + thread.hashCode() + " has been started");

			runnable2 = new PaymentsProcessListenerThread(2);
			thread2 = new Thread(runnable2);
			thread2.setName("PaymentsProcessListenerThread_executor_2");
			thread2.start();
			LOGGER.info("PaymentsProcessListenerThread_2 " + thread2.hashCode() + " has been started");

			runnable3 = new PaymentsProcessListenerThread(3);
			thread3 = new Thread(runnable3);
			thread3.setName("PaymentsProcessListenerThread_executor_3");
			thread3.start();
			LOGGER.info("PaymentsProcessListenerThread_3 " + thread3.hashCode() + " has been started");

			runnable4 = new PaymentsProcessListenerThread(4);
			thread4 = new Thread(runnable4);
			thread4.setName("PaymentsProcessListenerThread_executor_4");
			thread4.start();
			LOGGER.info("PaymentsProcessListenerThread_4 " + thread4.hashCode() + " has been started");

			runnable5 = new PaymentsProcessListenerThread(5);
			thread5 = new Thread(runnable5);
			thread5.setName("PaymentsProcessListenerThread_executor_5");
			thread5.start();
			LOGGER.info("PaymentsProcessListenerThread_5 " + thread5.hashCode() + " has been started");

			runnable6 = new PaymentsProcessListenerThread(6);
			thread6 = new Thread(runnable6);
			thread6.setName("PaymentsProcessListenerThread_executor_6");
			thread6.start();
			LOGGER.info("PaymentsProcessListenerThread_6 " + thread6.hashCode() + " has been started");

			runnable7 = new PaymentsProcessListenerThread(7);
			thread7 = new Thread(runnable7);
			thread7.setName("PaymentsProcessListenerThread_executor_7");
			thread7.start();
			LOGGER.info("PaymentsProcessListenerThread_7 " + thread7.hashCode() + " has been started");

			runnable8 = new PaymentsProcessListenerThread(8);
			thread8 = new Thread(runnable8);
			thread8.setName("SimcardListenerThread_executor_8");
			thread8.start();
			LOGGER.info("PaymentsProcessListenerThread_8 " + thread8.hashCode() + " has been started");

			runnable9 = new PaymentsProcessListenerThread(9);
			thread9 = new Thread(runnable9);
			thread9.setName("PaymentsProcessListenerThread_executor_9");
			thread9.start();
			LOGGER.info("PaymentsProcessListenerThread_9 " + thread9.hashCode() + " has been started");

			runnable10 = new PaymentsProcessListenerThread(10);
			thread10 = new Thread(runnable10);
			thread10.setName("PaymentsProcessListenerThread_executor_10");
			thread10.start();
			LOGGER.info("PaymentsProcessListenerThread_10 " + thread9.hashCode() + " has been started");

		} catch (TransformerFactoryConfigurationError e) {
			LOGGER.error("Error al instanciar los Hilos: " + e.getMessage());
		} catch (CoreException e) {
			LOGGER.error("Error al instanciar los Hilos: " + e.getMessage());
		}
	}

	/**
	 * Terminate.
	 * 
	 * @throws CoreException
	 */
	@PreDestroy
	public void terminate() {
		try {
			this.runnable.shutdown();
			this.thread.interrupt();
			LOGGER.info("PaymentsProcessListenerThread " + thread.hashCode() + " has been stopped");

			this.runnable2.shutdown();
			this.thread2.interrupt();
			LOGGER.info("PaymentsProcessListenerThread_2" + thread.hashCode() + " has been stopped");

			this.runnable3.shutdown();
			this.thread3.interrupt();
			LOGGER.info("PaymentsProcessListenerThread_3" + thread.hashCode() + " has been stopped");

			this.runnable4.shutdown();
			this.thread4.interrupt();
			LOGGER.info("PaymentsProcessListenerThread_4" + thread.hashCode() + " has been stopped");

			this.runnable5.shutdown();
			this.thread5.interrupt();
			LOGGER.info("PaymentsProcessListenerThread_5" + thread.hashCode() + " has been stopped");

			this.runnable6.shutdown();
			this.thread6.interrupt();
			LOGGER.info("PaymentsProcessListenerThread_6" + thread.hashCode() + " has been stopped");

			this.runnable7.shutdown();
			this.thread7.interrupt();
			LOGGER.info("PaymentsProcessListenerThread_7" + thread.hashCode() + " has been stopped");

			this.runnable8.shutdown();
			this.thread8.interrupt();
			LOGGER.info("PaymentsProcessListenerThread_8" + thread.hashCode() + " has been stopped");

			this.runnable9.shutdown();
			this.thread9.interrupt();
			LOGGER.info("PaymentsProcessListenerThread_9" + thread.hashCode() + " has been stopped");

			this.runnable10.shutdown();
			this.thread10.interrupt();
			LOGGER.info("PaymentsProcessListenerThread_10" + thread.hashCode() + " has been stopped");

		} catch (Exception e) {
			LOGGER.info("Error al cerrar los Hilos: " + e.getMessage());
		}
	}
}
