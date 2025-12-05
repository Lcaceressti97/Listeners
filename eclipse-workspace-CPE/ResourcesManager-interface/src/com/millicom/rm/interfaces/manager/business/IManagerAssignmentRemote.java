/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.Assignment;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 * 
 */
@Remote
public interface IManagerAssignmentRemote extends IManagerPersistence<Assignment> {

	/**
	 * Gets an assignment by its task
	 * 
	 * @param taskTarget
	 * @return
	 * @throws BasePersistenceException 
	 */
	Assignment getAssignmentByTask(Task taskTarget) throws BasePersistenceException;

}
