package hn.com.tigo.autonsumo.listener;

import java.io.IOException;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.xml.transform.TransformerFactoryConfigurationError;

import org.apache.log4j.Logger;

import hn.com.tigo.core.exception.CoreException;

/**
 * ProcessExampleDaemon.
 * 
 *
 * @author 
 * @version 1.0.0
 */
@Singleton
@Startup
public class AddonsAutoConsumoListenerDaemon {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(AddonsAutoConsumoListenerDaemon.class);

	/** The thread. */
	private Thread thread = null;
	
	AddonsAutoConsumoListenerMasterThread runnable = null;
	

	/**
	 * Initialize.
	 * @throws CoreException 
	 * @throws IOException 
	 */
	@PostConstruct
	public void initialize() {
		try {
				runnable = new AddonsAutoConsumoListenerMasterThread(1);
				thread = new Thread(runnable);
				thread.setName("AddonsAutoConsumoListenerMasterThread_executor");
				thread.start();
				LOGGER.info("AddonsAutoConsumoListenerMasterThread " + thread.hashCode() + " has been started");
				
		} catch (TransformerFactoryConfigurationError e) {
			LOGGER.error("Error al instanciar los Hilos: " + e.getMessage());
		} catch (CoreException e) {
			LOGGER.error("Error al instanciar los Hilos: " + e.getMessage());
		}
	}

	/**
	 * Terminate.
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

	public Thread AddonsAutoConsumoListenerMasterThread() {
		LOGGER.info("AddonsAutoConsumoListenerMasterThread " + thread.hashCode());
		return thread;
	}

}
