package hn.com.tigo.printInvoice.listener;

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
 * PrintInvoiceListenerDaemon.
 * 
 *
 * @author 
 * @version 1.0.0
 */
@Singleton
@Startup
public class PrintInvoiceListenerDaemon {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(PrintInvoiceListenerDaemon.class);

	/** The thread. */
	private Thread thread = null;
	
	PrintInvoiceListenerResumenThread runnable = null;
	
	/** The thread. */
	private Thread thread1 = null;
	
	PrintInvoiceListenerResumenThread runnable1 = null;
	
	/** The thread. */
	private Thread thread10 = null;
	
	PrintInvoiceListenerResumenThread runnable10 = null;
	
	/** The thread2. */
	private Thread thread2 = null;
	
	PrintInvoiceListenerExoneradosThread runnable2 = null;
	
	/** The thread3. */
	private Thread thread3 = null;
	
	PrintInvoiceListenerExoneradosThread runnable3 = null;
	
	/** The thread9. */
	private Thread thread9 = null;
	
	PrintInvoiceListenerExoneradosThread runnable9 = null;
	
	/** The thread4. */
	private Thread thread4 = null;
	
	PrintInvoiceListenerResumenGrupoThread runnable4 = null;
	
	/** The thread. */
	private Thread thread5 = null;
	
	PrintInvoiceListenerNormalThread runnable5 = null;
	
	/** The thread. */
	private Thread thread6 = null;
	
	PrintInvoiceListenerNormalThread runnable6 = null;
	
	/** The thread8. */
	private Thread thread8 = null;
	
	PrintInvoiceListenerNormalThread runnable8 = null;
	
	/** The thread7. */
	private Thread thread7 = null;
	
	ListClientPrintResumeThread runnable7 = null;
	
	/** The thread7. */
	private Thread thread11 = null;
	
	NotifyPrintInvoiceThread runnable11 = null;
	
	private Thread thread12 = null;
	
	PrintInvoiceListenerNormalCanceledThread runnable12 = null;
	
	/** The thread. */
	private Thread thread13 = null;
	
	PrintInvoiceListenerNormalCanceledThread runnable13 = null;
	
	/** The thread8. */
	private Thread thread14 = null;
	
	PrintInvoiceListenerNormalCanceledThread runnable14 = null;
	

