package com.millicom.rm.job;

import java.util.Date;
import java.util.Map;

import org.quartz.JobExecutionException;

import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;

/**
 * The Class NotifyWsErrorJob.
 */
public class NotifyWsErrorJob extends AbstractJob {

	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(NotifyWsErrorJob.class);

	/* (non-Javadoc)
	 * @see com.millicom.rm.job.AbstractJob#execute(java.util.Map)
	 */
	@Override
	public void execute(Map<String, Object> jobParams) throws JobExecutionException {
		Date date = new Date();
		LOGGER.debug("Start NotifyWsErrorJob on " + date);

		try {

			HandlerLookupEjb.getWSAuditManager().notifyWsErrors();

		} catch (BasePersistenceException e) {
			LOGGER.error("Error on NotifyWsErrorJob " + e.getMessage(), e);
			throw new JobExecutionException("Error on NotifyWsErrorJob " + e.getMessage(), e);
		} catch (BaseException e) {
			LOGGER.error("Error on NotifyWsErrorJob " + e.getMessage(), e);
			throw new JobExecutionException("Error on NotifyWsErrorJob " + e.getMessage(), e);
		} finally {
			LOGGER.debug("End NotifyWsErrorJob on " + date);
		}

	}

}
