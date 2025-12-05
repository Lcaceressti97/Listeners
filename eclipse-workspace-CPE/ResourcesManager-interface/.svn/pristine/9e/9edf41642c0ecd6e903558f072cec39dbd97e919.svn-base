package com.millicom.rm.interfaces.manager.async;

import java.util.List;

import javax.ejb.Local;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.async.Job;
import com.millicom.rm.entity.async.JobGroup;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Local
public interface IManagerJobLocal extends IManagerPersistence<Job>{
	
	/**
	 * 
	 * @param jobGroup
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<Job> getJobsByGroup(JobGroup jobGroup) throws BasePersistenceException;
	
	/**
	 * @param job
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existJob(Job job) throws BasePersistenceException;

}
