package com.millicom.rm.interfaces.manager.async;

import java.util.List;

import javax.ejb.Local;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.async.Job;
import com.millicom.rm.entity.async.JobBatch;
import com.millicom.rm.entity.async.JobGroup;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Local
public interface IManagerJobBatchLocal extends IManagerPersistence<JobBatch>{

	/**
	 * 
	 * @param jobGroup
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<JobBatch> getJobBatch(JobGroup jobGroup) throws BasePersistenceException;
	
	
	/**
	 * @param jobGroup
	 * @param job
	 * @return
	 * @throws BasePersistenceException
	 */
	public JobBatch getJobBatch(JobGroup jobGroup, Job job) throws BasePersistenceException;

}
