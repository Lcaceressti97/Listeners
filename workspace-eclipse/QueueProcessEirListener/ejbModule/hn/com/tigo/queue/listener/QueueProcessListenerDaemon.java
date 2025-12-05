package hn.com.tigo.queue.listener;

import java.io.IOException;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.xml.transform.TransformerFactoryConfigurationError;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.queue.exception.CoreException;

@Singleton
@Startup
public class QueueProcessListenerDaemon {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(QueueProcessListenerDaemon.class);

	/** The thread. */
	private Thread thread = null;

	QueueProcessImeiControlListenerThread runnable = null;

	/** The thread. */
	private Thread thread2 = null;

	QueueProcessImeiControlListenerThread runnable2 = null;

	/** The thread. */
	private Thread thread3 = null;

	QueueProcessImeiControlListenerThread runnable3 = null;

	/** The thread. */
	private Thread thread4 = null;

	QueueProcessImeiControlListenerThread runnable4 = null;

	/** The thread. */
	private Thread thread5 = null;

	QueueProcessImeiControlListenerThread runnable5 = null;

	/** The thread. */
	private Thread thread6 = null;

	QueueProcessImeiControlListenerThread runnable6 = null;

	/** The thread. */
	private Thread thread7 = null;

	QueueProcessImeiControlListenerThread runnable7 = null;

	/** The thread. */
	private Thread thread8 = null;

	QueueProcessImeiControlListenerThread runnable8 = null;

	/** The thread. */
	private Thread thread9 = null;

	QueueProcessImeiControlListenerThread runnable9 = null;

	/** The thread. */
	private Thread thread10 = null;

	QueueProcessImeiControlListenerThread runnable10 = null;
	
	/** The thread. */
	private Thread thread11 = null;

	QueueProcessImeiControlListenerThread runnable11 = null;
	
	/** The thread. */
	private Thread thread12 = null;

	QueueProcessImeiControlListenerThread runnable12 = null;
	
	private Thread thread13 = null;

	QueueProcessImeiControlListenerThread runnable13 = null;
	
	private Thread thread14 = null;

	QueueProcessImeiControlListenerThread runnable14 = null;
	
	private Thread thread15 = null;

	QueueProcessImeiControlListenerThread runnable15 = null;
	
	private Thread thread16 = null;

	QueueProcessImeiControlListenerThread runnable16 = null;
	
	private Thread thread17 = null;

	QueueProcessImeiControlListenerThread runnable17 = null;
	
	private Thread thread18 = null;

	QueueProcessImeiControlListenerThread runnable18 = null;
	
	private Thread thread19 = null;

	QueueProcessImeiControlListenerThread runnable19 = null;
	
	private Thread thread20 = null;

	QueueProcessImeiControlListenerThread runnable20 = null;

