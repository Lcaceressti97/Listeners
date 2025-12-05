package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.Skill;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeSkill;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Remote
public interface IManagerTaskTypeSkillRemote  extends IManagerPersistence<TaskTypeSkill>{

	/**
	 * 
	 * @param taskType
	 * @return
	 * @throws BasePersistenceException 
	 */
	List<TaskTypeSkill> getByTaskType(TaskType taskType) throws BasePersistenceException;

	/**
	 * Creates the tasktypeskill
	 * @param taskType
	 * @param skills
	 */
	void createTaskTypeSkill(TaskType taskType, List<Skill> skills);

	/**
	 * Gets the skills of the task
	 * 
	 * @param taskType
	 * @return
	 */
	List<Skill> getSkillsOfTask(TaskType taskType);
	
	/**
	 * Gets the task type with skills.
	 *
	 * @return the task type with skills
	 */
	List<TaskType> getTaskTypeWithSkills();

}
