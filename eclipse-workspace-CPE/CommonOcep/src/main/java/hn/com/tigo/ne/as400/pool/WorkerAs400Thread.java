package hn.com.tigo.ne.as400.pool;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hn.com.tigo.ne.as400.configuration.AS400Config;
import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.as400.exceptions.AS400ServiceException;
import hn.com.tigo.ne.common.exceptions.NotificationEngineException;
import hn.com.tigo.ne.common.jms.CustomQueue;
import hn.com.tigo.ne.common.utils.EnumPlatform;
import hn.com.tigo.ne.jmx.events.PerformanceEvent;
import hn.com.tigo.ne.jmx.monitoring.NotificationManager;

/**
 * WorkerAs400Thread.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 21/03/2018 08:54:14 AM 2018
 */
public class WorkerAs400Thread implements Runnable {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(WorkerAs400Thread.class);

	/** Attribute that determine a Constant of COMPONENT. */
	private static final String COMPONENT = "AS400Agent";

	/** Attribute that determine aS400Config. */
	private final AS400Config aS400Config;

	/** Attribute that determine response. */
	private final As400Event response;

	/** Attribute that determine performanceEvent. */
	private final PerformanceEvent performanceEvent;

	/** Attribute that determine notificationManager. */
	private final NotificationManager notificationManager;

	/**
	 * Instantiates a new worker as 400 thread.
	 *
	 * @param aS400Config
	 *            the a S 400 config
	 * @param response
	 *            the response
	 * @throws AS400ServiceException
	 *             the AS 400 service exception
	 */
	public WorkerAs400Thread(final AS400Config aS400Config, final As400Event response,
			final NotificationManager notificationManager) throws AS400ServiceException {
		this.aS400Config = aS400Config;
		this.response = response;
		this.performanceEvent = new PerformanceEvent();
		this.performanceEvent.setComponent(COMPONENT);
		this.performanceEvent.setObjectName(COMPONENT);

		this.notificationManager = notificationManager;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Runnable#run()
	 */
	@Override
	public void run() {
		final long timeInit = System.currentTimeMillis();
		try {
			final CustomQueue queue = new CustomQueue(this.aS400Config, EnumPlatform.AS400.getName());
			queue.onInsertEvent(this.response);
			this.performanceEvent.setResult(true, System.currentTimeMillis() - timeInit);
		} catch (NotificationEngineException e) {
			this.performanceEvent.setResult(false, System.currentTimeMillis() - timeInit);
			LOGGER.error(e.getMessage(), e);
		} finally {
			this.notificationManager.receiveEvent(performanceEvent);
			LOGGER.info("TPS " + COMPONENT + " :: "
					+ notificationManager.getTPS(performanceEvent.getComponent(), performanceEvent.getObjectName()));
		}
	}

}
