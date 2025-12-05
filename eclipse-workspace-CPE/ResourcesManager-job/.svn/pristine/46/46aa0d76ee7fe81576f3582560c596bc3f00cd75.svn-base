package com.millicom.rm.job;

import java.util.Map;

import org.quartz.JobExecutionException;

import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.ISynchronizer;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.interfaces.sync.SynchronizerFactory;

/**
 * Job to synchronize the district
 * 
 * @author stefanini
 *
 */
public class DistrictJob extends AbstractJob{
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(DistrictJob.class);

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.job.AbstractJob#execute(java.util.Map)
	 */
	@Override
	public void execute(Map<String, Object> jobParams) throws JobExecutionException {		
		logger.info("++++++++++++++++++++++The District job is running+++++++++++++++++++");
		try {
			getSynchronizer().getData(EnumDataSync.SYNC_DISTRICT);
			logger.info("++++++++++++++++++++++The District job was successful +++++++++++++++++++");
		} catch (SynchronizationException e) {
			throw new JobExecutionException("Error getting the district", e);
		}		
	}
	
	/**
	 * 
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private ISynchronizer<District> getSynchronizer() {
		return (ISynchronizer<District>) SynchronizerFactory
				.getInstance().getSynchronizer(EnumDataSync.SYNC_DISTRICT);
	}
}
