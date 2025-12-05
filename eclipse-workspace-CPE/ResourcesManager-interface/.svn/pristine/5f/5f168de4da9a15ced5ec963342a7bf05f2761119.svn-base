package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.Skill;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */

@Remote
public interface IManagerSkillRemote extends IManagerPersistence<Skill> {
	
	/**
	 * 
	 * @param skill
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existName(Skill skill) throws BasePersistenceException;
	
	/**
	 * Gets the Skill by its tasktype
	 * @param taskType
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<Skill> getSkillsByTaskType(TaskType taskType) throws BasePersistenceException;

	/**
	 * Gets the Skill by its key
	 * @param key
	 * @return
	 * @throws BasePersistenceException 
	 */
	public Skill getSkillsByKey(String key) throws BasePersistenceException;
	
	/**
	 * Gets the Skill by its name
	 * @param name
	 * @return
	 * @throws BasePersistenceException 
	 */
	public Skill getSkillsByName(String name) throws BasePersistenceException;

	/**
	 * Synchronizes the Skill information
	 * 
	 * @param newSkill
	 * @param oldSkill
	 */
	public void synchronizeData(Skill newSkill, Skill oldSkill);

}
