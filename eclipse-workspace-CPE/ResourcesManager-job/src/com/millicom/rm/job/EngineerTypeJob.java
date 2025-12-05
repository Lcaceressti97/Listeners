package com.millicom.rm.job;

import java.util.Map;

import org.quartz.JobExecutionException;

import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.ISynchronizer;
import com.millicom.rm.entity.business.EngineerType;
import com.millicom.rm.interfaces.sync.SynchronizerFactory;

/**
 * Job to synchronize the EngineerType.
 * 
 * @author stefanini
 *
 */
public class EngineerTypeJob extends AbstractJob {
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(EngineerTypeJob.class);

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.job.AbstractJob#execute(java.util.Map)
	 */
	@Override
	public void execute(Map<String, Object> jobParams) throws JobExecutionException {		
		logger.info("++++++++++++++++++++++The EngineerType job is running+++++++++++++++++++");
		try {
			getSynchronizer().getData(EnumDataSync.SYNC_ENGINEER_TYPE);
			logger.info("++++++++++++++++++++++The EngineerType job was successful +++++++++++++++++++");
		} catch (SynchronizationException e) {
			throw new JobExecutionException("Error getting the engineer type", e);
		}
		
		
	}
	
	/**
	 * 
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private ISynchronizer<EngineerType> getSynchronizer() {
		return (ISynchronizer<EngineerType>) SynchronizerFactory
				.getInstance().getSynchronizer(EnumDataSync.SYNC_ENGINEER_TYPE);
	}

}
