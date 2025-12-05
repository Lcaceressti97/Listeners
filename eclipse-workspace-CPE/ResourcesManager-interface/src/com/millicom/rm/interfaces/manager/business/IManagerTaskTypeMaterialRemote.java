package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeMaterial;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * IManagerTaskTypeMaterialRemote.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 11-jul-2016 17:33:25 2016
 */
@Remote
public interface IManagerTaskTypeMaterialRemote extends IManagerPersistence<TaskTypeMaterial> {
	
	
	/**
	 * Gets the task type material by task type id.
	 *
	 * @param taskType the task type
	 * @return the task type material by task type id
	 * @throws BasePersistenceException the base persistence exception
	 */
	List<TaskTypeMaterial> getTaskTypeMaterialByTaskTypeId(TaskType taskType)
			throws BasePersistenceException;

	/**
	 * Delete task type materials.
	 *
	 * @param taskTypeMaterialIdList the task type material id list
	 * @throws BasePersistenceException the base persistence exception
	 */
	void deleteTaskTypeMaterials(List<Long> taskTypeMaterialIdList)
			throws BasePersistenceException;

	/**
	 * Inactivate task type materials.
	 *
	 * @param id the id
	 * @throws BasePersistenceException the base persistence exception
	 */
	void inactivateTaskTypeMaterials(Long id)
			throws BasePersistenceException;
}
