/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.TaskStatus;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 *
 */
@Remote
public interface IManagerTaskStatusRemote extends
		IManagerPersistence<TaskStatus> {

	/**
	 * 
	 * @param taskStatusKey
	 * @return
	 * @throws BasePersistenceException 
	 */
	TaskStatus getTaskStatusByKey(Long taskStatusKey) throws BasePersistenceException;
	
	/**
	 * 
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	TaskStatus getTaskStatusByName(String name) throws BasePersistenceException;

}