	/**
	 * Initialize.
	 * 
	 * @throws CoreException
	 * @throws IOException
	 */
	@PostConstruct
	public void initialize() {
		try {
			runnable = new QueueProcessImeiControlListenerThread(1);
			thread = new Thread(runnable);
			thread.setName("QueueProcessImeiControlListenerThread_executor");
			thread.start();
			LOGGER.info("QueueProcessImeiControlListenerThread " + thread.hashCode() + " has been started");

			runnable2 = new QueueProcessImeiControlListenerThread(2);
			thread2 = new Thread(runnable2);
			thread2.setName("QueueProcessImeiControlListenerThread_executor_2");
			thread2.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_2 " + thread2.hashCode() + " has been started");

			runnable3 = new QueueProcessImeiControlListenerThread(3);
			thread3 = new Thread(runnable3);
			thread3.setName("QueueProcessImeiControlListenerThread_executor_3");
			thread3.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_3 " + thread3.hashCode() + " has been started");

			runnable4 = new QueueProcessImeiControlListenerThread(4);
			thread4 = new Thread(runnable4);
			thread4.setName("QueueProcessImeiControlListenerThread_executor_4");
			thread4.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_4 " + thread4.hashCode() + " has been started");

			runnable5 = new QueueProcessImeiControlListenerThread(5);
			thread5 = new Thread(runnable5);
			thread5.setName("QueueProcessImeiControlListenerThread_executor_5");
			thread5.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_5 " + thread5.hashCode() + " has been started");

			runnable6 = new QueueProcessImeiControlListenerThread(6);
			thread6 = new Thread(runnable6);
			thread6.setName("QueueProcessImeiControlListenerThread_executor_6");
			thread6.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_6 " + thread6.hashCode() + " has been started");

			runnable7 = new QueueProcessImeiControlListenerThread(7);
			thread7 = new Thread(runnable7);
			thread7.setName("QueueProcessImeiControlListenerThread_executor_7");
			thread7.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_7 " + thread7.hashCode() + " has been started");

			runnable8 = new QueueProcessImeiControlListenerThread(8);
			thread8 = new Thread(runnable8);
			thread8.setName("QueueProcessImeiControlListenerThread_executor_8");
			thread8.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_8 " + thread8.hashCode() + " has been started");

			runnable9 = new QueueProcessImeiControlListenerThread(9);
			thread9 = new Thread(runnable9);
			thread9.setName("QueueProcessImeiControlListenerThread_executor_9");
			thread9.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_9 " + thread9.hashCode() + " has been started");

			runnable10 = new QueueProcessImeiControlListenerThread(10);
			thread10 = new Thread(runnable10);
			thread10.setName("QueueProcessImeiControlListenerThread_executor_10");
			thread10.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_10 " + thread10.hashCode() + " has been started");
			
			runnable11 = new QueueProcessImeiControlListenerThread(11);
			thread11 = new Thread(runnable11);
			thread11.setName("QueueProcessImeiControlListenerThread_executor_11");
			thread11.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_11 " + thread11.hashCode() + " has been started");
			
			runnable12 = new QueueProcessImeiControlListenerThread(12);
			thread12 = new Thread(runnable12);
			thread12.setName("QueueProcessImeiControlListenerThread_executor_12");
			thread12.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_12 " + thread12.hashCode() + " has been started");
			
			runnable13 = new QueueProcessImeiControlListenerThread(13);
			thread13 = new Thread(runnable13);
			thread13.setName("QueueProcessImeiControlListenerThread_executor_13");
			thread13.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_13 " + thread13.hashCode() + " has been started");
			
			runnable14 = new QueueProcessImeiControlListenerThread(14);
			thread14 = new Thread(runnable14);
			thread14.setName("QueueProcessImeiControlListenerThread_executor_14");
			thread14.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_14 " + thread14.hashCode() + " has been started");
			
			runnable15 = new QueueProcessImeiControlListenerThread(15);
			thread15 = new Thread(runnable15);
			thread15.setName("QueueProcessImeiControlListenerThread_executor_15");
			thread15.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_15 " + thread15.hashCode() + " has been started");
			
			runnable16 = new QueueProcessImeiControlListenerThread(16);
			thread16 = new Thread(runnable16);
			thread16.setName("QueueProcessImeiControlListenerThread_executor_16");
			thread16.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_16 " + thread16.hashCode() + " has been started");

			runnable17 = new QueueProcessImeiControlListenerThread(17);
			thread17 = new Thread(runnable17);
			thread17.setName("QueueProcessImeiControlListenerThread_executor_17");
			thread17.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_17 " + thread17.hashCode() + " has been started");
			
			runnable18 = new QueueProcessImeiControlListenerThread(18);
			thread18 = new Thread(runnable18);
			thread18.setName("QueueProcessImeiControlListenerThread_executor_18");
			thread18.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_18 " + thread17.hashCode() + " has been started");
			
			runnable19 = new QueueProcessImeiControlListenerThread(19);
			thread19 = new Thread(runnable19);
			thread19.setName("QueueProcessImeiControlListenerThread_executor_19");
			thread19.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_19 " + thread19.hashCode() + " has been started");
			
			runnable20 = new QueueProcessImeiControlListenerThread(20);
			thread20 = new Thread(runnable20);
			thread20.setName("QueueProcessImeiControlListenerThread_executor_20");
			thread20.start();
			LOGGER.info("QueueProcessImeiControlListenerThread_20 " + thread20.hashCode() + " has been started");
			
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
			LOGGER.info("QueueProcessImeiControlListenerThread " + thread.hashCode() + " has been stopped");

			this.runnable2.shutdown();
			this.thread2.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_2" + thread.hashCode() + " has been stopped");

			this.runnable3.shutdown();
			this.thread3.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_3" + thread.hashCode() + " has been stopped");

			this.runnable4.shutdown();
			this.thread4.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_4" + thread.hashCode() + " has been stopped");

			this.runnable5.shutdown();
			this.thread5.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_5" + thread.hashCode() + " has been stopped");

			this.runnable6.shutdown();
			this.thread6.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_6" + thread.hashCode() + " has been stopped");

			this.runnable7.shutdown();
			this.thread7.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_7" + thread.hashCode() + " has been stopped");

			this.runnable8.shutdown();
			this.thread8.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_8" + thread.hashCode() + " has been stopped");

			this.runnable9.shutdown();
			this.thread9.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_9" + thread.hashCode() + " has been stopped");
			
			this.runnable10.shutdown();
			this.thread10.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_10" + thread.hashCode() + " has been stopped");
			
			this.runnable11.shutdown();
			this.thread11.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_11" + thread.hashCode() + " has been stopped");
			
			this.runnable12.shutdown();
			this.thread12.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_12" + thread.hashCode() + " has been stopped");
			
			this.runnable13.shutdown();
			this.thread13.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_13" + thread.hashCode() + " has been stopped");
			
			this.runnable14.shutdown();
			this.thread14.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_14" + thread.hashCode() + " has been stopped");
			
			this.runnable15.shutdown();
			this.thread15.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_15" + thread.hashCode() + " has been stopped");
			
			this.runnable16.shutdown();
			this.thread16.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_16" + thread.hashCode() + " has been stopped");
			
			this.runnable17.shutdown();
			this.thread17.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_17" + thread.hashCode() + " has been stopped");
			
			this.runnable18.shutdown();
			this.thread18.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_18" + thread.hashCode() + " has been stopped");

			this.runnable19.shutdown();
			this.thread19.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_19" + thread.hashCode() + " has been stopped");
			
			this.runnable20.shutdown();
			this.thread20.interrupt();
			LOGGER.info("QueueProcessImeiControlListenerThread_20" + thread.hashCode() + " has been stopped");

		} catch (Exception e) {
			LOGGER.info("Error al cerrar los Hilos: " + e.getMessage());
		}
	}

}
