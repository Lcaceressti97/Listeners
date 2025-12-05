/**
 * 
 */
package com.millicom.rm.ejb.manager.business;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.commons.lang.BooleanUtils;
import org.apache.commons.lang.math.NumberUtils;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.web.DataQueryPage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.Skill;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerTaskTypeRemote;

/**
 * @author stefanini
 *
 */
@Stateless(mappedName = "managerTaskTypeBean")
public class ManagerTaskTypeBean extends ManagerPersistence<TaskType> implements
		IManagerTaskTypeRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerTaskTypeBean.class);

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
	
	

	@Override
	public List<TaskType> getActiveCompleteList() throws BasePersistenceException {
		List<TaskType> tasktype = super.getActiveCompleteList();
		List<TaskType> tasktypeSkills = HandlerLookupEjb.getTaskTypeSkillManager().getTaskTypeWithSkills();
		Map<Long, EntityBase> mapData = (Map<Long, EntityBase>) RMUtil.getInstance().convertToMap(tasktypeSkills);
		for (TaskType taskType2 : tasktype) {
			taskType2.setHaveSkills(mapData.containsKey(taskType2.getId()));
		}
		return tasktype;
	}



	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.business.managers.IManagerTaskTypeRemote#existName
	 * (com.millicom.rm.entity.business.TaskType)
	 */
	@Override
	public Boolean existName(TaskType taskType) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT taskType ");
		query.append("FROM  TaskType taskType ");
		query.append("WHERE taskType.name = :TASK_TYPE_NAME ");
		query.append("AND taskType.status = :STATUS ");

		if (taskType.getId() != null) {
			query.append("AND taskType.id <> :TASK_TYPE_ID ");
		}

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("TASK_TYPE_NAME", taskType.getName());
		params.put("STATUS", EnumStatus.ACTIVE);

		if (taskType.getId() != null) {
			params.put("TASK_TYPE_ID", taskType.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params) != null;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the task type existName(" + taskType
					+ ")", ex);
			throw ex;
		}
	}

	/**
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	@Override
	public TaskType getTaskTypeByName(String name)
			throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT taskType ");
		query.append("FROM TaskType taskType ");
		query.append("WHERE taskType.name = :NAME ");
		query.append("AND taskType.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", name);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the task type with name " + name, ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#update(com.millicom.rm
	 * .api.entity.EntityBase)
	 */
	@Override
	public TaskType update(TaskType entity) throws BasePersistenceException {
		List<Skill> skills = new ArrayList<Skill>();
		if (entity != null && entity.getSkills() != null) {
			skills.addAll(entity.getSkills());
		}
		entity = super.update(entity);

		entity.setSkills(skills);

		return entity;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.manager.business.IManagerTaskTypeRemote#
	 * synchronizeData(com.millicom.rm.entity.business.TaskType,
	 * com.millicom.rm.entity.business.TaskType)
	 */
	@Override
	public void synchronizeData(TaskType newTaskType, TaskType oldTaskType) {

		boolean isSameData = true;

		if (oldTaskType.getRevision() == null
				|| newTaskType.getRevision().intValue() != oldTaskType
						.getRevision().intValue()) {
			isSameData = false;
		}

		if (!newTaskType.getName().equals(oldTaskType.getName())) {
			isSameData = false;
		}

		if (newTaskType.getKey().longValue() != oldTaskType.getKey().longValue()) {
			isSameData = false;
		}
		
		if (oldTaskType.getTaskTypeCategory() == null
				|| oldTaskType.getTaskTypeCategory().getId() == null
				|| newTaskType.getTaskTypeCategory() == null
				|| newTaskType.getTaskTypeCategory().getId() == null
				|| newTaskType.getTaskTypeCategory().getId().intValue() != oldTaskType.getTaskTypeCategory()
						.getId().intValue()) {
			isSameData = false;
		}
		
		
		if((newTaskType.getTaskTypeCategory() == null || newTaskType.getTaskTypeCategory().getId() == null) && (oldTaskType.getTaskTypeCategory() == null ||
				oldTaskType.getTaskTypeCategory().getId() == null)){
			isSameData = false;
			TaskTypeCategory ttc = new TaskTypeCategory();
			ttc.setKey(NumberUtils.LONG_MINUS_ONE);
			try {
				ttc = HandlerLookupEjb.getTaskTypeCategoryManager().getTaskTypeCategoryByKey(ttc);
				if(ttc != null){
					newTaskType.setTaskTypeCategory(ttc);
				}				
			} catch (BasePersistenceException e) {
				logger.error("Error getting the task type category with key -1",e);
			}			
		}
		
		if(oldTaskType.getDuration() == null || oldTaskType.getPriority() == null){
			oldTaskType.setDuration(newTaskType.getDuration());
			oldTaskType.setPriority(newTaskType.getPriority());
			isSameData = false;
		}

		if(BooleanUtils.isNotTrue(oldTaskType.getHaveSkills())){
			
			final List<Skill> newSkills = newTaskType.getSkills();
			
			if(newSkills != null && !newSkills.isEmpty()){
				oldTaskType.setSkills(newSkills);
				HandlerLookupEjb.getTaskTypeSkillManager().createTaskTypeSkill(oldTaskType, newSkills);
			}
		}
		
		if(!isSameData){
			try {
				update(oldTaskType);
			} catch (BasePersistenceException e) {
				logger.error("Error updating the TaskType in the synchronization process "+oldTaskType.toString(), e);
			}
		}

	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerTaskTypeRemote#getTaskTypeByCategory(com.millicom.rm.entity.business.TaskTypeCategory)
	 */
	@Override
	public List<TaskType> getTaskTypeByCategory(TaskTypeCategory taskTypeCategory) throws BasePersistenceException {
		
		StringBuilder query = new StringBuilder();

		query.append("SELECT taskType ");
		query.append("FROM TaskType taskType ");
		query.append("WHERE taskType.taskTypeCategory.id = :CATEGORY_ID ");
		query.append("AND taskType.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("CATEGORY_ID", taskTypeCategory.getId());
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the task type with category " + taskTypeCategory, ex);
			throw ex;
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
	public DataQueryPage<TaskType> getDataPage(Map<String, Object> queryParams, List<String> restrictions,
			List<DataSortField> sortFields, Integer firstResult, Integer pageSize,Boolean fullRecords) {		
		sortFields = new ArrayList<DataSortField>();
		DataSortField dsf = new DataSortField();
		dsf.setName("name");
		dsf.setSortAsc(Boolean.TRUE);
		sortFields.add(dsf);
		DataQueryPage<TaskType> registers = super.loadDataPage(queryParams, restrictions, sortFields, firstResult, pageSize,fullRecords); 
		
		
		return registers;
	}
}
