package hn.com.tigo.home.supermarket.component;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.digital.common.provider.AdapterLogProvider;
import hn.com.tigo.digital.supermarket.anulacionespremium.dto.AnulacionesPremiumDto;
import hn.com.tigo.digital.supermarket.aprointraway.dto.AproIntrawayDto;
import hn.com.tigo.digital.supermarket.dual.dto.DualDto;
import hn.com.tigo.digital.supermarket.otcerradaflujott.dto.OtCerradasFlujoTTDto;
import hn.com.tigo.digital.supermarket.vmpremiumservices.dto.VmPremiumServicesDTo;
import hn.com.tigo.home.supermarket.exceptions.GeneralException;
import hn.com.tigo.home.supermarket.exceptions.GetOfferException;
import hn.com.tigo.home.supermarket.repository.DataAccess;

/**
 * 
 * @author Josue Rodriguez
 *
 */
public class ThreadRun implements Runnable {

	private static final Logger LOGGER = LogManager.getLogger(ThreadRun.class.getName());
	protected final Object waiting;
	protected volatile boolean running;
	private AdapterLogProvider log;
	private DataAccess database;
	private Map<String, String> params;
	private int idServer;
	private long sleep;

	/**
	 * Constructor
	 * 
	 * @param params
	 * @param idServer
	 */
	public ThreadRun(Map<String, String> params, int idServer) {
		this.params = params;
		this.idServer = idServer;
		waiting = new Object();
		running = true;
	}

	/**
	 * method run
	 */
	@Override
	public void run() {
		while (running) {

			try {

				List<AnulacionesPremiumDto> registreProcess = getTrasactions();

				if (!registreProcess.isEmpty()) {

					LOGGER.info("*********** HAY REGISTROS *****************");
					this.doWork(registreProcess);

					LOGGER.info("LISTENER DORMIRA: " + Long.parseLong(params.get("SLEEP_EXECUTION")));
					sleep = Long.parseLong(params.get("SLEEP_EXECUTION"));

				} else {
					LOGGER.info("*********** NO HAY REGISTROS *****************");

					LOGGER.info("LISTENER DORMIRA: " + Long.parseLong(params.get("SLEEP_NO_DATA")));
					sleep = Long.parseLong(params.get("SLEEP_NO_DATA"));
				}

			} catch (Exception e) {
				LOGGER.error("*********** ERROR RUN *****************");

				LOGGER.info("LISTENER DORMIRA: " + Long.parseLong(params.get("SLEEP_EXCEPTION")));
				sleep = Long.parseLong(params.get("SLEEP_EXCEPTION"));
				LOGGER.error(e);
			} finally {
				try {
					sleep(String.valueOf(idServer), sleep);
				} catch (InterruptedException ie) {
					LOGGER.error(ie);
				}
			}
		}

	}

	private List<AnulacionesPremiumDto> getTrasactions() throws GetOfferException {

		String uti = UUID.randomUUID().toString();

		Calendar initialDate = Calendar.getInstance();
		String sql = null;

		try {

			DataAccess data = new DataAccess(params, log);

			sql = String.format(params.get("SELECT_TRANSACTION_PENDING"), idServer,
					params.get("STATUS_TRANSACTION_PEND"));

			List<AnulacionesPremiumDto> result = data.getAnulacionesPremium(sql, idServer,
					params.get("PERSISTENCE_NAME_DIGITAL"));

			return result;
		} catch (Exception e) {

			log = new AdapterLogProvider(params.get("ID_ADAPTER"), uti, params.get("ENDPOINT_LOG"));

			log.createDetail(params.get("MSG_LOG_TRASACTION_PEN"), initialDate, sql, "Exception: " + e.getCause(),
					params.get("STATUS_ERROR"), params.get("ENDPOINT_DIGITAL"));

			doLogs("0", params.get("STATUS_ERROR"), params.get("MSG_LOG_TRASACTION_PEN"),
					params.get("PROCESS_ADAPTER"));

			throw new GetOfferException("Exception: " + e.getCause());
		}

	}

	public void doWork(List<AnulacionesPremiumDto> registreProcess) throws Exception {

		for (AnulacionesPremiumDto transactionPending : registreProcess) {

			try {

				String uuid = UUID.randomUUID().toString();

				LOGGER.info("*********** UTI ***************** " + uuid);

				log = new AdapterLogProvider(params.get("ID_ADAPTER"), uuid, params.get("ENDPOINT_LOG"));

				DataAccess dataAccess = new DataAccess(params, log);

				dataAccess.updateServiceTrans(String.format(params.get("UPDATE_SERVICE_TRANS"),
						transactionPending.getCliente(), transactionPending.getOfferId(),
						params.get("UPDATE_INPROGRESS"), params.get("UPDATE_ONE")), transactionPending.getId());

				dataAccess.updateActualizaEstado(String.format(params.get("UPDATE_ACTUALIZA_ESTADO"),
						params.get("PARAM_UPDATE_ESTADO_EXITOSA"), transactionPending.getId()));


				doLogs(transactionPending.getCliente().toString(), params.get("STATUS_OK"),
						params.get("MESSAGE_COMPLETE"), params.get("PROCESS_ADAPTER"));

			} catch (GeneralException e) {

				LOGGER.error(e.getMessageException(), e);

				doLogs(transactionPending.getCliente().toString(), params.get("STATUS_ERROR"), e.getMessage(),
						params.get("PROCESS_ADAPTER"));

				assingSleep(e.getStatusType(), e.getMessage());

			}

		}

	}

	public void doLogs(final String subscriber, final String status, final String description,
			final String proccessAdapter) {
		if (log != null) {
			try {
				log.createMasterLog(subscriber, status, description, proccessAdapter);
				log.almacenamientoLogs();
			} catch (Exception e) {
				LOGGER.error(e);
			}

		}
	}

	public void assingSleep(String statusType, String message) throws GetOfferException {
		// sleep = Long.parseLong(params.get("SLEEP_ERROR"));
		if (params.get("STATUS_TYPE_EXCEPTION").equals(statusType)) {
			sleep = Long.parseLong(params.get("SLEEP_EXCEPTION"));
			throw new GetOfferException(message);
		}
	}

	protected void sleep(String hilo, long time) throws InterruptedException {
		if (running) {
			long ms = time;
			synchronized (waiting) {
				// LOGGER.info(String.format("Sleep Thread %s", hilo));
				waiting.wait(ms);
				// LOGGER.info(String.format("Start Thread %s", hilo));
			}
		}
	}

	public final Object getWaiting() {
		return waiting;
	}

	public void terminate() {
		running = false;
	}

	public static Integer calculateHour() {

		Calendar fecha = Calendar.getInstance();
		fecha.add(Calendar.HOUR_OF_DAY, 0);

		int hora = fecha.get(Calendar.HOUR_OF_DAY);

		return hora;

	}

}
