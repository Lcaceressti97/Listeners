package hn.com.tigo.ac.listener;

import java.io.IOException;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.xml.transform.TransformerFactoryConfigurationError;

import org.apache.log4j.Logger;

/**
 * ProcessAutoConsumoDaemon.
 * 
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 */
@Singleton
@Startup
public class ProcessAutoConsumoDaemon {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(ProcessAutoConsumoDaemon.class);

	/** The thread. */
	private Thread thread = null;

	private Thread thread2 = null;

	ProcessAutoConsumoConsumeMasterThread runnable = null;

	ProcessExtractFeeDeductionMasterThread runnable2 = null;

	/**
	 * Initialize.
	 * 
	 * @throws CoreException
	 * @throws IOException
	 */
	@PostConstruct
	public void initialize() {
		try {
			runnable = new ProcessAutoConsumoConsumeMasterThread();
			thread = new Thread(runnable);
			thread.setName("ProcessAutoConsumoConsumeMasterThread_executor");
			thread.start();
			LOGGER.info("ProcessAutoConsumoConsumeMasterThread " + thread.hashCode() + " has been started");
			
			runnable2 = new ProcessExtractFeeDeductionMasterThread();
			thread2 = new Thread(runnable2);
			thread2.setName("ProcessExtractFeeDeductionMasterThread_executor");
			thread2.start();
			LOGGER.info("ProcessExtractFeeDeductionMasterThread " + thread2.hashCode() + " has been started");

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
			this.runnable2.shutdown();
			this.thread2.interrupt();
		} catch (Exception e) {
			LOGGER.info("Error al cerrar los Hilos: " + e.getMessage());
		}
	}

}
