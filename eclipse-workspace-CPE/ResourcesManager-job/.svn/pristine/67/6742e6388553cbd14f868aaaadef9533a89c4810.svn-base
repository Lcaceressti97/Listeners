package com.millicom.rm.job;

import java.util.Map;

import org.quartz.JobExecutionException;

import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.ISynchronizer;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.interfaces.sync.SynchronizerFactory;

/**
 * Job to synchronize the region
 * 
 * @author stefanini
 *
 */
public class RegionJob extends AbstractJob{
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(RegionJob.class);

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.job.AbstractJob#execute(java.util.Map)
	 */
	@Override
	public void execute(Map<String, Object> jobParams) throws JobExecutionException {		
		logger.info("++++++++++++++++++++++The Region job is running+++++++++++++++++++");
		try {
			getSynchronizer().getData(EnumDataSync.SYNC_REGION);
			logger.info("++++++++++++++++++++++The Region job was successful +++++++++++++++++++");
		} catch (SynchronizationException e) {
			throw new JobExecutionException("Error getting the region", e);
		}
		
		
	}
	
	/**
	 * 
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private ISynchronizer<Region> getSynchronizer() {
		return (ISynchronizer<Region>) SynchronizerFactory
				.getInstance().getSynchronizer(EnumDataSync.SYNC_REGION);
	}
}