	/**
	 * Initialize.
	 * @throws CoreException 
	 * @throws IOException 
	 */
	@PostConstruct
	public void initialize() {
		try {
				runnable = new PrintInvoiceListenerResumenThread(1);
				thread = new Thread(runnable);
				thread.setName("PrintInvoiceListenerResumenThread_executor");
				thread.start();
				LOGGER.info("PrintInvoiceListenerResumenThread " + thread.hashCode() + " has been started");
				
				runnable1 = new PrintInvoiceListenerResumenThread(2);
				thread1 = new Thread(runnable1);
				thread1.setName("PrintInvoiceListenerResumenThread_executor");
				thread1.start();
				LOGGER.info("PrintInvoiceListenerResumenThread " + thread1.hashCode() + " has been started");
				
				runnable10 = new PrintInvoiceListenerResumenThread(3);
				thread10 = new Thread(runnable10);
				thread10.setName("PrintInvoiceListenerResumenThread_executor");
				thread10.start();
				LOGGER.info("PrintInvoiceListenerResumenThread " + thread10.hashCode() + " has been started");
				
				runnable2 = new PrintInvoiceListenerExoneradosThread(1);
				thread2 = new Thread(runnable2);
				thread2.setName("PrintInvoiceListenerExoneradosThread_executor");
				thread2.start();
				LOGGER.info("PrintInvoiceListenerExoneradosThread " + thread2.hashCode() + " has been started");
				
				runnable3 = new PrintInvoiceListenerExoneradosThread(2);
				thread3 = new Thread(runnable3);
				thread3.setName("PrintInvoiceListenerExoneradosThread_executor");
				thread3.start();
				LOGGER.info("PrintInvoiceListenerExoneradosThread " + thread3.hashCode() + " has been started");
				
				runnable9 = new PrintInvoiceListenerExoneradosThread(3);
				thread9 = new Thread(runnable9);
				thread9.setName("PrintInvoiceListenerExoneradosThread_executor");
				thread9.start();
				LOGGER.info("PrintInvoiceListenerExoneradosThread " + thread9.hashCode() + " has been started");
				
				/*runnable4 = new PrintInvoiceListenerResumenGrupoThread(1);
				thread4 = new Thread(runnable4);
				thread4.setName("PrintInvoiceListenerResumenGrupoThread_executor");
				thread4.start();
				LOGGER.info("PrintInvoiceListenerResumenGrupoThread " + thread4.hashCode() + " has been started");*/

				runnable5 = new PrintInvoiceListenerNormalThread(1);
				thread5 = new Thread(runnable5);
				thread5.setName("PrintInvoiceListenerNormalThread_executor");
				thread5.start();
				LOGGER.info("PrintInvoiceListenerNormalThread " + thread5.hashCode() + " has been started");
				
				runnable6 = new PrintInvoiceListenerNormalThread(2);
				thread6 = new Thread(runnable6);
				thread6.setName("PrintInvoiceListenerNormalThread_executor");
				thread6.start();
				LOGGER.info("PrintInvoiceListenerNormalThread " + thread6.hashCode() + " has been started");
				
				runnable8 = new PrintInvoiceListenerNormalThread(3);
				thread8 = new Thread(runnable8);
				thread8.setName("PrintInvoiceListenerNormalThread_executor");
				thread8.start();
				LOGGER.info("PrintInvoiceListenerNormalThread " + thread8.hashCode() + " has been started");
				
				runnable7 = new ListClientPrintResumeThread(0);
				thread7 = new Thread(runnable7);
				thread7.setName("ListClientPrintResumeThread_executor");
				thread7.start();
				LOGGER.info("ListClientPrintResumeThread " + thread7.hashCode() + " has been started");
				
				runnable11 = new NotifyPrintInvoiceThread(0);
				thread11 = new Thread(runnable11);
				thread11.setName("NotifyPrintInvoiceThread_executor");
				thread11.start();
				LOGGER.info("NotifyPrintInvoiceThread " + thread11.hashCode() + " has been started");
				
				/*runnable12 = new PrintInvoiceListenerNormalCanceledThread(1);
				thread12 = new Thread(runnable12);
				thread12.setName("PrintInvoiceListenerNormalCanceledThread_executor");
				thread12.start();
				LOGGER.info("PrintInvoiceListenerNormalCanceledThread " + thread12.hashCode() + " has been started");
				
				runnable13 = new PrintInvoiceListenerNormalCanceledThread(2);
				thread13 = new Thread(runnable13);
				thread13.setName("PrintInvoiceListenerNormalCanceledThread_executor");
				thread13.start();
				LOGGER.info("PrintInvoiceListenerNormalCanceledThread " + thread13.hashCode() + " has been started");
				
				runnable14 = new PrintInvoiceListenerNormalCanceledThread(3);
				thread14 = new Thread(runnable14);
				thread14.setName("PrintInvoiceListenerNormalCanceledThread_executor");
				thread14.start();
				LOGGER.info("PrintInvoiceListenerNormalCanceledThread " + thread14.hashCode() + " has been started");*/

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
			
			this.runnable1.shutdown();
			this.thread1.interrupt();
			
			this.runnable2.shutdown();
			this.thread2.interrupt();
			
			this.runnable3.shutdown();
			this.thread3.interrupt();
			
			this.runnable4.shutdown();
			this.thread4.interrupt();
			
			this.runnable5.shutdown();
			this.thread5.interrupt();
			
			this.runnable6.shutdown();
			this.thread6.interrupt();
			
			this.runnable7.shutdown();
			this.thread7.interrupt();
			
			this.runnable8.shutdown();
			this.thread8.interrupt();
			
			this.runnable9.shutdown();
			this.thread9.interrupt();
			
			this.runnable10.shutdown();
			this.thread10.interrupt();
			
			this.runnable11.shutdown();
			this.thread11.interrupt();
			
			this.runnable12.shutdown();
			this.thread12.interrupt();
			
			this.runnable13.shutdown();
			this.thread13.interrupt();
			
			this.runnable14.shutdown();
			this.thread14.interrupt();

		} catch (Exception e) {
			LOGGER.info("Error al cerrar los Hilos: " + e.getMessage());
		}
	}

}
