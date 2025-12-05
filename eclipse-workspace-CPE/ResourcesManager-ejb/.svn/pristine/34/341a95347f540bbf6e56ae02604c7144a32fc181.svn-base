package com.millicom.rm.ejb.manager.security;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.Skill;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeSkill;
import com.millicom.rm.interfaces.manager.business.IManagerTaskTypeSkillRemote;

/**
 * @author stefanini
 *
 */
@Stateless(mappedName = "managerTaskTypeSkillBean")
public class ManagerTaskTypeSkillBean extends ManagerPersistence<TaskTypeSkill>
		implements IManagerTaskTypeSkillRemote {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager entityManager;

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerTaskTypeSkillBean.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerTaskTypeSkillRemote
	 * #getByTaskType(com.millicom.rm.entity.business.TaskType)
	 */
	@Override
	public List<TaskTypeSkill> getByTaskType(TaskType taskType)
			throws BasePersistenceException {
		StringBuilder query = new StringBuilder();
		query.append("SELECT ts ");
		query.append("FROM  TaskTypeSkill ts ");
		query.append("WHERE ts.status = :STATUS ");
		query.append("AND ts.taskType.id = :TASK_TYPE_ID ");

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("TASK_TYPE_ID", taskType.getId());

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);

		} catch (BasePersistenceException e) {
			logger.error("Error getting the task type skill by taskType "
					+ taskType.getName(), e);
			throw e;
		}
	}
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerTaskTypeSkillRemote#getTaskTypeWithSkills()
	 */
	public List<TaskType> getTaskTypeWithSkills(){
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT taskType ");
		query.append("FROM  TaskTypeSkill ts join ts.taskType taskType ");
		query.append("WHERE ts.status = :STATUS ");

		return entityManager.createQuery(query.toString())
				.setParameter("STATUS", EnumStatus.ACTIVE)
				.getResultList();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerTaskTypeSkillRemote
	 * #createTaskTypeSkill(com.millicom.rm.entity.business.TaskType,
	 * java.util.List)
	 */
	@Override
	public void createTaskTypeSkill(TaskType taskType, List<Skill> skills) {
		if (skills != null && !skills.isEmpty()) {
			for (Skill s : skills) {
				TaskTypeSkill tts = new TaskTypeSkill();
				tts.setSkill(s);
				tts.setTaskType(taskType);
				try {
					persist(tts);
				} catch (BasePersistenceException e) {
					logger.error("Error creating the tasktypeskill", e);
				} catch (Exception e) {
					logger.error("Error creating the tasktypeskill", e);
				}
			}
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerTaskTypeSkillRemote
	 * #getSkillsOfTask(com.millicom.rm.entity.business.TaskType)
	 */
	@Override
	public List<Skill> getSkillsOfTask(TaskType taskType) {
		List<Skill> skills = new ArrayList<Skill>();
		try {
			List<TaskTypeSkill> taskTypeSkillList =  getByTaskType(taskType);
			
			if(taskTypeSkillList != null && !taskTypeSkillList.isEmpty()){
				for(TaskTypeSkill tts : taskTypeSkillList){
					skills.add(tts.getSkill());
				}
			}
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the tasktypeskill",e);
		} catch (Exception e) {
			logger.error("Error getting the tasktypeskill",e);
		}
		
		return skills;
	}

}
