package com.millicom.rm.interfaces.manager.async;

import java.util.List;

import javax.ejb.Local;

import com.millicom.rm.api.enums.EnumExecutionStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.async.JobGroup;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Local
public interface IManagerJobGroupLocal extends IManagerPersistence<JobGroup>{
	
	/**
	 * @param nameJobGroup
	 * @param idJobGroup
	 * @return
	 * @throws BasePersistenceException
	 */
	public boolean existJobGroup(String nameJobGroup, Long idJobGroup) throws BasePersistenceException;
	
	/**
	 * @param nameJobGroup
	 * @return
	 * @throws BasePersistenceException
	 */
	public boolean existJobGroup(String nameJobGroup) throws BasePersistenceException;
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.IManagerPersistence#markAsDisabled(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public JobGroup markAsDisabled(JobGroup jobGroup) throws BasePersistenceException;
	
	/**
	 * @param executionStatus
	 * @return
	 */
	public List<JobGroup> getJobGroup(List<EnumExecutionStatus> executionStatus) throws BasePersistenceException;

}
