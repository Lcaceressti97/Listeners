package com.millicom.rm.ejb.manager.business;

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
import com.millicom.rm.api.web.DataQueryPage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.Skill;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.interfaces.manager.business.IManagerSkillRemote;

/**
 * 
 * @author stefanini
 *
 */
@Stateless(mappedName = "managerSkillBean")
public class ManagerSkillBean extends ManagerPersistence<Skill> implements
		IManagerSkillRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerSkillBean.class);

	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.api.persistence.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.business.managers.IManagerSkillRemote#existName
	 * (com.millicom.rm.entity.business.Skill)
	 */
	@Override
	public Boolean existName(Skill skill) throws BasePersistenceException {

		StringBuilder query = new StringBuilder();

		query.append("SELECT skill ");
		query.append("FROM Skill skill ");
		query.append("WHERE skill.name = :SKILL_NAME ");
		query.append("AND skill.status = :STATUS ");

		if (skill.getId() != null) {
			query.append("AND skill.id <> :SKILL_ID ");
		}

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("SKILL_NAME", skill.getName());
		params.put("STATUS", EnumStatus.ACTIVE);

		if (skill.getId() != null) {
			params.put("SKILL_ID", skill.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params) != null;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the skill existName(" + skill + ")", ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerSkillRemote#getSkillsByTaskType(com.millicom.rm.entity.business.TaskType)
	 */
	@Override
	public List<Skill> getSkillsByTaskType(TaskType taskType)
			throws BasePersistenceException {
		
		if(taskType == null){
			return  new ArrayList<Skill>();
		}
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT ts.skill ");
		query.append("FROM  TaskTypeSkill ts ");
		query.append("WHERE ts.status = :STATUS ");
		query.append("AND ts.taskType.id = :TASK_TYPE_ID ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("TASK_TYPE_ID", taskType.getId());

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the skills by taskType "+taskType.getName(), e);
			throw e;
		}		
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerSkillRemote#getSkillsByKey(java.lang.String)
	 */
	@Override
	public Skill getSkillsByKey(String key) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();
		query.append("SELECT skill ");
		query.append("FROM  Skill skill ");
		query.append("WHERE skill.status = :STATUS ");
		query.append("AND skill.key = :SKILL_KEY ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("SKILL_KEY", Long.parseLong(key));

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the skill by its key "+key, e);
			throw e;
		}		
	}
	
	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerSkillRemote#getSkillsByName(java.lang.String)
	 */
	@Override
	public Skill getSkillsByName(String name) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();
		query.append("SELECT skill ");
		query.append("FROM  Skill skill ");
		query.append("WHERE skill.status = :STATUS ");
		query.append("AND skill.name = :SKILL_NAME ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("SKILL_NAME", name);

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the skill by its name "+name, e);
			throw e;
		}		
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.manager.business.IManagerSkillRemote#
	 * synchronizeData(com.millicom.rm.entity.business.Skill,
	 * com.millicom.rm.entity.business.Skill)
	 */
	@Override
	public void synchronizeData(Skill newSkill, Skill oldSkill) {
		
		boolean isSameData = true;
		
		if(oldSkill.getRevision() == null || oldSkill.getRevision().intValue() != newSkill.getRevision().intValue()){
			isSameData = false;
		}
		
		if (!newSkill.getName().equals(oldSkill.getName())) {
			isSameData = false;
		}
		
		if (newSkill.getKey().longValue() != oldSkill.getKey().longValue()) {
			isSameData = false;
		}
		
		if (!isSameData) {
			try {
				newSkill.setVersion(oldSkill.getVersion());
				update(newSkill);
			} catch (BasePersistenceException e) {
				logger.error(
						"Error updating the Skill in the synchronization process",
						e);
			} catch (Exception e) {
				logger.error(
						"Error updating the Skill in the synchronization process",
						e);
			}
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#getDataPage(java.util.Map,
	 * java.util.List, java.util.List, java.lang.Integer, java.lang.Integer)
	 */
	@Override
	public DataQueryPage<Skill> getDataPage(Map<String, Object> queryParams, List<String> restrictions,
			List<DataSortField> sortFields, Integer firstResult, Integer pageSize,Boolean fullRecords) {		
		sortFields = new ArrayList<DataSortField>();
		DataSortField dsf = new DataSortField();
		dsf.setName("name");
		dsf.setSortAsc(Boolean.TRUE);
		sortFields.add(dsf);
		DataQueryPage<Skill> registers = super.loadDataPage(queryParams, restrictions, sortFields, firstResult, pageSize,fullRecords); 
		
		
		return registers;
	}

}
