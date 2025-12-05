/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 * 
 */
@Remote
public interface IManagerTaskTypeCategoryRemote extends
		IManagerPersistence<TaskTypeCategory> {

	/**
	 * Validates if exist a task type category with the same name
	 * 
	 * @param taskTypeCategory
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existTaskTypeCategory(TaskTypeCategory taskTypeCategory)
			throws BasePersistenceException;
	
	/**
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	public TaskTypeCategory getTaskTypeCategoryByName(String name)throws BasePersistenceException;

	/**
	 * Gets the tasktype category according to its key
	 * 
	 * @param ttc
	 * @return
	 * @throws BasePersistenceException 
	 */
	public TaskTypeCategory getTaskTypeCategoryByKey(TaskTypeCategory ttc) throws BasePersistenceException;
	
	/**
	 * Gets the list of categories for a laborType
	 * 
	 * @param laborType
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<TaskTypeCategory> getTaskTypeCategoriesByLaborType(LaborType laborType) throws BasePersistenceException;

	/**
	 * Synchronizes the TaskTypeCategory information
	 * 
	 * @param newCategory
	 * @param oldCategory
	 */
	public void synchronizeData(TaskTypeCategory newCategory, TaskTypeCategory oldCategory);

}
