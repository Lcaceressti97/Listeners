package com.millicom.rm.interfaces.async;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.JobExecutionException;
import com.millicom.rm.entity.async.Job;
import com.millicom.rm.entity.async.JobGroup;

/**
 * The Interface ISchedulerJobRemote.
 */
@Remote
public interface ISchedulerJobRemote {

	/**
	 * Schedule job group at aplication start.
	 */
	void scheduleJobGroupAtAplicationStart();
	
	/**
	 * Schedule job group.
	 *
	 * @param jobGroup
	 *            the job group
	 * @throws JobExecutionException
	 *             the job execution exception
	 */
	void scheduleJobGroup(JobGroup jobGroup)  throws JobExecutionException;
	
	/**
	 * Suspend job group.
	 *
	 * @param jobGroup
	 *            the job group
	 * @throws JobExecutionException
	 *             the job execution exception
	 */
	void suspendJobGroup(JobGroup jobGroup) throws JobExecutionException;
	
	/**
	 * Schedule job.
	 *
	 * @param jobGroup
	 *            the job group
	 * @param job
	 *            the job
	 * @throws JobExecutionException
	 *             the job execution exception
	 */
	void scheduleJob(JobGroup jobGroup, Job job)  throws JobExecutionException;
}
