package hn.com.tigo.da.listener;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.da.dto.DaBacAsDTO;
import hn.com.tigo.da.dto.DaCardInfoDTO;
import hn.com.tigo.da.exception.CoreErrors;
import hn.com.tigo.da.exception.CoreException;
import hn.com.tigo.da.manager.DaBacAsManager;
import hn.com.tigo.da.utils.ConstansListener;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * DaBacAsCcest2ListenerThread
 * 
 * @author Laurent Caceres
 * @version 1.0.0
 * @since 20/06/2023
 */
public class DaBacAsCcest2ListenerThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for ProcessExampleMasterThread
	 * class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(DaBacAsCcestListenerThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;

	private int thread;

	public DaBacAsCcest2ListenerThread(final int thread) throws CoreException {
		try {
			initialize();
			this.thread = thread;
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error(ConstansListener.UNABLE_INIZIALIZE + e.getMessage(), e);
			System.out.println(e.getMessage());
			throw new CoreException(CoreErrors.CREATETHREAD, e);
		}

	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(1);
		LOGGER.info(ConstansListener.WORKING_CORRECTLY);
		executorService = new ThreadPoolExecutor(1, 1, 1, TimeUnit.MILLISECONDS, workingQueue);
		state = States.STARTED;
		LOGGER.info(ConstansListener.INIZIALIZE_FINALIZED);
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
	@SuppressWarnings("unchecked")
	@Override
	public void run() {
		while (state == States.STARTED) {
			DaBacAsManager manager = null;

			try {
				ServiceSessionEJBLocal<DaBacAsManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (DaBacAsManager) serviceSession.getSessionDataSource(DaBacAsManager.class, "Bank");
				List<DaBacAsDTO> listDaBacAs = manager.getListDaBacAsByCcest2();

				if (!listDaBacAs.isEmpty()) {
					for (DaBacAsDTO itemDaBacAs : listDaBacAs) {
						try {
							List<DaCardInfoDTO> listDaCardInfo = manager.getListDaCardInfo(itemDaBacAs.getCtacbs());

							if (!listDaCardInfo.isEmpty()) {
								for (DaCardInfoDTO itemDaCardInfo : listDaCardInfo) {
									Date currentDate = new Date();
									Calendar calendar = Calendar.getInstance();
									calendar.setTime(currentDate);
									calendar.add(Calendar.MINUTE, 10);

									Date newDate = calendar.getTime();

									if (itemDaCardInfo.getStatus() == 0) {
										manager.updateStatusCcest2("2", itemDaBacAs.getCtacbs());
									} else if (!itemDaCardInfo.getProcessorBank().equals("Bac")) {
										manager.updateStatusCcest2("3", itemDaBacAs.getCtacbs());
									} else if (itemDaCardInfo.getStatus() == 1
											&& itemDaCardInfo.getProcessorBank().equals("Bac")) {
										manager.saveDaBankIncluAndExclu("1", itemDaBacAs.getCtacbs(),
												itemDaCardInfo.getNoCard(),
												itemDaCardInfo.getMonth() + itemDaCardInfo.getYear(),
												itemDaCardInfo.getCycle(), newDate);
										manager.updateStatusCcest2("1", itemDaBacAs.getCtacbs());
									} else {
										manager.updateStatusCcest2("-1", itemDaBacAs.getCtacbs());
									}
								}
							} else {
								manager.updateStatusCcest2("-2", itemDaBacAs.getCtacbs());
							}

						} catch (Exception e) {
							manager.updateStatusCcest2("-1", itemDaBacAs.getCtacbs());
						}

					}
				}

			} catch (Exception e) {
				NewRelicImpl.addNewRelicError(e.getMessage());
				LOGGER.error(ConstansListener.THREAD_NAME + thread + " " + this.getClass().getName(), e);
			} finally {
				if (manager != null) {
					try {
						manager.close();
					} catch (PersistenceException e) {
						LOGGER.error(ConstansListener.THREAD_NAME + e.getMessage() + ConstansListener.THREAD_NAME
								+ this.thread, e);
					}
				}
				this.sleepThread(10000);
			}

		}
		executorService.shutdown();
	}

	private String callToService(final String noCard) {
		try {

			URL url = new URL(ConstansListener.URL_API + noCard);// your url i.e fetch data from
																	// .
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("GET");
			conn.setRequestProperty(ConstansListener.NOTIFICATION_LABEL_ACEPT_SERVICE,
					ConstansListener.NOTIFICATION_APLICATION_JSON);
			conn.setRequestProperty(ConstansListener.NOTIFICATION_LABEL_CONTENT_SERVICE,
					ConstansListener.NOTIFICATION_APLICATION_JSON);
			conn.setDoOutput(true);
			if (conn.getResponseCode() != 200) {
				throw new RuntimeException(ConstansListener.ERROR_SERVICE_NOTIFICATION + conn.getResponseCode());
			}
			InputStreamReader in = new InputStreamReader(conn.getInputStream());
			BufferedReader br = new BufferedReader(in);
			String output;
			String result = "";
			while ((output = br.readLine()) != null) {
				result += output;
			}
			conn.disconnect();
			return result;
		} catch (Exception e) {
			System.out.println(ConstansListener.EXCEPTION_SERVICE_NOTIFICATION + e);
			return null;
		}
	}

	private void sleepThread(final int milliSecounds) {
		try {
			Thread.sleep(milliSecounds);
		} catch (InterruptedException e) {
			LOGGER.error(ConstansListener.THREAD_NAME + e.getMessage(), e);
		}
	}

}
