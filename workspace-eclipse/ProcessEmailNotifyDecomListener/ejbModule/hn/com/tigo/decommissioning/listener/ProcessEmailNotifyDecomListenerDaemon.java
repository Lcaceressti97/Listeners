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

/**
 * ProcessEmailNotifyDecomListenerDaemon.
 * 
 *
 * @author Laurent G, Caceres
 * @version 1.0.0
 */
@Singleton
@Startup
public class ProcessEmailNotifyDecomListenerDaemon {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(ProcessEmailNotifyDecomListenerDaemon.class);

	/** The thread. */
	private Thread thread = null;

	ProcessEmailNotifyDecomListenerThread runnable = null;

	/** The thread. */
	private Thread thread2 = null;

	ProcessEmailNotifyDecomListenerThread runnable2 = null;

	/** The thread. */
	private Thread thread3 = null;

	ProcessEmailNotifyDecomListenerThread runnable3 = null;

	/** The thread. */
	private Thread thread4 = null;

	ProcessEmailNotifyDecomListenerThread runnable4 = null;

	/** The thread. */
	private Thread thread5 = null;

	ProcessEmailNotifyDecomListenerThread runnable5 = null;

	/** The thread. */
	private Thread thread6 = null;

	ProcessEmailNotifyDecomListenerThread runnable6 = null;

	/** The thread. */
	private Thread thread7 = null;

	ProcessEmailNotifyDecomListenerThread runnable7 = null;

	/** The thread. */
	private Thread thread8 = null;

	ProcessEmailNotifyDecomListenerThread runnable8 = null;

	/** The thread. */
	private Thread thread9 = null;

	ProcessEmailNotifyDecomListenerThread runnable9 = null;

	/** The thread. */
	private Thread thread10 = null;

	ProcessEmailNotifyDecomListenerThread runnable10 = null;

	/**
	 * Initialize.
	 * 
	 * @throws CoreException
	 * @throws IOException
	 */
	@PostConstruct
	public void initialize() {
		try {
			runnable = new ProcessEmailNotifyDecomListenerThread(1);
			thread = new Thread(runnable);
			thread.setName("ProcessEmailNotifyDecomListenerThread_executor");
			thread.start();
			LOGGER.info("ProcessEmailNotifyDecomListenerThread " + thread.hashCode() + " has been started");

			/*
			 * runnable2 = new SimcardListenerThread(2); thread2 = new Thread(runnable2);
			 * thread2.setName("SimcardListenerThread_executor_2"); thread2.start();
			 * LOGGER.info("SimcardListenerThread_2 " + thread2.hashCode() +
			 * " has been started");
			 * 
			 * runnable3 = new SimcardListenerThread(3); thread3 = new Thread(runnable3);
			 * thread3.setName("SimcardListenerThread_executor_3"); thread3.start();
			 * LOGGER.info("SimcardListenerThread_3 " + thread3.hashCode() +
			 * " has been started");
			 * 
			 * runnable4 = new SimcardListenerThread(4); thread4 = new Thread(runnable4);
			 * thread4.setName("SimcardListenerThread_executor_4"); thread4.start();
			 * LOGGER.info("SimcardListenerThread_4 " + thread4.hashCode() +
			 * " has been started");
			 * 
			 * runnable5 = new SimcardListenerThread(5); thread5 = new Thread(runnable5);
			 * thread5.setName("SimcardListenerThread_executor_5"); thread5.start();
			 * LOGGER.info("SimcardListenerThread_5 " + thread5.hashCode() +
			 * " has been started");
			 * 
			 * runnable6 = new SimcardListenerThread(6); thread6 = new Thread(runnable6);
			 * thread6.setName("SimcardListenerThread_executor_6"); thread6.start();
			 * LOGGER.info("SimcardListenerThread_6 " + thread6.hashCode() +
			 * " has been started");
			 * 
			 * runnable7 = new SimcardListenerThread(7); thread7 = new Thread(runnable7);
			 * thread7.setName("SimcardListenerThread_executor_7"); thread7.start();
			 * LOGGER.info("SimcardListenerThread_7 " + thread7.hashCode() +
			 * " has been started");
			 * 
			 * runnable8 = new SimcardListenerThread(8); thread8 = new Thread(runnable8);
			 * thread8.setName("SimcardListenerThread_executor_8"); thread8.start();
			 * LOGGER.info("SimcardListenerThread_8 " + thread8.hashCode() +
			 * " has been started");
			 * 
			 * runnable9 = new SimcardListenerThread(9); thread9 = new Thread(runnable9);
			 * thread9.setName("SimcardListenerThread_executor_9"); thread9.start();
			 * LOGGER.info("SimcardListenerThread_9 " + thread9.hashCode() +
			 * " has been started");
			 * 
			 * runnable10 = new SimcardListenerThread(10); thread10 = new
			 * Thread(runnable10); thread10.setName("SimcardListenerThread_executor_10");
			 * thread10.start(); LOGGER.info("SimcardListenerThread_10 " +
			 * thread9.hashCode() + " has been started");
			 */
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
			LOGGER.info("ProcessEmailNotifyDecomListenerThread " + thread.hashCode() + " has been stopped");

			/*
			 * this.runnable2.shutdown(); this.thread2.interrupt();
			 * LOGGER.info("SimcardListenerThread_2" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable3.shutdown(); this.thread3.interrupt();
			 * LOGGER.info("SimcardListenerThread_3" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable4.shutdown(); this.thread4.interrupt();
			 * LOGGER.info("SimcardListenerThread_4" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable5.shutdown(); this.thread5.interrupt();
			 * LOGGER.info("SimcardListenerThread_5" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable6.shutdown(); this.thread6.interrupt();
			 * LOGGER.info("SimcardListenerThread_6" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable7.shutdown(); this.thread7.interrupt();
			 * LOGGER.info("SimcardListenerThread_7" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable8.shutdown(); this.thread8.interrupt();
			 * LOGGER.info("SimcardListenerThread_8" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable9.shutdown(); this.thread9.interrupt();
			 * LOGGER.info("SimcardListenerThread_9" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable10.shutdown(); this.thread10.interrupt();
			 * LOGGER.info("SimcardListenerThread_10" + thread.hashCode() +
			 * " has been stopped");
			 */
		} catch (Exception e) {
			LOGGER.info("Error al cerrar los Hilos: " + e.getMessage());
		}
	}
}
