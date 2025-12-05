package hn.com.tigo.invoice.listener;

import java.io.IOException;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.xml.bind.JAXBException;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerFactoryConfigurationError;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.core.exception.CoreException;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;

/**
 * ProcessQueueDaemonThread.
 * 
 * Class that allows you to start the process of Read Queue AS400.
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 11/02/2020 11:10:03 AM 2020
 */
@Singleton
@Startup
public class ProcessInvoiceDaemon {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(ProcessInvoiceDaemon.class);
	
	/** The thread. ProcessInvoiceSendEmailThread*/
	private Thread threadNotify = null;
	
	/** The runnable. ProcessInvoiceSendEmailThread*/
	ProcessInvoiceSendEmailThread runnableNotify = null;

	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread3 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread4 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread5 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread6 = null;
	
	/** The thread. */
	private Thread thread7 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread8 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread9 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread10 = null;
	
	/** The thread.ProcessInvoiceMasterThread */
	private Thread thread11 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread12 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread13 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread14 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread15 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread16 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread17 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread18 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread19 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread20 = null;
	
	/** The thread. ProcessInvoiceMasterThread*/
	private Thread thread21 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable6 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable3 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable4 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable5 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable7 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable8 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable9 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable10 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable11 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable12 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable13 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable14 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable15 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable16 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable17 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable18 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable19 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable20 = null;
	
	/** The runnable. ProcessInvoiceMasterThread*/
	ProcessInvoiceMasterThread runnable21 = null;

	/** The thread. ProcessInvoiceDistMasterThread */
	private Thread thread50 = null;
	
	/** The runnable. ProcessInvoiceDistMasterThread */
	ProcessInvoiceDistMasterThread runnable50 = null;
	
	/** The thread. ProcessInvoiceDistMasterThread */
	private Thread thread51 = null;
	
	/** The runnable. ProcessInvoiceDistMasterThread */
	ProcessInvoiceDistMasterThread runnable51 = null;
	
	/** The thread. ProcessInvoiceDistMasterThread */
	private Thread thread52 = null;
	
	/** The runnable. ProcessInvoiceDistMasterThread */
	ProcessInvoiceDistMasterThread runnable52 = null;
	
	/** The thread. ProcessInvoiceDistMasterThread */
	private Thread thread53 = null;
	
	/** The runnable. ProcessInvoiceDistMasterThread */
	ProcessInvoiceDistMasterThread runnable53 = null;
	
	/** The thread. ProcessInvoiceDistMasterThread */
	private Thread thread54 = null;
	
	/** The runnable. ProcessInvoiceDistMasterThread */
	ProcessInvoiceDistMasterThread runnable54 = null;
	
	/** The thread. ProcessInvoiceDistMasterThread */
	private Thread thread55 = null;
	
	/** The runnable. ProcessInvoiceDistMasterThread */
	ProcessInvoiceDistMasterThread runnable55 = null;
	
	/** The thread. ProcessInvoiceDistMasterThread */
	private Thread thread56 = null;
	
	/** The runnable. ProcessInvoiceDistMasterThread */
	ProcessInvoiceDistMasterThread runnable56 = null;
	
	/** The thread. ProcessInvoiceDistMasterThread */
	private Thread thread57 = null;
	
	/** The runnable. ProcessInvoiceDistMasterThread */
	ProcessInvoiceDistMasterThread runnable57 = null;
	
	/** The thread. ProcessInvoiceDistMasterThread */
	private Thread thread58 = null;
	
	/** The runnable. ProcessInvoiceDistMasterThread */
	ProcessInvoiceDistMasterThread runnable58 = null;
	
	/** The thread. ProcessInvoiceDistMasterThread */
	private Thread thread59 = null;
	
	/** The runnable. ProcessInvoiceDistMasterThread */
	ProcessInvoiceDistMasterThread runnable59 = null;
	
	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC1 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC2 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC3 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC4 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC5 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC6 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC7 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC8 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC9 = null;

	/** The thread.ProcessInvoiceMasterCreatedThread */
	private Thread threadC10 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC11 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC12 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC13 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC14 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC15 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC16 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC17 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC18 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC19 = null;

	/** The thread. ProcessInvoiceMasterCreatedThread*/
	private Thread threadC20 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC1 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC2 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC3 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC4 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC5 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC6 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC7 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC8 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC9 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC10 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC11 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC12 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC13 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC14 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC15 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC16 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC17 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC18 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC19 = null;

