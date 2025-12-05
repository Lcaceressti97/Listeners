package hn.com.tigo.decommissioning.listener;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.decommissioning.dto.LogsDTO;
import hn.com.tigo.decommissioning.exception.CoreErrors;
import hn.com.tigo.decommissioning.exception.CoreException;
import hn.com.tigo.decommissioning.manager.ProcessEmailNotifyDecomManager;
import hn.com.tigo.decommissioning.utils.ConstansListener;
import hn.com.tigo.decommissioning.utils.EmailServiceProvider;
import hn.com.tigo.decommissioning.utils.EmailTableBuilder;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.resources.emailservice.AttachmentsDTO;
import hn.tigo.resources.emailservice.GeneralResponse;
import hn.tigo.resources.emailservice.SentDTO;
import hn.tigo.resources.emailservice.ToDto;

/**
 * ProcessEmailNotifyDecomListenerThread.
 * 
 *
 * @author Laurent G, Caceres
 * @version 1.0.0
 * @since 08/02/2024
 */
public class ProcessEmailNotifyDecomListenerThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for ProcessExampleMasterThread
	 * class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(ProcessEmailNotifyDecomListenerThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;

	private int thread;

	EmailServiceProvider serviceEmail;

	public ProcessEmailNotifyDecomListenerThread(final int thread) throws CoreException {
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
			ProcessEmailNotifyDecomManager manager = null;
			try {
				ServiceSessionEJBLocal<ProcessEmailNotifyDecomManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (ProcessEmailNotifyDecomManager) serviceSession
						.getSessionDataSource(ProcessEmailNotifyDecomManager.class, "asdcmmssi");

				String currentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yy"));

				List<LogsDTO> listMeaLogs = manager.getLogs("MEA_LOGS", currentDate);
				List<LogsDTO> listAnLogs = manager.getLogs("CN_LOGS", currentDate);
				List<LogsDTO> listBlLogs = manager.getLogs("BL_LOGS", currentDate);
				List<LogsDTO> listSimcardLogs = manager.getLogs("SIMCARD_LOGS", currentDate);
				List<LogsDTO> listSeLogs = manager.getLogs("SE_LOGS", currentDate);

				if (listMeaLogs.isEmpty() && listAnLogs.isEmpty() && listBlLogs.isEmpty() && listSimcardLogs.isEmpty()
						&& listSeLogs.isEmpty()) {

					this.sleepThread(10000);
					continue;
				}

				final HashMap<String, String> params = manager.listAllParamByIdApplication(2601);
				serviceEmail = new EmailServiceProvider(params.get("EMAIL_SERVICE_PROVIDER"));
				String notificationExecutionTime = params.get("RUN_TIME_NOTIFICATION_DECOMMISSIONING");

				try {
					long executionInterval = Long.parseLong(notificationExecutionTime) * 120000;

					String htmlTableMeaLogs = EmailTableBuilder.buildHTMLTable(listMeaLogs,
							"Monitoreo Servicios Facturación Equipos y Accesorios");
					String htmlTableAnLogs = EmailTableBuilder.buildHTMLTable(listAnLogs,
							"Monitoreo Servicios Amsys - Navega");
					String htmlTableBlLogs = EmailTableBuilder.buildHTMLTable(listBlLogs,
							"Monitoreo Servicios Lista Negra de Equipos");
					String htmlTableSimcardLogs = EmailTableBuilder.buildHTMLTable(listSimcardLogs,
							"Monitoreo Servicios Simcard");
					String htmlTableSeLogs = EmailTableBuilder.buildHTMLTable(listSeLogs,
							"Monitoreo Servicios Seguro de Equipos");

					String combinedHTMLContent = buildCombinedHTMLContent(htmlTableMeaLogs, htmlTableAnLogs,
							htmlTableBlLogs, htmlTableSimcardLogs, htmlTableSeLogs);

					SentDTO sendTo = new SentDTO();
					for (String mail : params.get("EMAILS_NOTIFICATION_DECOMMISSIONING").split(";")) {
						ToDto email = new ToDto();
						email.setTo(mail);
						sendTo.getSend().add(email);
					}

					GeneralResponse response = serviceEmail.sendMessage("Monitorio Servicios Decommissioning", sendTo,
							" ", "Monitorio Servicios Decommissioning " + " " + currentDate, combinedHTMLContent,
							new AttachmentsDTO());

					if (response != null && response.isSuccess()) {
						System.out.println("Correo electrónico enviado correctamente.");
					} else {
						System.out.println("Error al enviar el correo electrónico: "
								+ (response != null ? response.getMessage() : "No se recibió respuesta del servidor."));
					}

					Thread.sleep(executionInterval);
				} catch (Exception error) {
					LOGGER.error(ConstansListener.NAME_THREAD + error.getMessage(), error);
					error.printStackTrace();
				}
			} catch (Exception error) {
				NewRelicImpl.addNewRelicError(error);
				error.printStackTrace();
			} finally {
				if (manager != null) {
					try {
						manager.close();
					} catch (PersistenceException e) {
						NewRelicImpl.addNewRelicError(e);
					}
				}
				this.sleepThread(10000);
			}
		}
		executorService.shutdown();
	}

	private String buildCombinedHTMLContent(String... htmlTables) {
		StringBuilder content = new StringBuilder();
		for (String table : htmlTables) {
			content.append(table);
		}
		return content.toString();
	}

	private void sleepThread(final int milliSecounds) {
		try {
			Thread.sleep(milliSecounds);
		} catch (InterruptedException e) {
			LOGGER.error(ConstansListener.NAME_THREAD + e.getMessage(), e);
		}
	}
}
