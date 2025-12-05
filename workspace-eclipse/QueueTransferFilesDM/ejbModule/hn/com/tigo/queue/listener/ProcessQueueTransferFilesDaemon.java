package hn.com.tigo.queue.listener;

import java.io.IOException;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import org.apache.log4j.Logger;

/**
 * ProcessQueueTransferFilesDaemon.
 * 
 * Class that allows you to start the process transfer files between as400 and ebs.
 *
 * @author BaaS
 * @version 1.0.0
 * @since 01/12/2023
 */
@Singleton
@Startup
public class ProcessQueueTransferFilesDaemon {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(ProcessQueueTransferFilesDaemon.class);

	/** The thread. */
	private Thread thread;

	ProcessQueueTransferFileEBSToASMasterThread runnable = null;
	
	/** The thread. */
	private Thread thread2;

	ProcessQueueTransferFileASToEBSMasterThread runnable2 = null;

	/**
	 * Initialize.
	 * 
	 * @throws IOException
	 */
	@PostConstruct
	public void initialize() {
		runnable = new ProcessQueueTransferFileEBSToASMasterThread(1);
		thread = new Thread(runnable);
		thread.setName("ProcessQueueTransferFileEBSToASMasterThread_executor: ReadQueueSendEmail");
		thread.start();
		LOGGER.info("ProcessQueueTransferFileEBSToASMasterThread " + thread.hashCode() + " has been started: TransferFileEBSToAS");
		
		runnable2 = new ProcessQueueTransferFileASToEBSMasterThread(2);
		thread2 = new Thread(runnable2);
		thread2.setName("ProcessQueueTransferFileASToEBSMasterThread_executor: ReadQueueSendEmail");
		thread2.start();
		LOGGER.info("ProcessQueueTransferFileASToEBSMasterThread " + thread2.hashCode() + " has been started: TransferFileASToEBS");
	}

	/**
	 * Terminate Threads.
	 */
	@PreDestroy
	public void terminate() {
		runnable.shutdown();
		this.thread.interrupt();
		LOGGER.info("ProcessQueueTransferFileEBSToASMasterThread " + thread.hashCode() + " has been stopped");
		
		runnable2.shutdown();
		this.thread2.interrupt();
		LOGGER.info("ProcessQueueTransferFileASToEBSMasterThread " + thread2.hashCode() + " has been stopped");
	}

}
