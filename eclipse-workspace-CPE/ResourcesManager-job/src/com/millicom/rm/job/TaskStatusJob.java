package com.millicom.rm.job;

import java.util.Map;

import org.quartz.JobExecutionException;

import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.ISynchronizer;
import com.millicom.rm.entity.business.TaskStatus;
import com.millicom.rm.interfaces.sync.SynchronizerFactory;

/**
 * Job to synchronize the task status
 * 
 * @author stefanini
 *
 */
public class TaskStatusJob extends AbstractJob{
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(TaskStatusJob.class);

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.job.AbstractJob#execute(java.util.Map)
	 */
	@Override
	public void execute(Map<String, Object> jobParams) throws JobExecutionException {		
		logger.info("++++++++++++++++++++++The Task status job is running+++++++++++++++++++");
		try {
			getSynchronizer().getData(EnumDataSync.SYNC_TASK_STATUS);
			logger.info("++++++++++++++++++++++The Task status job was successful +++++++++++++++++++");
		} catch (SynchronizationException e) {
			throw new JobExecutionException("Error getting the task status", e);
		}		
	}
	
	/**
	 * 
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private ISynchronizer<TaskStatus> getSynchronizer() {
		return (ISynchronizer<TaskStatus>) SynchronizerFactory
				.getInstance().getSynchronizer(EnumDataSync.SYNC_TASK_STATUS);
	}

}
