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
 * MooringsListenerDeamon.
 * 
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 */
@Singleton
@Startup
public class MooringsListenerDeamon {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(MooringsListenerDeamon.class);

	/** The thread. */
	private Thread thread = null;

	MooringsListenerThread runnable = null;

	/** The thread. */
	private Thread thread2 = null;

	MooringsListenerThread runnable2 = null;

	/** The thread. */
	private Thread thread3 = null;

	MooringsListenerThread runnable3 = null;

	/** The thread. */
	private Thread thread4 = null;

	MooringsListenerThread runnable4 = null;

	/** The thread. */
	private Thread thread5 = null;

	MooringsListenerThread runnable5 = null;

	/** The thread. */
	private Thread thread6 = null;

	MooringsListenerThread runnable6 = null;

	/** The thread. */
	private Thread thread7 = null;

	MooringsListenerThread runnable7 = null;

	/** The thread. */
	private Thread thread8 = null;

	MooringsListenerThread runnable8 = null;

	/** The thread. */
	private Thread thread9 = null;

	MooringsListenerThread runnable9 = null;

	/** The thread. */
	private Thread thread10 = null;

	MooringsListenerThread runnable10 = null;

	/**
	 * Initialize.
	 * 
	 * @throws CoreException
	 * @throws IOException
	 */
	@PostConstruct
	public void initialize() {
		try {
			runnable = new MooringsListenerThread(1);
			thread = new Thread(runnable);
			thread.setName("MooringsListenerThread_executor");
			thread.start();
			LOGGER.info("MooringsListenerThread " + thread.hashCode() + " has been started");

			/*
			 * runnable2 = new MooringsListenerThread(2); thread2 = new Thread(runnable2);
			 * thread2.setName("MooringsListenerThread_executor_2"); thread2.start();
			 * LOGGER.info("MooringsListenerThread_2 " + thread2.hashCode() +
			 * " has been started");
			 * 
			 * runnable3 = new MooringsListenerThread(3); thread3 = new Thread(runnable3);
			 * thread3.setName("MooringsListenerThread_executor_3"); thread3.start();
			 * LOGGER.info("MooringsListenerThread_3 " + thread3.hashCode() +
			 * " has been started");
			 * 
			 * runnable4 = new MooringsListenerThread(4); thread4 = new Thread(runnable4);
			 * thread4.setName("MooringsListenerThread_executor_4"); thread4.start();
			 * LOGGER.info("MooringsListenerThread_4 " + thread4.hashCode() +
			 * " has been started");
			 * 
			 * runnable5 = new MooringsListenerThread(5); thread5 = new Thread(runnable5);
			 * thread5.setName("SMooringsListenerThread_executor_5"); thread5.start();
			 * LOGGER.info("MooringsListenerThread_5 " + thread5.hashCode() +
			 * " has been started");
			 * 
			 * runnable6 = new MooringsListenerThread(6); thread6 = new Thread(runnable6);
			 * thread6.setName("MooringsListenerThread_executor_6"); thread6.start();
			 * LOGGER.info("MooringsListenerThread_6 " + thread6.hashCode() +
			 * " has been started");
			 * 
			 * runnable7 = new MooringsListenerThread(7); thread7 = new Thread(runnable7);
			 * thread7.setName("MooringsListenerThread_executor_7"); thread7.start();
			 * LOGGER.info("MooringsListenerThread_7 " + thread7.hashCode() +
			 * " has been started");
			 * 
			 * runnable8 = new MooringsListenerThread(8); thread8 = new Thread(runnable8);
			 * thread8.setName("MooringsListenerThread_executor_8"); thread8.start();
			 * LOGGER.info("MooringsListenerThread_8 " + thread8.hashCode() +
			 * " has been started");
			 * 
			 * runnable9 = new MooringsListenerThread(9); thread9 = new Thread(runnable9);
			 * thread9.setName("MooringsListenerThread_executor_9"); thread9.start();
			 * LOGGER.info("MooringsListenerThread_9 " + thread9.hashCode() +
			 * " has been started");
			 * 
			 * runnable10 = new MooringsListenerThread(10); thread10 = new
			 * Thread(runnable10); thread10.setName("MooringsListenerThread_executor_10");
			 * thread10.start(); LOGGER.info("MooringsListenerThread_10 " +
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
			LOGGER.info("MooringsListenerThread " + thread.hashCode() + " has been stopped");

			/*
			 * this.runnable2.shutdown(); this.thread2.interrupt();
			 * LOGGER.info("MooringsListenerThread_2" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable3.shutdown(); this.thread3.interrupt();
			 * LOGGER.info("MooringsListenerThread_3" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable4.shutdown(); this.thread4.interrupt();
			 * LOGGER.info("MooringsListenerThread_4" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable5.shutdown(); this.thread5.interrupt();
			 * LOGGER.info("MooringsListenerThread_5" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable6.shutdown(); this.thread6.interrupt();
			 * LOGGER.info("MooringsListenerThread_6" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable7.shutdown(); this.thread7.interrupt();
			 * LOGGER.info("MooringsListenerThread_7" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable8.shutdown(); this.thread8.interrupt();
			 * LOGGER.info("MooringsListenerThread_8" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable9.shutdown(); this.thread9.interrupt();
			 * LOGGER.info("MooringsListenerThread_9" + thread.hashCode() +
			 * " has been stopped");
			 * 
			 * this.runnable10.shutdown(); this.thread10.interrupt();
			 * LOGGER.info("MooringsListenerThread_10" + thread.hashCode() +
			 * " has been stopped");
			 */
		} catch (Exception e) {
			LOGGER.info("Error al cerrar los Hilos: " + e.getMessage());
		}
	}
}
