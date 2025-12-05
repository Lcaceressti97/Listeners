package com.millicom.rm.ejb.async;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.quartz.SchedulerException;

import com.millicom.rm.api.enums.EnumExecutionStatus;
import com.millicom.rm.api.enums.EnumExecutionStatusJob;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.JobExecutionException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.entity.async.Job;
import com.millicom.rm.entity.async.JobBatch;
import com.millicom.rm.entity.async.JobGroup;
import com.millicom.rm.entity.async.JobLog;
import com.millicom.rm.entity.async.JobParameter;
import com.millicom.rm.interfaces.async.ISchedulerJobRemote;
import com.millicom.rm.interfaces.manager.async.IManagerJobBatchLocal;
import com.millicom.rm.interfaces.manager.async.IManagerJobGroupLocal;
import com.millicom.rm.interfaces.manager.async.IManagerJobLocal;
import com.millicom.rm.interfaces.manager.async.IManagerJobParameterLocal;

/**
 * The Class SchedulerJobBean.
 */
@Stateless(mappedName = "schedulerJobBean")
public class SchedulerJobBean implements ISchedulerJobRemote {

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(SchedulerJobBean.class);

	/**
	 * The manager job group.
	 */
	@EJB
	private IManagerJobGroupLocal managerJobGroup;
	
	/**
	 * The manager job batch.
	 */
	@EJB
	private IManagerJobBatchLocal managerJobBatch;

	/**
	 * The manager job.
	 */
	@EJB
	private IManagerJobLocal managerJob;

	/**
	 * The manager job parameter.
	 */
	@EJB
	private IManagerJobParameterLocal managerJobParameter;
	
	
	/**
	 * The em.
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;
	
	
	/**
	 * The execution watting message.
	 */
	private static String  EXECUTION_WATTING_MESSAGE = "The Job is waiting to be executed";
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.async.ISchedulerJobRemote#scheduleJobGroupAtAplicationStart()
	 */
	public void scheduleJobGroupAtAplicationStart(){
		List<JobGroup> listToStart = getListToSchedule();
		
		if (listToStart != null) {
			
			logger.debug("Found "+listToStart.size()+" jobs for schedule");
			
			for (JobGroup jobGroup : listToStart) {
				try {
					scheduleJobGroup(jobGroup);
				} catch (JobExecutionException e) {
					logger.error("Error on schedule job group " + jobGroup.getName() + " on start aplication", e);
				}
			} 
		}
		
	}


