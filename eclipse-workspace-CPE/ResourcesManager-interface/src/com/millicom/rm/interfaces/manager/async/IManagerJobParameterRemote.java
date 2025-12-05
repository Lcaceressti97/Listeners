package com.millicom.rm.interfaces.manager.async;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.async.JobBatch;
import com.millicom.rm.entity.async.JobParameter;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Remote
public interface IManagerJobParameterRemote extends IManagerPersistence<JobParameter>{
	
	
	/**
	 * @param jobParameter
	 * @return
	 * @throws BasePersistenceException
	 */
	public boolean existJobParameter(JobParameter jobParameter) throws BasePersistenceException;
	
	/**
	 * @param jobBatch
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<JobParameter> getParametersByJobBatch(JobBatch jobBatch) throws BasePersistenceException;

}