	/** The runnable. ProcessInvoiceMasterCreatedThread */
	ProcessInvoiceMasterCreatedThread runnableC20 = null;
	
	/**
	 * Initialize.
	 * @throws CoreException 
	 * @throws IOException 
	 */
	@PostConstruct
	public void initialize() {
		try {
			final InvoiceUtils utils = new InvoiceUtils();
			
			runnableNotify = new ProcessInvoiceSendEmailThread(utils, 0);
			threadNotify = new Thread(runnableNotify);
			threadNotify.setName("ProcessInvoiceSendEmailThread_executor");
			threadNotify.start();
			LOGGER.info("ProcessInvoiceSendEmailThread " + threadNotify.hashCode() + " has been started");
			
			runnable = new ProcessInvoiceMasterThread(utils, 1);
			thread = new Thread(runnable);
			thread.setName("ProcessInvoiceMasterThread_executor");
			thread.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread.hashCode() + " has been started");
				
			runnable3 = new ProcessInvoiceMasterThread(utils, 2);
			thread3 = new Thread(runnable3);
			thread3.setName("ProcessInvoiceMasterThread_executor");
			thread3.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread3.hashCode() + " has been started");
				
			runnable4 = new ProcessInvoiceMasterThread(utils, 3);
			thread4 = new Thread(runnable4);
			thread4.setName("ProcessInvoiceMasterThread_executor");
			thread4.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread4.hashCode() + " has been started");
				
			runnable5 = new ProcessInvoiceMasterThread(utils, 4);
			thread5 = new Thread(runnable5);
			thread5.setName("ProcessInvoiceMasterThread_executor");
			thread5.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread5.hashCode() + " has been started");
				
			runnable6 = new ProcessInvoiceMasterThread(utils, 5);
			thread6 = new Thread(runnable6);
			thread6.setName("ProcessInvoiceMasterThread_executor");
			thread6.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread6.hashCode() + " has been started");
			
			runnable7 = new ProcessInvoiceMasterThread(utils, 6);
			thread7 = new Thread(runnable7);
			thread7.setName("ProcessInvoiceMasterThread_executor");
			thread7.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread7.hashCode() + " has been started");
			
			runnable8 = new ProcessInvoiceMasterThread(utils, 7);
			thread8 = new Thread(runnable8);
			thread8.setName("ProcessInvoiceMasterThread_executor");
			thread8.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread8.hashCode() + " has been started");
			
			runnable9 = new ProcessInvoiceMasterThread(utils, 8);
			thread9 = new Thread(runnable9);
			thread9.setName("ProcessInvoiceMasterThread_executor");
			thread9.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread9.hashCode() + " has been started");
			
			runnable10 = new ProcessInvoiceMasterThread(utils, 9);
			thread10 = new Thread(runnable10);
			thread10.setName("ProcessInvoiceMasterThread_executor");
			thread10.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread10.hashCode() + " has been started");
			
			runnable11 = new ProcessInvoiceMasterThread(utils, 10);
			thread11 = new Thread(runnable11);
			thread11.setName("ProcessInvoiceMasterThread_executor");
			thread11.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread11.hashCode() + " has been started");
			
			runnable12 = new ProcessInvoiceMasterThread(utils, 11);
			thread12 = new Thread(runnable12);
			thread12.setName("ProcessInvoiceMasterThread_executor");
			thread12.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread12.hashCode() + " has been started");
			
			runnable13 = new ProcessInvoiceMasterThread(utils, 12);
			thread13 = new Thread(runnable13);
			thread13.setName("ProcessInvoiceMasterThread_executor");
			thread13.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread13.hashCode() + " has been started");
			
			runnable14 = new ProcessInvoiceMasterThread(utils, 13);
			thread14 = new Thread(runnable14);
			thread14.setName("ProcessInvoiceMasterThread_executor");
			thread14.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread14.hashCode() + " has been started");
			
			runnable15 = new ProcessInvoiceMasterThread(utils, 14);
			thread15 = new Thread(runnable15);
			thread15.setName("ProcessInvoiceMasterThread_executor");
			thread15.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread15.hashCode() + " has been started");
			
			runnable16 = new ProcessInvoiceMasterThread(utils, 15);
			thread16 = new Thread(runnable16);
			thread16.setName("ProcessInvoiceMasterThread_executor");
			thread16.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread16.hashCode() + " has been started");
			
			runnable17 = new ProcessInvoiceMasterThread(utils, 16);
			thread17 = new Thread(runnable17);
			thread17.setName("ProcessInvoiceMasterThread_executor");
			thread17.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread17.hashCode() + " has been started");
			
			runnable18 = new ProcessInvoiceMasterThread(utils, 17);
			thread18 = new Thread(runnable18);
			thread18.setName("ProcessInvoiceMasterThread_executor");
			thread18.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread18.hashCode() + " has been started");
			
			runnable19 = new ProcessInvoiceMasterThread(utils, 18);
			thread19 = new Thread(runnable19);
			thread19.setName("ProcessInvoiceMasterThread_executor");
			thread19.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread19.hashCode() + " has been started");
			
			runnable20 = new ProcessInvoiceMasterThread(utils, 19);
			thread20 = new Thread(runnable20);
			thread20.setName("ProcessInvoiceMasterThread_executor");
			thread20.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread20.hashCode() + " has been started");
			
			runnable21 = new ProcessInvoiceMasterThread(utils, 20);
			thread21 = new Thread(runnable21);
			thread21.setName("ProcessInvoiceMasterThread_executor");
			thread21.start();
			LOGGER.info("ProcessInvoiceMasterThread " + thread21.hashCode() + " has been started");
			
			runnableC1 = new ProcessInvoiceMasterCreatedThread(utils, 1);
			threadC1 = new Thread(runnableC1);
			threadC1.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC1.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC1.hashCode() + " has been started");

			runnableC2 = new ProcessInvoiceMasterCreatedThread(utils, 2);
			threadC2 = new Thread(runnableC2);
			threadC2.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC2.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC2.hashCode() + " has been started");

			runnableC3 = new ProcessInvoiceMasterCreatedThread(utils, 3);
			threadC3 = new Thread(runnableC3);
			threadC3.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC3.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC3.hashCode() + " has been started");

			runnableC4 = new ProcessInvoiceMasterCreatedThread(utils, 4);
			threadC4 = new Thread(runnableC4);
			threadC4.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC4.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC4.hashCode() + " has been started");

			runnableC5 = new ProcessInvoiceMasterCreatedThread(utils, 5);
			threadC5 = new Thread(runnableC5);
			threadC5.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC5.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC5.hashCode() + " has been started");

			runnableC6 = new ProcessInvoiceMasterCreatedThread(utils, 6);
			threadC6 = new Thread(runnableC6);
			threadC6.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC6.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC6.hashCode() + " has been started");

			runnableC7 = new ProcessInvoiceMasterCreatedThread(utils, 7);
			threadC7 = new Thread(runnableC7);
			threadC7.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC7.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC7.hashCode() + " has been started");

			runnableC8 = new ProcessInvoiceMasterCreatedThread(utils, 8);
			threadC8 = new Thread(runnableC8);
			threadC8.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC8.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC8.hashCode() + " has been started");

			runnableC9 = new ProcessInvoiceMasterCreatedThread(utils, 9);
			threadC9 = new Thread(runnableC9);
			threadC9.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC9.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC9.hashCode() + " has been started");

			runnableC10 = new ProcessInvoiceMasterCreatedThread(utils, 10);
			threadC10 = new Thread(runnableC10);
			threadC10.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC10.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC10.hashCode() + " has been started");

			runnableC11 = new ProcessInvoiceMasterCreatedThread(utils, 11);
			threadC11 = new Thread(runnableC11);
			threadC11.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC11.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC11.hashCode() + " has been started");

			runnableC12 = new ProcessInvoiceMasterCreatedThread(utils, 12);
			threadC12 = new Thread(runnableC12);
			threadC12.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC12.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC12.hashCode() + " has been started");

			runnableC13 = new ProcessInvoiceMasterCreatedThread(utils, 13);
			threadC13 = new Thread(runnableC13);
			threadC13.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC13.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC13.hashCode() + " has been started");

			runnableC14 = new ProcessInvoiceMasterCreatedThread(utils, 14);
			threadC14 = new Thread(runnableC14);
			threadC14.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC14.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC14.hashCode() + " has been started");

			runnableC15 = new ProcessInvoiceMasterCreatedThread(utils, 15);
			threadC15 = new Thread(runnableC15);
			threadC15.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC15.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC15.hashCode() + " has been started");

			runnableC16 = new ProcessInvoiceMasterCreatedThread(utils, 16);
			threadC16 = new Thread(runnableC16);
			threadC16.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC16.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC16.hashCode() + " has been started");

			runnableC17 = new ProcessInvoiceMasterCreatedThread(utils, 17);
			threadC17 = new Thread(runnableC17);
			threadC17.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC17.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC17.hashCode() + " has been started");

			runnableC18 = new ProcessInvoiceMasterCreatedThread(utils, 18);
			threadC18 = new Thread(runnableC18);
			threadC18.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC18.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC18.hashCode() + " has been started");

			runnableC19 = new ProcessInvoiceMasterCreatedThread(utils, 19);
			threadC19 = new Thread(runnableC19);
			threadC19.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC19.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC19.hashCode() + " has been started");

			runnableC20 = new ProcessInvoiceMasterCreatedThread(utils, 20);
			threadC20 = new Thread(runnableC20);
			threadC20.setName("ProcessInvoiceMasterCreatedThread_executor");
			threadC20.start();
			LOGGER.info("ProcessInvoiceMasterCreatedThread " + threadC20.hashCode() + " has been started");
				
			ReadFilesConfig configDist = new ReadFilesConfig();
			HashMap<String, String> dist = configDist.readConfigDist();
			
			runnable50 = new ProcessInvoiceDistMasterThread(utils, 0, dist.get("0"));
			thread50 = new Thread(runnable50);
			thread50.setName("ProcessInvoiceDistMasterThread_executor");
			thread50.start();
			LOGGER.info("ProcessInvoiceDistMasterThread " + thread50.hashCode() + " has been started");
			
			runnable51 = new ProcessInvoiceDistMasterThread(utils, 1, dist.get("1"));
			thread51 = new Thread(runnable51);
			thread51.setName("ProcessInvoiceDistMasterThread_executor");
			thread51.start();
			LOGGER.info("ProcessInvoiceDistMasterThread " + thread51.hashCode() + " has been started");
			
			runnable52 = new ProcessInvoiceDistMasterThread(utils, 2, dist.get("2"));
			thread52 = new Thread(runnable52);
			thread52.setName("ProcessInvoiceDistMasterThread_executor");
			thread52.start();
			LOGGER.info("ProcessInvoiceDistMasterThread " + thread52.hashCode() + " has been started");
			
			runnable53 = new ProcessInvoiceDistMasterThread(utils, 3, dist.get("3"));
			thread53 = new Thread(runnable53);
			thread53.setName("ProcessInvoiceDistMasterThread_executor");
			thread53.start();
			LOGGER.info("ProcessInvoiceDistMasterThread " + thread53.hashCode() + " has been started");
			
			runnable54 = new ProcessInvoiceDistMasterThread(utils, 4, dist.get("4"));
			thread54 = new Thread(runnable54);
			thread54.setName("ProcessInvoiceDistMasterThread_executor");
			thread54.start();
			LOGGER.info("ProcessInvoiceDistMasterThread " + thread54.hashCode() + " has been started");
			
			runnable55 = new ProcessInvoiceDistMasterThread(utils, 5, dist.get("5"));
			thread55 = new Thread(runnable55);
			thread55.setName("ProcessInvoiceDistMasterThread_executor");
			thread55.start();
			LOGGER.info("ProcessInvoiceDistMasterThread " + thread55.hashCode() + " has been started");
			
			runnable56 = new ProcessInvoiceDistMasterThread(utils, 6, dist.get("6"));
			thread56 = new Thread(runnable56);
			thread56.setName("ProcessInvoiceDistMasterThread_executor");
			thread56.start();
			LOGGER.info("ProcessInvoiceDistMasterThread " + thread56.hashCode() + " has been started");
			
			runnable57 = new ProcessInvoiceDistMasterThread(utils, 7, dist.get("7"));
			thread57 = new Thread(runnable57);
			thread57.setName("ProcessInvoiceDistMasterThread_executor");
			thread57.start();
			LOGGER.info("ProcessInvoiceDistMasterThread " + thread57.hashCode() + " has been started");
			
			runnable58 = new ProcessInvoiceDistMasterThread(utils, 8, dist.get("8"));
			thread58 = new Thread(runnable58);
			thread58.setName("ProcessInvoiceDistMasterThread_executor");
			thread58.start();
			LOGGER.info("ProcessInvoiceDistMasterThread " + thread58.hashCode() + " has been started");
			
			runnable59 = new ProcessInvoiceDistMasterThread(utils, 9, dist.get("9"));
			thread59 = new Thread(runnable59);
			thread59.setName("ProcessInvoiceDistMasterThread_executor");
			thread59.start();
			LOGGER.info("ProcessInvoiceDistMasterThread " + thread59.hashCode() + " has been started");
		} catch (IOException | TransformerConfigurationException | JAXBException | TransformerFactoryConfigurationError | CoreException e) {
			LOGGER.info("Error al instanciar los Hilos: " + e.getMessage());
		}
	}

	/**
	 * Terminate.
	 * @throws CoreException 
	 */
	@PreDestroy
	public void terminate() {
		try {
			this.threadNotify.interrupt();
			this.runnableNotify.shutdown();
			
			this.thread.interrupt();
			this.runnable.shutdown();
			
			this.thread3.interrupt();
			this.runnable3.shutdown();
			
			this.thread4.interrupt();
			this.runnable4.shutdown();
			
			this.thread5.interrupt();
			this.runnable5.shutdown();
			
			this.thread6.interrupt();
			this.runnable6.shutdown();
			
			this.thread7.interrupt();
			this.runnable7.shutdown();

			this.thread8.interrupt();
			this.runnable8.shutdown();
			
			this.thread9.interrupt();
			this.runnable9.shutdown();
			
			this.thread10.interrupt();
			this.runnable10.shutdown();
			
			this.thread11.interrupt();
			this.runnable11.shutdown();
			
			this.thread12.interrupt();
			this.runnable12.shutdown();
			
			this.thread13.interrupt();
			this.runnable13.shutdown();
			
			this.thread14.interrupt();
			this.runnable14.shutdown();
			
			this.thread15.interrupt();
			this.runnable15.shutdown();
			
			this.thread16.interrupt();
			this.runnable16.shutdown();
			
			this.thread17.interrupt();
			this.runnable17.shutdown();
			
			this.thread18.interrupt();
			this.runnable18.shutdown();
			
			this.thread19.interrupt();
			this.runnable19.shutdown();
			
			this.thread20.interrupt();
			this.runnable20.shutdown();
			
			this.thread21.interrupt();
			this.runnable21.shutdown();
			
			this.thread50.interrupt();
			this.runnable50.shutdown();
			
			this.thread51.interrupt();
			this.runnable51.shutdown();
			
			this.thread52.interrupt();
			this.runnable52.shutdown();
			
			this.thread53.interrupt();
			this.runnable53.shutdown();
			
			this.thread54.interrupt();
			this.runnable54.shutdown();
			
			this.thread55.interrupt();
			this.runnable55.shutdown();
			
			this.thread56.interrupt();
			this.runnable56.shutdown();
			
			this.thread57.interrupt();
			this.runnable57.shutdown();
			
			this.thread58.interrupt();
			this.runnable58.shutdown();
			
			this.thread59.interrupt();
			this.runnable59.shutdown();
			
			this.threadC1.interrupt();
			this.runnableC1.shutdown();

			this.threadC2.interrupt();
			this.runnableC2.shutdown();

			this.threadC3.interrupt();
			this.runnableC3.shutdown();

			this.threadC4.interrupt();
			this.runnableC4.shutdown();

			this.threadC5.interrupt();
			this.runnableC5.shutdown();

			this.threadC6.interrupt();
			this.runnableC6.shutdown();

			this.threadC7.interrupt();
			this.runnableC7.shutdown();

			this.threadC8.interrupt();
			this.runnableC8.shutdown();

			this.threadC9.interrupt();
			this.runnableC9.shutdown();

			this.threadC10.interrupt();
			this.runnableC10.shutdown();

			this.threadC11.interrupt();
			this.runnableC11.shutdown();

			this.threadC12.interrupt();
			this.runnableC12.shutdown();

			this.threadC13.interrupt();
			this.runnableC13.shutdown();

			this.threadC14.interrupt();
			this.runnableC14.shutdown();

			this.threadC15.interrupt();
			this.runnableC15.shutdown();

			this.threadC16.interrupt();
			this.runnableC16.shutdown();

			this.threadC17.interrupt();
			this.runnableC17.shutdown();

			this.threadC18.interrupt();
			this.runnableC18.shutdown();

			this.threadC19.interrupt();
			this.runnableC19.shutdown();

			this.threadC20.interrupt();
			this.runnableC20.shutdown();
		} catch (Exception e) {
			LOGGER.info("Error al cerrar los Hilos: " + e.getMessage());
		}
	}


}
