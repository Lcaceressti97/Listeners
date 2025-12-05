package hn.com.tigo.invoice.listener;

import java.net.MalformedURLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.core.exception.CoreErrors;
import hn.com.tigo.core.exception.CoreException;
import hn.com.tigo.core.invoice.dto.ConfigFileStatusDTO;
import hn.com.tigo.core.invoice.dto.ListenerDistFileDTO;
import hn.com.tigo.core.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.core.invoice.manager.InvoiceManager;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.utils.States;
import hn.com.tigo.invoice.service.EmailServiceProvider;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.resources.emailservice.SentDTO;
import hn.tigo.resources.emailservice.ToDto;

public class ProcessInvoiceSendEmailThread extends Thread {
	/**
	 * This attribute will store an instance of log4j for
	 * ProcessInvoiceProcessDistMasterThread class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(ProcessInvoiceSendEmailThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;

	private InvoiceUtils utils = null;

	private int thread;

	EmailServiceProvider serviceEmail;
	

	public ProcessInvoiceSendEmailThread(final InvoiceUtils utils, final int thread) throws CoreException {
		try {
			initialize();
			this.utils = utils;
			this.thread = thread;
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error("Unable to initialize : " + e.getMessage(), e);
			throw new CoreException(CoreErrors.CREATETHREAD, e);
		}
	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(100);
		LOGGER.info("workingQueue correctly");
		executorService = new ThreadPoolExecutor(1, 1, 1, TimeUnit.MILLISECONDS, workingQueue);
		// Starting master thread
		state = States.STARTED;
		LOGGER.info("Iinitialize Finalized.");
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
			InvoiceManager manager = null;
			try {
				long startTime = System.nanoTime();
				ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class,
						InvoiceConstantListener.DATASOURCE_CPE);
				final HashMap<String, String> params = manager.listAllParamByProcess(1001);
				serviceEmail = new EmailServiceProvider(params.get("EMAIL_SERVICE_PROVIDER"));
				List<ListenerProcessFileDTO> dirProcess = manager.getListProcessFile(1);
				if (!dirProcess.isEmpty()) {
					for (ListenerProcessFileDTO pro : dirProcess) {
						List<ConfigFileStatusDTO> validAllProcess = manager.getValidAllThread(pro.getId(), 2);
						if (!validAllProcess.isEmpty()) {
							if (validAllProcess.size() == 10) {
								Calendar dateInit = Calendar.getInstance();
								dateInit.setTime(pro.getDateInit());
								pro.setCountFiles(0);
								manager.updateProcess(utils.contructDTO(pro, dateInit, Calendar.getInstance(), 2));
								try {
									sendEmailStatus2(params.get("EMAILS_EXTRACCION_XML"), pro.getCycle(), params.get("SYSTEMS"));
								} catch (Exception ex) {
									NewRelicImpl.addNewRelicError(ex);
									LOGGER.info(InvoiceConstantListener.ERROR_PROCESS_NOTIFICATION + ex.getMessage());
								}
								if (pro.getRecurrent() == 1) {
									SimpleDateFormat df = new SimpleDateFormat(InvoiceConstantListener.SIMPLE_DATE_FORMAT_NOTIFICATION);
									Date cycleDate = df.parse(pro.getCycle());
									Calendar cycleCalendar = Calendar.getInstance();
									cycleCalendar.setTime(cycleDate);
									cycleCalendar.add(Calendar.MONTH, 1);
									pro.setCycle(df.format(cycleCalendar.getTime()));
									manager.saveProcess(pro);
								}
							}
						}
					}
				}
				List<ListenerProcessFileDTO> dirProcess2 = manager.getListProcessFile(3);
				if (!dirProcess2.isEmpty()) {
					for (ListenerProcessFileDTO pro2 : dirProcess2) {
						List<ListenerDistFileDTO> dirPaths = manager.getListDistFileAll(pro2.getId(), 0);
						if (dirPaths.isEmpty()) {
							ListenerProcessFileDTO processFile = manager.getListProcessFileById(pro2.getId());
							if (processFile != null) {
								try {
									if (processFile.getStatus() == 3) {
										sendEmail(params.get("EMAILS_GENERACION_PDF"), pro2.getCycle(), params.get("SYSTEMS"));
									}
								} catch (Exception ex) {
									NewRelicImpl.addNewRelicError(ex);
									LOGGER.info(InvoiceConstantListener.ERROR_PROCESS_NOTIFICATION + ex.getMessage());
								}
							}
							Calendar dateInit = Calendar.getInstance();
							dateInit.setTime(pro2.getDateInit());
							if("1".equalsIgnoreCase(params.get("NOTIFY_AUTOMATIC"))) {
								manager.updateProcess(utils.contructDTO(pro2, dateInit, Calendar.getInstance(), 7));
							}else {
								manager.updateProcess(utils.contructDTO(pro2, dateInit, Calendar.getInstance(), 4));
							}
						}
					}
				}
				long endTime = System.nanoTime();
				long duration = (endTime - startTime);
				NewRelicImpl.addNewRelicMetric("Custom/ProcessInvoiceSendEmail",duration / 1000000);
			} catch (Exception error) {
				NewRelicImpl.addNewRelicError(error);
				LOGGER.error(InvoiceConstantListener.NAME_LISTENER + this.getClass().getName()
						+ InvoiceConstantListener.MESSAGE_ERROR_PROCESS + this.thread, error);
			} finally {
				if (manager != null) {
					try {
						manager.close();
					} catch (PersistenceException e) {
						NewRelicImpl.addNewRelicError(e);
						LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
					}
				}
				this.sleepThread(20000);

			}
		}
		executorService.shutdown();
	}

	/**
	 * Shutdown.
	 */
	public void shutdown() {
		state = States.SHUTTINGDOWN;
		executorService.shutdownNow();
	}

	private void sleepThread(final int milliSecounds) {
		try {
			Thread.sleep(milliSecounds);
		} catch (InterruptedException e) {
			LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
		}
	}

	private void sendEmailStatus2(final String correos, final String cycle, final String sistema) throws MalformedURLException {
		SentDTO sendTo = new SentDTO();
		String[] emails = correos.split(";");
		for (String ml : emails) {
			ToDto email = new ToDto();
			email.setTo(ml);
			sendTo.getSend().add(email);
		}
		serviceEmail.sendMessage(InvoiceConstantListener.TITLE_INVOICE_PROCESS + cycle, sendTo, "", InvoiceConstantListener.TITLE_EMAIL_INVOICE_BILL_RUN + cycle,
				InvoiceConstantListener.PROCESS_EXTRACT_XML_COMPLETE + cycle + InvoiceConstantListener.LABEL_SISTEMA + sistema,
				null);
	}

	private void sendEmail(final String correos, final String cycle, final String sistema) throws MalformedURLException {
		SentDTO sendTo = new SentDTO();
		String[] emails = correos.split(";");
		for (String ml : emails) {
			ToDto email = new ToDto();
			email.setTo(ml);
			sendTo.getSend().add(email);
		}
		serviceEmail.sendMessage(InvoiceConstantListener.TITLE_INVOICE_PROCESS + cycle, sendTo, "", InvoiceConstantListener.TITLE_EMAIL_INVOICE_BILL_RUN + cycle,
				InvoiceConstantListener.PROCESS_PDF_COMPLETE + cycle + InvoiceConstantListener.LABEL_SISTEMA + sistema, null);
	}
}
