package hn.com.tigo.bsim.listener;

import java.util.Base64;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.bsim.dto.SimcardModelDTO;
import hn.com.tigo.bsim.dto.SimcardOrderControlDTO;
import hn.com.tigo.bsim.exception.CoreErrors;
import hn.com.tigo.bsim.exception.CoreException;
import hn.com.tigo.bsim.manager.SimcardManager;
import hn.com.tigo.bsim.utils.ConstansListener;
import hn.com.tigo.bsim.utils.EncryptDecrypt;
import hn.com.tigo.bsim.utils.ExtractDataFromFile;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;

/**
 * SimcardListenerThread
 * 
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 28/11/2023
 */
public class SimcardListenerThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for ProcessExampleMasterThread
	 * class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(SimcardListenerThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;

	private int thread;

	public SimcardListenerThread(final int thread) throws CoreException {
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

	@SuppressWarnings("unchecked")
	@Override
	public void run() {
		while (state == States.STARTED) {
			SimcardManager manager = null;

			try {
				ServiceSessionEJBLocal<SimcardManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (SimcardManager) serviceSession.getSessionDataSource(SimcardManager.class, "asdcmmssi");
				List<SimcardOrderControlDTO> listSimcardOrderControl = manager.getSimcardOrderControlFile();

				if (!listSimcardOrderControl.isEmpty()) {
					for (SimcardOrderControlDTO simcardOrderControlDTO : listSimcardOrderControl) {
						try {

							String orderDetailFile = new String(
									Base64.getDecoder().decode(simcardOrderControlDTO.getOrderDetailFile()));

							String[] varOutDetails = ExtractDataFromFile.extractVarOutDetails(orderDetailFile);

							SimcardModelDTO simcardModel = manager
									.getSimcardModelById(Long.parseLong(simcardOrderControlDTO.getModel()));
							for (String detail : varOutDetails) {

								String[] details = detail.split(" ");

								// String icc = EncryptDecrypt.encript(details[0]);
								// String imsid = EncryptDecrypt.encript(details[1]);
								String imsib = EncryptDecrypt.encript(details[2]);
								String ki = EncryptDecrypt.encript(details[3]);
								String pin1 = EncryptDecrypt.encript(details[4]);
								String puk1 = EncryptDecrypt.encript(details[5]);
								String pin2 = EncryptDecrypt.encript(details[6]);
								String puk2 = EncryptDecrypt.encript(details[7]);
								String adm1 = EncryptDecrypt.encript(details[8]);
								String adm2 = EncryptDecrypt.encript(details[9]);
								String adm3 = EncryptDecrypt.encript(details[10]);
								String acc = EncryptDecrypt.encript(details[11]);

								manager.saveSimcardDetail(simcardOrderControlDTO.getId(), details[0], details[1], imsib,
										ki, pin1, puk1, pin2, puk2, adm1, adm2, adm3, acc, "R", null,
										null, null, simcardModel.getSimModel(), null);

								manager.updateStatusOrderControl("R", simcardOrderControlDTO.getId());
							}

						} catch (Exception e) {
							e.printStackTrace();
							LOGGER.error("Error al procesar simcardOrderControlDTO con ID: "
									+ simcardOrderControlDTO.getId(), e);
						}
					}
				}
			} catch (Exception e) {
				NewRelicImpl.addNewRelicError(e.getMessage());
				LOGGER.error(ConstansListener.THREAD_NAME + thread + " " + this.getClass().getName(), e);
			} finally {
				try {
					if (manager != null) {
						manager.close();
					}
				} catch (Exception e) {
					LOGGER.error("Error al cerrar el SimcardManager", e);
				}
				this.sleepThread(10000);
			}
		}

		executorService.shutdown();
	}

	private void sleepThread(final int milliSecounds) {
		try {
			Thread.sleep(milliSecounds);
		} catch (InterruptedException e) {
			LOGGER.error(ConstansListener.THREAD_NAME + e.getMessage(), e);
		}
	}
}
