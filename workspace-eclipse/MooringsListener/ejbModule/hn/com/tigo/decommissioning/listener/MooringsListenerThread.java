package hn.com.tigo.decommissioning.listener;

import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.decommissioning.dto.MooringBillingDTO;
import hn.com.tigo.decommissioning.dto.MooringDTO;
import hn.com.tigo.decommissioning.exception.CoreErrors;
import hn.com.tigo.decommissioning.exception.CoreException;
import hn.com.tigo.decommissioning.manager.MooringManager;
import hn.com.tigo.decommissioning.utils.ConstansListener;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;

public class MooringsListenerThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for MooringsListenerThread
	 * class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(MooringsListenerThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;

	private int thread;

	public MooringsListenerThread(final int thread) throws CoreException {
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
			MooringManager manager = null;

			try {
				ServiceSessionEJBLocal<MooringManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (MooringManager) serviceSession.getSessionDataSource(MooringManager.class, "asdcmmssi");
				List<MooringBillingDTO> listMooringBilling = manager.getListExpiredMoorings();

				if (!listMooringBilling.isEmpty()) {
					for (MooringBillingDTO mooringBillingDTO : listMooringBilling) {
						try {
							manager.updateStatus("V", mooringBillingDTO.getId());
							List<MooringDTO> listMooring = manager
									.getMooringsByIdMooringBilling(mooringBillingDTO.getId());
							if (!listMooring.isEmpty()) {
								for (MooringDTO itemlistMooring : listMooring) {
									manager.updateStatusMooring(1, itemlistMooring.getIdMooringBilling());
								}
							}
						} catch (Exception e) {
							e.printStackTrace();
							LOGGER.error("Error al procesar MooringBillingDTO con ID: " + mooringBillingDTO.getId(), e);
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
					LOGGER.error("Error al cerrar el InvoiceCancellationProcessManager", e);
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
