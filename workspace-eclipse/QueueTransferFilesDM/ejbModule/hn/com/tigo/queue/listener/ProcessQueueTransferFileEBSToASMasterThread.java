/**
 * ProcessQueueTransferFileEBSToASMasterThread.java
 * ProcessQueueTransferFileEBSToASMasterThread
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.queue.listener;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.queue.as400.AbstractDriverQueue;
import hn.com.tigo.queue.manager.OcepManager;
import hn.com.tigo.queue.utils.QueueConstantListener;
import hn.com.tigo.queue.utils.SFtpDriver;
import hn.com.tigo.queue.utils.States;

/**
 * ProcessQueueTransferFileEBSToASMasterThread.
 * 
 * Class that allows you to start the process of move file between ebs to as400
 *
 * @author BaaS
 * @version 1.0.0
 * @since 01/12/2023
 */
public class ProcessQueueTransferFileEBSToASMasterThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for
	 * ProcessQueueTransferFileEBSToASMasterThread class.
	 */
	private static final Logger LOGGER = Logger.getLogger(ProcessQueueTransferFileEBSToASMasterThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;

	public HashMap<String, String> params;

	Timer timer = new Timer();

	int contador;

	/**
	 * Instantiates a new scheduler master thread.
	 */
	@SuppressWarnings("unchecked")
	public ProcessQueueTransferFileEBSToASMasterThread(final int thread) {
		OcepManager manager = null;
		try {
			ServiceSessionEJBLocal<OcepManager> serviceSession = ServiceSessionEJB.getInstance();
			manager = (OcepManager) serviceSession.getSessionDataSource(OcepManager.class,
					QueueConstantListener.DATASOURCE_CPE);
			params = manager.listAllParam();
			timer();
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
		timer.cancel();
		executorService.shutdownNow();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Thread#run()
	 */
	@Override
	public void run() {
		AbstractDriverQueue connqueue = null;
		final SFtpDriver ftpDriver = new SFtpDriver();
		while (state == States.STARTED) {
			long startTime = 0;
			boolean connectSftp = false;
			String inputStream = null;
			try {
				if (connqueue == null) {
					connqueue = new AbstractDriverQueue(params.get("SERVER_AS_FTP"), params.get("USER_AS_FTP"),
							params.get("PASS_AS_FTP"), params.get("LIB_AS_FTP"), "");
					// connqueue = new AbstractDriverQueue("192.168.0.231","USRCPE","SRCP2015",
					// params.get("LIB_AS_FTP"), "");
				}
				connectSftp = ftpDriver.conection(params.get("SERVER_FTP_EBS"),
						Integer.valueOf(params.get("PORT_FTP_EBS")), params.get("USER_SSH_EBS"),
						params.get("PATH_SSH_EBS"));
				if (!connectSftp) {
					throw new Exception("Connection Reset SFTP Retry");
				} else {
					if (ftpDriver.exitsDirectory(params.get("NEW_PATH_EBS_AS"))) {
						ftpDriver.changeDirectory(params.get("NEW_PATH_EBS_AS"));
						String[] pendingFiles = ftpDriver.fileName(params.get("NEW_PATH_EBS_AS"));
						if (pendingFiles != null) {
							for (String file : pendingFiles) {
								if (file.toString().endsWith(params.get("EXT_EBS_AS"))) {
									String[] fileName = file.toString().split("\\.");
									fileName = fileName[0].split("_");
									inputStream = ftpDriver
											.readFile(params.get("NEW_PATH_EBS_AS_CON_PLECA") + file.toString());

	                                String[] linesInputStream = inputStream.split("\n");
	                                if (linesInputStream.length > 2) {
	                                    continue; 
	                                }
	                                
	                                int parseQuantity = Integer.parseInt(params.get("NEW_PATH_EBS_AS_CON_PLECA"));

									// Parseo del los archivos RP
									if (file.startsWith("RP")) {
										String[] lines = inputStream.split("\n");
										String[] header = lines[0].split("\\|");
										int quantity = Integer.parseInt(header[5]);
										if (quantity > parseQuantity) {
											int numLines = quantity / parseQuantity;
											int rest = quantity % parseQuantity;
											StringBuilder newInputStream = new StringBuilder();
											for (int i = 0; i < numLines; i++) {
												newInputStream.append(header[0]).append("|").append(header[1])
														.append("|").append(header[2]).append("|").append(header[3])
														.append("|").append(header[4]).append("|").append(parseQuantity).append("|")
														.append(header[6]).append("|").append(header[7]).append("|")
														.append(header[8]).append("|").append(header[9]).append("|")
														.append(header[10]).append("|").append(header[11]).append("|")
														.append(header[12]).append("\n");
											}
											if (rest > 0) {
												newInputStream.append(header[0]).append("|").append(header[1])
														.append("|").append(header[2]).append("|").append(header[3])
														.append("|").append(header[4]).append("|").append(rest)
														.append("|").append(header[6]).append("|").append(header[7])
														.append("|").append(header[8]).append("|").append(header[9])
														.append("|").append(header[10]).append("|").append(header[11])
														.append("|").append(header[12]).append("\n");
											}
											inputStream = newInputStream.toString();
										}
									}

									ftpDriver.moveFile(params.get("NEW_PATH_EBS_AS_CON_PLECA"),
											params.get("NEW_PATH_EBS_AS_ARCHIVE"), file.toString());
									SimpleDateFormat formatFileEBS = new SimpleDateFormat("yyyyMMdd");
									Date fechaArchivo = formatFileEBS.parse(fileName[1]);
									String monthDateFormat = "MM";
									SimpleDateFormat mdf = new SimpleDateFormat(monthDateFormat);
									String dayDateFormat = "dd";
									SimpleDateFormat ddf = new SimpleDateFormat(dayDateFormat);
									String fileNameAS = fileName[0] + mdf.format(fechaArchivo)
											+ ddf.format(fechaArchivo) + zeroBefore(String.valueOf(contador),
													4 - String.valueOf(contador).length());
									// connqueue.openFTP("192.168.0.231","USROCEP","t1g@2023",
									// params.get("LIB_AS_FTP"), fileNameAS, inputStream);
									connqueue.openFTP(params.get("SERVER_AS_FTP"), params.get("USER_AS_FTP"),
											params.get("PASS_AS_FTP"), params.get("LIB_AS_FTP"), fileNameAS,
											inputStream);
									contador += 1;
								}
							}
						}
					}
				}
			} catch (Exception error) {
				LOGGER.error(QueueConstantListener.NAME_LISTENER + this.getClass().getName()
						+ QueueConstantListener.MESSAGE_ERROR_PROCESS, error);
				NewRelicImpl.addNewRelicError(error);
			} finally {
				long endTime = System.nanoTime(); // Se guarda el tiempo final del proceso.
				long duration = (endTime - startTime); // Se calcula el tiempo que tomo procesar los datos.
				NewRelicImpl.addNewRelicMetric("ProcessQueueTransferFileEBSToASMasterThread", duration / 1000000);
				startTime = 0;
				if (ftpDriver != null) {
					try {
						ftpDriver.disconet();
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
				if (connqueue != null) {
					if (state != States.STARTED) {
						connqueue.disconnectService();
						connqueue = null;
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

	private String zeroBefore(final String value, final int numeber) {
		String correlativo = value;
		for (int i = 0; i < numeber; i++) {
			correlativo = "0" + correlativo;
		}
		return correlativo;
	}

	/**
	 * Gets the executor service.
	 *
	 * @return the executor service
	 */
	public ThreadPoolExecutor getExecutorService() {
		return executorService;
	}

	public void timer() {

		Calendar date = Calendar.getInstance();
		date.set(Calendar.HOUR, 00);
		date.set(Calendar.MINUTE, 00);
		date.set(Calendar.SECOND, 01);
		date.set(Calendar.MILLISECOND, 0);
		timer.schedule(new TimerTask() {
			@Override
			public void run() {
				contador = 1;
			}
		}, date.getTime(), 1000 * 60 * 60 * 24);
	}
}
