package com.millicom.rm.job;

import java.util.Map;

import org.apache.commons.lang.math.NumberUtils;
import org.quartz.JobExecutionException;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;

/**
 * The Class ClearWsAuditHistoryJob.
 */
public class ClearWsAuditHistoryJob extends AbstractJob {
	
	/**
	 * The Constant DAYS_TO_PRESERVE.
	 */
	private static final String DAYS_TO_PRESERVE = "DAYS_TO_PRESERVE";
	
	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(ClearWsAuditHistoryJob.class);

	/* (non-Javadoc)
	 * @see com.millicom.rm.job.AbstractJob#execute(java.util.Map)
	 */
	@Override
	public void execute(Map<String, Object> jobParams) throws JobExecutionException {
		LOGGER.debug("Start ClearWsAuditHistoryJob ");
		
		try {
			if(jobParams.containsKey(DAYS_TO_PRESERVE)){			
				try {
					
					String parameter = jobParams.get(DAYS_TO_PRESERVE).toString();
					Integer numbersDayToPreserve = Integer.parseInt(parameter);
					
					if(NumberUtils.INTEGER_ZERO.compareTo(numbersDayToPreserve) >= 0){
						LOGGER.error("The "+DAYS_TO_PRESERVE+" param is not positive number");
						throw new JobExecutionException("The "+DAYS_TO_PRESERVE+" param is not positive number");
					}
					
					HandlerLookupEjb.getWSAuditManager().deleteHistoricalWsAudit(numbersDayToPreserve);
					
				} catch (NumberFormatException e) {
					LOGGER.error("No valid value for "+DAYS_TO_PRESERVE+" param", e);
					throw new JobExecutionException("No valid value for "+DAYS_TO_PRESERVE+" param");
				}
			} else {
				LOGGER.error("The "+DAYS_TO_PRESERVE+" param is mandatory");
				throw new JobExecutionException("The "+DAYS_TO_PRESERVE+" param is mandatory");				
			}
			
		} finally {
			LOGGER.debug("End ClearWsAuditHistoryJob ");
		}
	}

}
