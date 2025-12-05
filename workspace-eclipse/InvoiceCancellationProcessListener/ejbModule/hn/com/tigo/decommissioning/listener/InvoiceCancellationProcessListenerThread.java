package hn.com.tigo.decommissioning.listener;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.decommissioning.dto.BillingDTO;
import hn.com.tigo.decommissioning.dto.ChannelDTO;
import hn.com.tigo.decommissioning.dto.InvoiceDetailDTO;
import hn.com.tigo.decommissioning.exception.CoreErrors;
import hn.com.tigo.decommissioning.exception.CoreException;
import hn.com.tigo.decommissioning.manager.InvoiceCancellationProcessManager;
import hn.com.tigo.decommissioning.response.AuthenticationBsimResponse;
import hn.com.tigo.decommissioning.services.AuthenticationBsimService;
import hn.com.tigo.decommissioning.services.ReleaseSerialBsimService;
import hn.com.tigo.decommissioning.utils.ConstansListener;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;

public class InvoiceCancellationProcessListenerThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for ProcessExampleMasterThread
	 * class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(InvoiceCancellationProcessListenerThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;

	private int thread;

	public InvoiceCancellationProcessListenerThread(final int thread) throws CoreException {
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
			InvoiceCancellationProcessManager manager = null;
			AuthenticationBsimService authenticationService = new AuthenticationBsimService();
			ReleaseSerialBsimService releaseSerialBsimService = new ReleaseSerialBsimService();
			try {
				ServiceSessionEJBLocal<InvoiceCancellationProcessManager> serviceSession = ServiceSessionEJB
						.getInstance();
				manager = (InvoiceCancellationProcessManager) serviceSession
						.getSessionDataSource(InvoiceCancellationProcessManager.class, "asdcmmssi");
				List<BillingDTO> listBilling = manager.getListUnissuedInvoices();
				final HashMap<String, String> params = manager.listAllParamByIdApplication(1000);

				if (!listBilling.isEmpty()) {
					for (BillingDTO billingDTO : listBilling) {
						try {
							String expirationDays = params.get("EXPIRATION_DAYS");
							String cancellationDescription = params.get("INVOICE_CANCELLATION_DESCRIPTION");
							String cancellationUser = params.get("CANCELLATION_USER");
							Date invoiceCreationDate = billingDTO.getCreated();
							Date currentDate = new Date();

							if (hasExpired(invoiceCreationDate, Integer.parseInt(expirationDays))) {
								List<ChannelDTO> channelDTO = manager.getChannelById(billingDTO.getChannel());

								
								// Liberacion de números de serie
								if (channelDTO.get(0).getReleaseSerialNumber() == 1) {
									for (InvoiceDetailDTO detail : billingDTO.getInvoiceDetails()) {

										if (detail.getSerieOrBoxNumber() != null
												&& !detail.getSerieOrBoxNumber().isEmpty()) {

											AuthenticationBsimResponse accessToken = authenticationService
													.getAccessToken();

											List<InvoiceDetailDTO> detailList = Arrays.asList(detail);
											releaseSerialBsimService.releaseSeries(accessToken.getAccess_token(),
													billingDTO.getInventoryType(), detail.getModel(),
													billingDTO.getWarehouse(), billingDTO.getSubWarehouse(),
													detailList);
										}
									}
								}

								manager.updateStatus(5, billingDTO.getId());
								manager.saveControlCancellation(billingDTO.getId(), 1, cancellationDescription,
										cancellationUser, currentDate);
							}
						} catch (Exception e) {
							e.printStackTrace();
							LOGGER.error("Error al procesar BillingDTO con ID: " + billingDTO.getId(), e);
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

	private boolean hasExpired(Date creationDate, int expirationDays) {

		java.util.Date utilDate = new java.util.Date(creationDate.getTime());

		LocalDate currentDate = LocalDate.now();
		LocalDate invoiceLocalDate = utilDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		LocalDate expirationDate = invoiceLocalDate.plusDays(expirationDays);

		return currentDate.isAfter(expirationDate);
	}

	private void sleepThread(final int milliSecounds) {
		try {
			Thread.sleep(milliSecounds);
		} catch (InterruptedException e) {
			LOGGER.error(ConstansListener.THREAD_NAME + e.getMessage(), e);
		}
	}
}