	/**
	 * Gets the list to schedule.
	 *
	 * @return the list to schedule
	 */
	@SuppressWarnings("unchecked")
	private List<JobGroup> getListToSchedule() {
		return em.createNamedQuery(JobGroup.JOB_GROUP_FIND_ALL_FOR_SCHEDULE)
		.setParameter("STATUS", EnumStatus.ACTIVE)
		.setParameter("EXECUTION_STATUS", EnumExecutionStatus.SCHEDULED)
		.getResultList();
	}
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.async.ISchedulerJobRemote#scheduleJob(com.millicom.rm.entity.async.JobGroup)
	 */
	public void scheduleJobGroup(JobGroup jobGroup) throws JobExecutionException {

		jobGroup.setExecutionStatus(EnumExecutionStatus.SCHEDULED);

		List<Job> jobs = null;

		try {
			jobs = managerJob.getJobsByGroup(jobGroup);
		} catch (BasePersistenceException ep) {
			logger.error("Single execution, error getting the jobs by group" + jobGroup.getName(), ep);
			throw new JobExecutionException(ep.getMessage(), ep);
		}

		if (jobs == null || jobs.isEmpty()) {
			throw new JobExecutionException(KeyMessages.ERROR_JOB_GROUP_NOJOBS);
		}

		for (Job job : jobs) {
			scheduleJob(jobGroup, job);
		}

		try {
			managerJobGroup.update(jobGroup);
		} catch (BasePersistenceException ep) {
			logger.error("Error updating the status of jobGroup: " + jobGroup.getName(), ep);
			throw new JobExecutionException(ep.getMessage(), ep);
		}
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.async.ISchedulerJobRemote#scheduleJob(com.millicom.rm.entity.async.JobGroup, com.millicom.rm.entity.async.Job)
	 */
	public void scheduleJob(JobGroup jobGroup, Job job) throws JobExecutionException {
		logger.debug("Processing job group " + jobGroup.getName());
		
		JobLog jobLog = getJobLog(jobGroup, job, EXECUTION_WATTING_MESSAGE, EnumExecutionStatusJob.WAITING);


		ExecutionJob executionJob = ExecutionJob.getInstance();
		Boolean existJob = Boolean.FALSE;
		
		JobBatch jobBatch = null;
		
		try{
			jobBatch = managerJobBatch.getJobBatch(jobGroup, job);
		} catch (BasePersistenceException ex) {
			logger.error("Error checking if there is the job: " + job.getName(), ex);
			throw new JobExecutionException(ex.getMessage(), ex);
		}	
		
		try{
			existJob = executionJob.existJob(job.getName(), jobGroup.getName());
		} catch (SchedulerException ex) {
			logger.error("Error checking if there is the job: " + job.getName(), ex);
			throw new JobExecutionException(ex.getMessage(), ex);
		}	
		
		List<JobParameter> paramsJob;
		
		try {
			paramsJob = managerJobParameter.getParametersByJobBatch(jobBatch);
		} catch (BasePersistenceException e1) {
			logger.error("Error getting the parameters by job batch" + job.getName());
			throw new JobExecutionException(e1.getMessage(), e1);
		}
		
		if(!existJob){
			
			try {
				executionJob.executeJob(jobGroup, job, jobLog, paramsJob);
			} catch (JobExecutionException e) {
				logger.error("Error executing the group's jobs: " + jobGroup.getName(), e);
				throw new JobExecutionException(e.getMessage(), e);
			}	
			
		}else{
			try {
				executionJob.resumeJob(job.getName(), jobGroup.getName(), jobLog, paramsJob);
			} catch (SchedulerException ex) {
				logger.error("Error restarting job: " + job.getName(), ex);
				throw new JobExecutionException(ex.getMessage(), ex);
			}	
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.async.ISchedulerJobRemote#suspend(com.millicom
	 * .rm.entity.async.JobGroup)
	 */
	@Override
	public void suspendJobGroup(JobGroup jobGroup) throws JobExecutionException {
		try {

			ExecutionJob executionJob = ExecutionJob.getInstance();
			executionJob.suspendJobGroup(jobGroup.getName());

			jobGroup.setExecutionStatus(EnumExecutionStatus.SUSPENDED);

			jobGroup = managerJobGroup.update(jobGroup);

			logger.debug("The jobgroup " + jobGroup.getName() + " has been suspended");

		} catch (BasePersistenceException ep) {
			logger.error("Error updating the status job group '" + jobGroup.getName() + "'", ep);
			throw new JobExecutionException(ep.getMessage(), ep);
		} catch (SchedulerException ex) {
			logger.error("Error suspending job group: " + jobGroup.getName() + "'", ex);
			throw new JobExecutionException("Error suspending job group", ex);
		} catch (Exception ex) {
			logger.error("Unknown error" , ex);
			throw new JobExecutionException("Unknown error", ex);
		}
	}
	
	/**
	 * Gets the job log.
	 *
	 * @param jobGroup
	 *            the job group
	 * @param job
	 *            the job
	 * @param detail
	 *            the detail
	 * @param executionStatusJob
	 *            the execution status job
	 * @return the job log
	 */
	private JobLog getJobLog(JobGroup jobGroup, Job job, String detail, EnumExecutionStatusJob executionStatusJob) {

		JobLog jobLog = new JobLog();
		jobLog.setJob(job);
		jobLog.setJobGroup(jobGroup);
		jobLog.setDetail(detail);
		jobLog.setExecutionStatusJob(executionStatusJob);

		return jobLog;
	}

}
