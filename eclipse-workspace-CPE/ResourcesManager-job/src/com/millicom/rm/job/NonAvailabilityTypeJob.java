package com.millicom.rm.job;

import java.util.Map;

import org.quartz.JobExecutionException;

import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.ISynchronizer;
import com.millicom.rm.entity.business.NonAvailabilityType;
import com.millicom.rm.interfaces.sync.SynchronizerFactory;

/**
 * Job to synchronize the non availability type
 * 
 * @author stefanini
 *
 */
public class NonAvailabilityTypeJob extends AbstractJob{
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(NonAvailabilityTypeJob.class);

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.job.AbstractJob#execute(java.util.Map)
	 */
	@Override
	public void execute(Map<String, Object> jobParams) throws JobExecutionException {		
		logger.info("++++++++++++++++++++++The Non availability type job is running+++++++++++++++++++");
		try {
			getSynchronizer().getData(EnumDataSync.SYNC_NON_AVAILABILITY_TYPE);
			logger.info("++++++++++++++++++++++The Non availability type job was successful +++++++++++++++++++");
		} catch (SynchronizationException e) {
			throw new JobExecutionException("Error getting the non availability type", e);
		}		
	}
	
	/**
	 * 
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private ISynchronizer<NonAvailabilityType> getSynchronizer() {
		return (ISynchronizer<NonAvailabilityType>) SynchronizerFactory
				.getInstance().getSynchronizer(EnumDataSync.SYNC_NON_AVAILABILITY_TYPE);
	}
}
