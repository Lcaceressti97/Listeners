package hn.com.tigo.da.listener;

import java.io.IOException;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.xml.transform.TransformerFactoryConfigurationError;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.da.exception.CoreException;

@Singleton
@Startup
public class DaBacAsListenerDaemon {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(DaBacAsListenerDaemon.class);

	/** The thread. */
	private Thread thread = null;

	DaBacAsCcestListenerThread runnable = null;
	
	/** The thread. */
	private Thread thread1 = null;
	
	DaBacAsCcest2ListenerThread runnable1 = null;

	/**
	 * Initialize.
	 * 
	 * @throws CoreException
	 * @throws IOException
	 */
	@PostConstruct
	public void initialize() {
		try {
			runnable = new DaBacAsCcestListenerThread(1);
			thread = new Thread(runnable);
			thread.setName("DaBacAsListenerThread_executor");
			thread.start();
			LOGGER.info("DaBacAsListenerThread " + thread.hashCode() + " has been started");
			
			runnable1 = new DaBacAsCcest2ListenerThread(2);
			thread1 = new Thread(runnable1);
			thread1.setName("DaBacAsCcest2ListenerThread_executor");
			thread1.start();
			LOGGER.info("DaBacAsCcest2ListenerThread " + thread1.hashCode() + " has been started");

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
			
			this.runnable1.shutdown();
			this.thread1.interrupt();

		} catch (Exception e) {
			LOGGER.info("Error al cerrar los Hilos: " + e.getMessage());
		}
	}

}
