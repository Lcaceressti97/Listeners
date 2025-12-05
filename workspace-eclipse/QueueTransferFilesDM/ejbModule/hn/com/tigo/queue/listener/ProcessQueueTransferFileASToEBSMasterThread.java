/**
 * ProcessQueueTransferFileASToEBSMasterThread.java
 * ProcessQueueTransferFileASToEBSMasterThread
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.queue.listener;

import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.queue.as400.AbstractDriverQueue;
import hn.com.tigo.queue.dto.GenerationReportInvDTO;
import hn.com.tigo.queue.manager.AsdcmmssiManager;
import hn.com.tigo.queue.manager.OcepManager;
import hn.com.tigo.queue.utils.QueueConstantListener;
import hn.com.tigo.queue.utils.SFtpDriver;
import hn.com.tigo.queue.utils.States;

/**
 * ProcessQueueTransferFileASToEBSMasterThread.
 * 
 * Class that allows you to start the process of move files between as400 to
 * ebs.
 *
 * @author BaaS
 * @version 1.0.0
 * @since 01/12/2023
 */
public class ProcessQueueTransferFileASToEBSMasterThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for
	 * ProcessQueueTransferFileASToEBSMasterThread class.
	 */
	private static final Logger LOGGER = Logger.getLogger(ProcessQueueTransferFileASToEBSMasterThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;

	public HashMap<String, String> params;

	/**
	 * Instantiates a new scheduler master thread.
	 */
	@SuppressWarnings("unchecked")
	public ProcessQueueTransferFileASToEBSMasterThread(final int thread) {
		OcepManager manager = null;

		try {
			ServiceSessionEJBLocal<OcepManager> serviceSession = ServiceSessionEJB.getInstance();
			manager = (OcepManager) serviceSession.getSessionDataSource(OcepManager.class,
					QueueConstantListener.DATASOURCE_CPE);

			params = manager.listAllParam();

			initialize();
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error(QueueConstantListener.UNABLE_INITIALIZE + e.getMessage(), e);
		} finally {
			if (manager != null) {
				try {
					manager.close();
				} catch (PersistenceException e) {
					LOGGER.error(QueueConstantListener.COULD_NOT_CLOSE);
				}
			}
		}

	}

	/**
	 * Method that allow to initialize the executor thread.
	 *
	 * @throws ScheduleCacheException  the schedule cache exception
	 * @throws ServiceLocatorException the service locator exception
	 */
	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(1);
		LOGGER.info("workingQueue correctly");
		executorService = new ThreadPoolExecutor(1, 1, 1, TimeUnit.MILLISECONDS, workingQueue);
		// Starting master thread
		state = States.STARTED;
		LOGGER.info("Iinitialize Finalized.");
	}

	/**
	 * Shutdown.
	 */
	public void shutdown() {
		state = States.SHUTTINGDOWN;
		executorService.shutdownNow();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Thread#run()
	 */
	@Override
	public void run() {
		// AbstractDriverQueue connqueue = null;
		AbstractDriverQueue connftp = null;
		AsdcmmssiManager asdcmmssiManager = null;

		while (state == States.STARTED) {
			long startTime = 0;

			try {
				ServiceSessionEJBLocal<AsdcmmssiManager> serviceSessionAsd = ServiceSessionEJB.getInstance();
				asdcmmssiManager = (AsdcmmssiManager) serviceSessionAsd.getSessionDataSource(AsdcmmssiManager.class,
						QueueConstantListener.DATASOURCE_ASDCMMSSI);

				List<GenerationReportInvDTO> listReportInv = asdcmmssiManager.getReportInvByStatus();
				if (connftp == null) {

					// connqueue = new AbstractDriverQueue(params.get("IP_AS400_DM"),
					// params.get("USER_AS400_DM"),
					// params.get("PASS_AS400_DM"), params.get("LIB_QUEUE_AS_EBS"),
					// params.get("QUEUE_AS_EBS"));

					connftp = new AbstractDriverQueue(params.get("SERVER_AS_FTP"), params.get("USER_AS_FTP"),
							params.get("PASS_AS_FTP"), "LIBIVN120", params.get("QUEUE_AS_EBS"));
				}
				if (!listReportInv.isEmpty()) {
					for (GenerationReportInvDTO reportInv : listReportInv) {
						startTime = System.nanoTime();
						String fileContent = new String(Base64.getDecoder().decode(reportInv.getReportInv()));
						LOGGER.info("ReportInv: " + fileContent);

						if (fileContent != null) {
							startTime = System.nanoTime();
							String[] trama = fileContent.split("\\|");
							final SFtpDriver ftpDriver = new SFtpDriver();
							boolean connectSftp = false;

							try {
								connectSftp = ftpDriver.conection(params.get("SERVER_FTP_EBS"),
										Integer.valueOf(params.get("PORT_FTP_EBS")), params.get("USER_SSH_EBS"),
										params.get("PATH_SSH_EBS"));
								if (!connectSftp) {
									throw new Exception("Connection Reset SFTP Retry");
								} else {
									String file;
									file = connftp.openReadFTP(params.get("SERVER_AS_FTP"), params.get("USER_AS_FTP"),
											params.get("PASS_AS_FTP"), params.get("LIB_AS_FTP"), trama[1]);
									ftpDriver.saveFile(fileContent.getBytes(), file + ".txt",
											params.get("PATH_AS_EBS_SIN_PLECA"));
								}
							} catch (Exception e) {
								LOGGER.error(QueueConstantListener.NAME_LISTENER + this.getClass().getName()
										+ QueueConstantListener.MESSAGE_ERROR_PROCESS, e);
							} finally {
								ftpDriver.disconet();
							}
							asdcmmssiManager.updateStatus(1, reportInv.getId());
						}

					}
				}

				/*
				String tramaComplete = connqueue.readQueue();
				LOGGER.info("Trama Cola AS: " + tramaComplete);
				if (tramaComplete != null) {
					startTime = System.nanoTime();
					String[] trama = tramaComplete.split("\\|");
					final SFtpDriver ftpDriver = new SFtpDriver();
					boolean connectSftp = false;
					try {
						connectSftp = ftpDriver.conection(params.get("SERVER_FTP_EBS"),
								Integer.valueOf(params.get("PORT_FTP_EBS")), params.get("USER_SSH_EBS"),
								params.get("PATH_SSH_EBS"));
						if (!connectSftp) {
							throw new Exception("Connection Reset SFTP Retry");
						} else {
							String file;
							file = connftp.openReadFTP(params.get("SERVER_AS_FTP"), params.get("USER_AS_FTP"),
									params.get("PASS_AS_FTP"), params.get("LIB_AS_FTP"), trama[1]);
							ftpDriver.saveFile(file.getBytes(), trama[1] + ".txt", params.get("PATH_AS_EBS_SIN_PLECA"));
						}
					} catch (Exception e) {
						LOGGER.error(QueueConstantListener.NAME_LISTENER + this.getClass().getName()
								+ QueueConstantListener.MESSAGE_ERROR_PROCESS, e);
					} finally {
						ftpDriver.disconet();
					}

				}
				*/

			} catch (Exception error) {
				LOGGER.error(QueueConstantListener.NAME_LISTENER + this.getClass().getName()
						+ QueueConstantListener.MESSAGE_ERROR_PROCESS, error);
				NewRelicImpl.addNewRelicError(error);
			} finally {
				long endTime = System.nanoTime(); // Se guarda el tiempo final del proceso.
				long duration = (endTime - startTime); // Se calcula el tiempo que tomo procesar los datos.
				NewRelicImpl.addNewRelicMetric("ProcessQueueTransferFileASToEBSMasterThread", duration / 1000000); // Se
																													// manda
																													// //
																													// como
																													// metrica.
				startTime = 0;
				/*
				 * if (connqueue != null) { if (state != States.STARTED) {
				 * connqueue.disconnectService(); connqueue = null; } }
				 */
				if (connftp != null) {
					if (state != States.STARTED) {
						connftp.disconnectService();
						connftp = null;
					}
				}
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
		executorService.shutdown();
	}

	/**
	 * Gets the executor service.
	 *
	 * @return the executor service
	 */
	public ThreadPoolExecutor getExecutorService() {
		return executorService;
	}

}
