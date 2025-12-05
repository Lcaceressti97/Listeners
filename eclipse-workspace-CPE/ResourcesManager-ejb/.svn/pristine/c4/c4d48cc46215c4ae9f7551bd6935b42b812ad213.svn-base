package com.millicom.rm.ejb.async;

import java.util.Date;

import org.apache.commons.lang.StringUtils;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.JobListener;

import com.millicom.rm.api.enums.EnumExecutionStatusJob;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.entity.async.JobLog;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;

/**
 * 
 * @author stefanini
 *
 */
public class RMJobListener implements JobListener {

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(RMJobListener.class);
	
	/**
	 * Execution finished message
	 */
	private static String  EXECUTION_FINISHED_MESSAGE = "The Job was executed successfully";
	
	/**
	 * Execution running message
	 */
	private static String  EXECUTION_RUNNING_MESSAGE = "The Job is running";
	
	/**
	 * 
	 */
	private String name;
	
	
	/**
	 * @param name
	 */
	public RMJobListener(String name){
		this.name = name;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.quartz.JobListener#getName()
	 */
	@Override
	public String getName() {
		return name;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * org.quartz.JobListener#jobToBeExecuted(org.quartz.JobExecutionContext)
	 */
	@Override
	public void jobToBeExecuted(JobExecutionContext jobExecution) {

		String jobName = jobExecution.getJobDetail().getKey().toString();
		logger.debug("Job : " + jobName + " is going to start...");
		
		logger.debug("JobListener : " + name);

		JobDataMap mapData = jobExecution.getJobDetail().getJobDataMap();
		
		JobLog jobLog = (JobLog)mapData.get(Constants.PARAM_JOB_LOG);
		jobLog = jobLog.clone();
		
		jobLog.setDateStartExecution(new Date());
		jobLog.setExecutionStatusJob(EnumExecutionStatusJob.RUNNING);
		jobLog.setDetail(EXECUTION_RUNNING_MESSAGE);

		jobLog = updateJobLog(jobLog);
		
		mapData.put(Constants.PARAM_JOB_LOG, jobLog);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * org.quartz.JobListener#jobExecutionVetoed(org.quartz.JobExecutionContext)
	 */
	@Override
	public void jobExecutionVetoed(JobExecutionContext paramJobExecutionContext) {
		logger.debug("jobExecutionVetoed");
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * org.quartz.JobListener#jobWasExecuted(org.quartz.JobExecutionContext,
	 * org.quartz.JobExecutionException)
	 */
	@Override
	public void jobWasExecuted(JobExecutionContext jobExecution, JobExecutionException jobExecutionException) {

		String jobName = jobExecution.getJobDetail().getKey().toString();
		logger.debug("Job : " + jobName + " was executed...");
		
		logger.debug("JobListener : " + name);

		JobDataMap mapData = jobExecution.getJobDetail().getJobDataMap();
		
		JobLog jobLog = (JobLog)mapData.get(Constants.PARAM_JOB_LOG);
		jobLog.setDateEndExecution(new Date());

		if (jobExecutionException != null && !StringUtils.EMPTY.equals(jobExecutionException.getMessage())) {
			jobLog.setExecutionStatusJob(EnumExecutionStatusJob.FAILED);
			jobLog.setDetail(jobExecutionException.getMessage());
		}else{
			jobLog.setExecutionStatusJob(EnumExecutionStatusJob.FINISHED);
			jobLog.setDetail(EXECUTION_FINISHED_MESSAGE);
		}

		jobLog = updateJobLog(jobLog);
		
		mapData.put(Constants.PARAM_JOB_LOG, jobLog);	
	}

	
	/**
	 * @param jobLog
	 */
	private JobLog updateJobLog(JobLog jobLog) {

		try {
			
			if(jobLog.getId() == null){
				return HandlerLookupEjb.getJobLogManager().persist(jobLog);
			} else {				
				return HandlerLookupEjb.getJobLogManager().update(jobLog);
			}
			
		} catch (BasePersistenceException e) {
			logger.error("Error updating job log", e);
			return null;
		}
	}
}
