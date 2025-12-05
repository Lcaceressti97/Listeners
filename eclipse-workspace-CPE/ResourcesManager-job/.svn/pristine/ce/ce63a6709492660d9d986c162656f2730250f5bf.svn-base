package com.millicom.rm.job;

import java.util.Map;

import org.quartz.JobExecutionException;

import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.ISynchronizer;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.interfaces.sync.SynchronizerFactory;

/**
 * Job to synchronize the Area.
 * 
 * @author stefanini
 *
 */
public class AreaJob extends AbstractJob{
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(AreaJob.class);

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.job.AbstractJob#execute(java.util.Map)
	 */
	@Override
	public void execute(Map<String, Object> jobParams) throws JobExecutionException {		
		logger.info("++++++++++++++++++++++The Area job is running+++++++++++++++++++");
		try {
			getSynchronizer().getData(EnumDataSync.SYNC_AREA);
			logger.info("++++++++++++++++++++++The Area job was successful +++++++++++++++++++");
		} catch (SynchronizationException e) {
			throw new JobExecutionException("Error getting the area", e);
		}
		
		
	}
	
	/**
	 * 
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private ISynchronizer<Area> getSynchronizer() {
		return (ISynchronizer<Area>) SynchronizerFactory
				.getInstance().getSynchronizer(EnumDataSync.SYNC_AREA);
	}

}
