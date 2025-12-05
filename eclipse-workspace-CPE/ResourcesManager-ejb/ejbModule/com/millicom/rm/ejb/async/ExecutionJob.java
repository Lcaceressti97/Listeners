package com.millicom.rm.ejb.async;

import java.io.Serializable;
import java.util.List;

import org.quartz.CronScheduleBuilder;
import org.quartz.CronTrigger;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.JobKey;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SchedulerFactory;
import org.quartz.SimpleScheduleBuilder;
import org.quartz.SimpleTrigger;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.quartz.TriggerKey;
import org.quartz.impl.StdSchedulerFactory;
import org.quartz.impl.matchers.GroupMatcher;
import org.quartz.impl.matchers.KeyMatcher;

import com.millicom.rm.api.exceptions.JobExecutionException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.entity.async.Job;
import com.millicom.rm.entity.async.JobGroup;
import com.millicom.rm.entity.async.JobLog;
import com.millicom.rm.entity.async.JobParameter;

/**
 * @author gquinones
 */
public final class ExecutionJob implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ExecutionJob.class);

	/**
	 * 
	 */
	private final static String PREFIX_TRIGGER = "trigger_";
	
	/**
	 * 
	 */
	private final static String JOB_LISTENER = "jobListener_";
	
	/**
	 * 
	 */
	private static ExecutionJob instance;	
	
	/**
	 * 
	 */
	private Scheduler scheduler;
	
	
	/**
	 * @throws JobExecutionException 
	 * 
	 */
	private ExecutionJob(){		
		SchedulerFactory schedulerFactory = new StdSchedulerFactory();
		try {
			scheduler = schedulerFactory.getScheduler();
		} catch (SchedulerException e) {
			logger.error("Cannot create a scheduler ", e);
		}		
	}
	
	/**
	 * @return
	 * @throws JobExecutionException 
	 */
	public static synchronized ExecutionJob getInstance(){
		if(instance == null){
			instance = new ExecutionJob();
		}
		return instance;
	}

	/**
	 * @param jobGroup
	 * @param taskParameters
	 * @throws JobExecutionException
	 */
	@SuppressWarnings("unchecked")
	public void executeJob(JobGroup jobGroup, Job job, JobLog jobLog, List<JobParameter> paramsJob) throws JobExecutionException {
		logger.debug("Configuring a job for the task " + jobGroup.getName());
		
		if(scheduler == null){
			throw new JobExecutionException("Cannot create a scheduler");
		}

		Class<? extends org.quartz.Job> cls;
		try {
			cls = (Class<? extends org.quartz.Job>) Class.forName(job.getJobClass().getCls());
		} catch (ClassNotFoundException e) {
			logger.error("Cannot locate the class " + job.getJobClass().getCls(), e);
			throw new JobExecutionException("Cannot locate the class " + job.getJobClass().getCls(), e);
		}
		
		JobKey jobKey = new JobKey(job.getName(), jobGroup.getName());
		
		JobDetail jobDetail = JobBuilder.newJob(cls).withIdentity(jobKey).build();
				
		if(paramsJob != null){			
			for (JobParameter parameter : paramsJob) {
				jobDetail.getJobDataMap().put(parameter.getName(), parameter.getValue());
			}			
		}
		
		jobDetail.getJobDataMap().put(Constants.PARAM_JOB_LOG, jobLog);

		try {
			
			Trigger trigger = getTrigger(jobGroup, job, jobKey);			
			scheduler.getListenerManager().addJobListener(new RMJobListener(JOB_LISTENER + jobKey), KeyMatcher.keyEquals(jobKey));	
			scheduler.start();
			scheduler.scheduleJob(jobDetail, trigger);
			
		} catch (SchedulerException e) {
			logger.error("Cannot start the scheduler for the job " + jobGroup.getName(), e);
			throw new JobExecutionException("Cannot start the scheduler for the job " + jobGroup.getName(), e);
		} catch (JobExecutionException e) {
			throw e;
		}

		logger.info("Job " + jobGroup.getName() + " launched");
	}
	
	
	/**
	 * @param jobGroup
	 * @param job
	 * @return
	 * @throws JobExecutionException 
	 */
	private Trigger getTrigger(JobGroup jobGroup, Job job, JobKey jobKey) throws JobExecutionException{
		
		TriggerKey triggerKey = new TriggerKey(PREFIX_TRIGGER + jobKey, jobGroup.getName());
		
		switch (jobGroup.getExecutionType()) {
		
		case SINGLE:		
			
			if(jobGroup.getPlannedStartDate() != null){
				
				SimpleTrigger triggerSingle = (SimpleTrigger) TriggerBuilder.newTrigger()
					 	.withIdentity(triggerKey)
						.startAt(jobGroup.getPlannedStartDate())
						.forJob(jobKey)
						.build();
				
				return triggerSingle;
				
			}
			
			 SimpleTrigger triggerSingle = (SimpleTrigger) TriggerBuilder.newTrigger()
			 	.withIdentity(triggerKey)
				.startNow()
				.forJob(jobKey)
				.build();
						
			return triggerSingle;
			
		case PERIODIC:
			
			Long millisecondsTime = jobGroup.getMeasureTime().getMillisecondsTime() * jobGroup.getTimeValue();		
			
			if(jobGroup.getPlannedStartDate() != null && jobGroup.getPlannedEndDate() != null){
				
				SimpleTrigger triggerPeriodic = (SimpleTrigger) TriggerBuilder.newTrigger()
						.withIdentity(triggerKey)
						.startAt(jobGroup.getPlannedStartDate())
						.endAt(jobGroup.getPlannedEndDate())
						.forJob(jobKey)
						.withSchedule(SimpleScheduleBuilder.simpleSchedule()
								.withIntervalInMilliseconds(millisecondsTime))
						.build();
				
				return triggerPeriodic;
			}
			
			if(jobGroup.getPlannedStartDate() != null){
				
				SimpleTrigger triggerPeriodic = (SimpleTrigger) TriggerBuilder.newTrigger()
						.withIdentity(triggerKey)
						.startAt(jobGroup.getPlannedStartDate())
						.forJob(jobKey)
						.withSchedule(SimpleScheduleBuilder.simpleSchedule()
								.withIntervalInMilliseconds(millisecondsTime)
								.repeatForever())
						.build();
				
				return triggerPeriodic;
			}
			
			SimpleTrigger triggerPeriodic = (SimpleTrigger) TriggerBuilder.newTrigger()
					.withIdentity(triggerKey)					
					.forJob(jobKey)
					.withSchedule(SimpleScheduleBuilder.simpleSchedule()
								.withIntervalInMilliseconds(millisecondsTime)
								.repeatForever())
					.startNow()			
					.build();
			
			return triggerPeriodic;
			
		case CRON:
			
			CronTrigger triggerCron = (CronTrigger) TriggerBuilder.newTrigger()
				.withIdentity(triggerKey)
				.startAt(jobGroup.getPlannedStartDate())
				.forJob(jobKey)
				.withSchedule(CronScheduleBuilder.cronSchedule(jobGroup.getCron()))
				.build();
			
			return triggerCron;	

		default:
			return null;
		}		
	}
	
	
	/**
	 * @param jobName
	 * @param jobGroupName
	 * @throws SchedulerException
	 */
	public void suspendJob(String jobName, String jobGroupName) throws SchedulerException{
		
		if(existJob(jobName, jobGroupName)){
			JobKey jobKey = new JobKey(jobName, jobGroupName);
			Scheduler scheduler = new StdSchedulerFactory().getScheduler();	
			scheduler.pauseJob(jobKey);		
		}
	}
	
	/**
	 * @param groupName
	 * @throws SchedulerException 
	 */
	public void suspendJobGroup(String groupName) throws SchedulerException{
		Scheduler scheduler = new StdSchedulerFactory().getScheduler();	
		scheduler.pauseJobs(GroupMatcher.jobGroupEquals(groupName));		
	}
	
	/**
	 * @param jobName
	 * @param jobGroupName
	 * @return
	 * @throws SchedulerException
	 */
	public Boolean existJob(String jobName, String jobGroupName) throws SchedulerException{
		JobKey jobKey = new JobKey(jobName, jobGroupName);
		Scheduler scheduler = new StdSchedulerFactory().getScheduler();	
		
		return scheduler.checkExists(jobKey);	
	}
	
	/**
	 * @param jobName
	 * @param jobGroupName
	 * @throws SchedulerException
	 */
	public void resumeJob(String jobName, String jobGroupName, JobLog jobLog, List<JobParameter> paramsJob) throws SchedulerException{
		JobKey jobKey = new JobKey(jobName, jobGroupName);
		Scheduler scheduler = new StdSchedulerFactory().getScheduler();	
		JobDetail jobDetail = scheduler.getJobDetail(jobKey);
		
		if(paramsJob != null){			
			for (JobParameter parameter : paramsJob) {
				jobDetail.getJobDataMap().put(parameter.getName(), parameter.getValue());
			}			
		}
		
		jobDetail.getJobDataMap().put(Constants.PARAM_JOB_LOG, jobLog);		
		
		scheduler.addJob(jobDetail, true); 
		
		scheduler.resumeJob(jobKey);		
	}
}
