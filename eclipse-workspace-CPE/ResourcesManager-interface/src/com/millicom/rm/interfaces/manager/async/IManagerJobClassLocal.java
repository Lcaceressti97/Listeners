package com.millicom.rm.interfaces.manager.async;

import java.util.List;

import javax.ejb.Local;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.async.JobClass;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Local
public interface IManagerJobClassLocal extends IManagerPersistence<JobClass>{
	
	/**
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<JobClass> getJobClassNotAssigned() throws BasePersistenceException;

}
