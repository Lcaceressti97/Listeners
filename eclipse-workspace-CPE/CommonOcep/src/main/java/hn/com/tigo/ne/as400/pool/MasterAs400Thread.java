package hn.com.tigo.ne.as400.pool;

import java.io.Serializable;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hn.com.tigo.ne.as400.AS400ServiceProvider;
import hn.com.tigo.ne.as400.configuration.AS400Config;
import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.as400.exceptions.AS400ServiceException;
import hn.com.tigo.ne.common.utils.ConfigurationService;
import hn.com.tigo.ne.jmx.monitoring.NotificationManager;

/**
 * MasterAs400Thread.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 21/03/2018 08:50:37 AM 2018
 */
public class MasterAs400Thread extends Thread implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(MasterAs400Thread.class);

	/** Attribute that determine aS400Config. */
	private final AS400Config aS400Config;

	/**
	 * Attribute that determine the executor service.
	 */
	private final ThreadPoolExecutor executorService;

	/**
	 * Attribute that determine working queue.
	 */
	private final BlockingQueue<Runnable> workingQueue;

	/** Attribute that determine notificationManager. */
	private final NotificationManager notificationManager;

	/** The active. */
	private boolean active;

	/**
	 * Instantiates a new master as 400 thread.
	 */
	public MasterAs400Thread() {
		this.aS400Config = ConfigurationService.getAS400Config();
		this.workingQueue = new ArrayBlockingQueue<Runnable>(this.aS400Config.getThreadConfig().getCapacity());
		this.executorService = new ThreadPoolExecutor(this.aS400Config.getThreadConfig().getCorePoolSize(),
				this.aS400Config.getThreadConfig().getMaxPoolSize(), this.aS400Config.getThreadConfig().getKeepAlive(),
				TimeUnit.MILLISECONDS, this.workingQueue);
		this.active = true;
		this.notificationManager = new NotificationManager();

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Thread#run()
	 */
	@Override
	public void run() {

		while (this.active) {

			try {

				for (int i = 0; i < this.aS400Config.getThreadConfig().getMaxPoolSize(); i++) {
					final AS400ServiceProvider aS400ServiceProvider = new AS400ServiceProvider(this.aS400Config);
					final As400Event response = aS400ServiceProvider.readQueue();
					this.validateResponse(response);
				}
				Thread.sleep(this.aS400Config.getThreadConfig().getThreadSleep());

			} catch (Exception e) {
				LOGGER.error(e.getMessage(), e);
				if (e instanceof InterruptedException) {
					break;
				}
			}
		}

		this.executorService.shutdown();
	}

	/**
	 * Validate response.
	 *
	 * @param response
	 *            the response
	 * @throws AS400ServiceException
	 *             the AS 400 service exception
	 */
	private void validateResponse(final As400Event response) throws AS400ServiceException {
		if (response != null) {
			final WorkerAs400Thread worker = new WorkerAs400Thread(this.aS400Config, response,
					this.notificationManager);
			this.executorService.submit(worker);
		}
	}

	/**
	 * Sets the active.
	 *
	 * @param active
	 *            the new active
	 */
	public void setActive(boolean active) {
		this.active = active;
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
