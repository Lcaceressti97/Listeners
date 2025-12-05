package hn.com.tigo.processemail.listener;

import java.io.IOException;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.xml.transform.TransformerFactoryConfigurationError;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.core.exception.CoreException;

/**
 * ProcessEmailNotifyListenerDaemon.
 * 
 *
 * @author Kerim Fortin
 * @version 1.0.0
 */
@Singleton
@Startup
public class ProcessEmailNotifyListenerDaemon {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(ProcessEmailNotifyListenerDaemon.class);

	/** The thread. */
	private Thread thread = null;
	
	ProcessEmailNotifyListenerMasterThread runnable = null;
	

	/**
	 * Initialize.
	 * @throws CoreException 
	 * @throws IOException 
	 */
	@PostConstruct
	public void initialize() {
		try {
				runnable = new ProcessEmailNotifyListenerMasterThread(1);
				thread = new Thread(runnable);
				thread.setName("ProcessEmailNotifyListenerMasterThread_executor");
				thread.start();
				LOGGER.info("ProcessEmailNotifyListenerMasterThread " + thread.hashCode() + " has been started");
				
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

	public Thread ProcessEmailNotifyListenerMasterThread() {
		LOGGER.info("ProcessEmailNotifyListenerMasterThread " + thread.hashCode());
		return thread;
	}

}
