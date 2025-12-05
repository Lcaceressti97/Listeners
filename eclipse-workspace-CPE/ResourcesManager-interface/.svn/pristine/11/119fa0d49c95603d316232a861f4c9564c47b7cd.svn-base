/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 * 
 */
@Remote
public interface IManagerTaskTypeRemote extends IManagerPersistence<TaskType> {

	/**
	 * Validates if exist a taskType with the same name
	 * 
	 * @param taskType
	 * @return
	 * @throws BasePersistenceException
	 */
	Boolean existName(TaskType taskType) throws BasePersistenceException;
	
	/**
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	TaskType getTaskTypeByName(String name)throws BasePersistenceException;
	
	/**
	 * Synchronizes the TaskType information
	 * @param newTaskType
	 * @param oldTaskType
	 */
	void synchronizeData(TaskType newTaskType,TaskType oldTaskType);

	/**
	 * Gets a list of TaskType by its category
	 * 
	 * @param taskTypeCategory
	 * @return
	 * @throws BasePersistenceException 
	 */
	List<TaskType> getTaskTypeByCategory(TaskTypeCategory taskTypeCategory) throws BasePersistenceException;

}
