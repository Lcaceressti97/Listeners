package hn.com.tigo.invoice.er.listener;

import java.io.IOException;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.xml.transform.TransformerFactoryConfigurationError;

import org.apache.log4j.Logger;

/**
 * ProcessExchangeRateDaemon.
 * 
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 */
@Singleton
@Startup
public class ProcessExchangeRateDaemon {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(ProcessExchangeRateDaemon.class);

	/** The thread. */
	private Thread thread = null;

	ProcessExtractEchangeRateMasterThread runnable = null;


	/**
	 * Initialize.
	 * 
	 * @throws CoreException
	 * @throws IOException
	 */
	@PostConstruct
	public void initialize() {
		try {
			runnable = new ProcessExtractEchangeRateMasterThread();
			thread = new Thread(runnable);
			thread.setName("ProcessExtractEchangeRateMasterThread_executor");
			thread.start();
			LOGGER.info("ProcessExtractEchangeRateMasterThread " + thread.hashCode() + " has been started");

		} catch (TransformerFactoryConfigurationError e) {
			LOGGER.info("Error al instanciar los Hilos: " + e.getMessage());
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
		} catch (Exception e) {
			LOGGER.info("Error al cerrar los Hilos: " + e.getMessage());
		}
	}

}
