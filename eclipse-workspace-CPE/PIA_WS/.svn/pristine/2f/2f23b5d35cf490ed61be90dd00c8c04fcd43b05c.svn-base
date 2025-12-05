package hn.com.tigo.pia.ws.conf;

import hn.com.tigo.pia.ws.facade.MainFacade;
import hn.com.tigo.pia.ws.facade.TechnicalException;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;

/**
 * The Class TokenDeleteScheduler.
 */
public class TokenDeleteScheduler {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(TokenDeleteScheduler.class);

	/** The scheduler. */
	private ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

	/** The deletion task. */
	private Runnable deletionTask = null;

	/** The deletion handle. */
	private ScheduledFuture<?> deletionHandle = null;

	/**
	 * Schedule token deletion.
	 */
	public void scheduleTokenDeletion() {

		deletionTask = new Runnable() {
			@Override
			public void run() {
				MainFacade facade = new MainFacade();
				try {
					int sessions = facade.deleteExpiredSessions();
					LOGGER.info(sessions + " sesiones eliminadas.");
				} catch (TechnicalException e) {
					LOGGER.error("Error al eliminar las sesiones vencidas.",e);
				}
			}
		};

		deletionHandle = scheduler.scheduleAtFixedRate(deletionTask, 1, 1,TimeUnit.HOURS);
		LOGGER.info("Se ha programado la tarea periódica de supresión de tokens vencidos.");
	}

	/**
	 * Stop token deletion.
	 */
	public void stopTokenDeletion() {
		deletionHandle.cancel(false);
		scheduler.shutdownNow();
		LOGGER.info("Se ha detenido la tarea periódica de supresión de tokens vencidos.");
	}

}
