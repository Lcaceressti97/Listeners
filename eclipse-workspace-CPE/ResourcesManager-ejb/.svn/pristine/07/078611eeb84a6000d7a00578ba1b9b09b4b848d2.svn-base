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

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.web.DataQueryPage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.interfaces.manager.business.IManagerTaskTypeCategoryRemote;

/**
 * @author stefanini
 * 
 */
@Stateless(mappedName = "managerTaskTypeCategoryBean")
public class ManagerTaskTypeCategoryBean extends
		ManagerPersistence<TaskTypeCategory> implements
		IManagerTaskTypeCategoryRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerTaskTypeCategoryBean.class);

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
	 * com.millicom.rm.interfaces.business.managers.IManagerTaskTypeCategoryRemote
	 * #
	 * existTaskTypeCategoryName(com.millicom.rm.entity.business.TaskTypeCategory
	 * )
	 */
	@Override
	public Boolean existTaskTypeCategory(TaskTypeCategory taskTypeCategory)
			throws BasePersistenceException {

		StringBuilder query = new StringBuilder();

		query.append("SELECT taskTypeCategory ");
		query.append("FROM TaskTypeCategory taskTypeCategory ");
		query.append("WHERE taskTypeCategory.name = :TASK_TYPE_CATEGORY_NAME ");
		query.append("AND taskTypeCategory.status = :STATUS ");

		if (taskTypeCategory.getId() != null) {
			query.append("AND taskTypeCategory.id <> :TASK_TYPE_CATEGORY_ID ");
		}

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("TASK_TYPE_CATEGORY_NAME", taskTypeCategory.getName());
		params.put("STATUS", EnumStatus.ACTIVE);

		if (taskTypeCategory.getId() != null) {
			params.put("TASK_TYPE_CATEGORY_ID", taskTypeCategory.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params) != null;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the user existTaskTypeCategoryName("
					+ taskTypeCategory + ")", ex);
			throw ex;
		}
	}
	
	/**
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	@Override
	public TaskTypeCategory getTaskTypeCategoryByName(String name)throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT ttc ");
		query.append("FROM TaskTypeCategory ttc ");
		query.append("WHERE ttc.name = :NAME ");
		query.append("AND ttc.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", name);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the TaskTypeCategory with name "+name,
					ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerTaskTypeCategoryRemote
	 * #
	 * getTaskTypeCategoryByKey(com.millicom.rm.entity.business.TaskTypeCategory
	 * )
	 */
	@Override
	public TaskTypeCategory getTaskTypeCategoryByKey(TaskTypeCategory taskTypeCategory) throws BasePersistenceException {
		
		StringBuilder query = new StringBuilder();

		query.append("SELECT taskTypeCategory ");
		query.append("FROM TaskTypeCategory taskTypeCategory ");
		query.append("WHERE taskTypeCategory.key = :TASK_TYPE_CATEGORY_KEY ");
		query.append("AND taskTypeCategory.status = :STATUS ");

		

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("TASK_TYPE_CATEGORY_KEY", taskTypeCategory.getKey());
		params.put("STATUS", EnumStatus.ACTIVE);		

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params) ;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the taskTypeCategory"
					+ taskTypeCategory + ")", ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerTaskTypeCategoryRemote
	 * #synchronizeData(com.millicom.rm.entity.business.TaskTypeCategory,
	 * com.millicom.rm.entity.business.TaskTypeCategory)
	 */
	@Override
	public void synchronizeData(TaskTypeCategory newCategory,
			TaskTypeCategory oldCategory) {
		
		boolean isSameData = true;
		
		if(oldCategory.getRevision() == null || oldCategory.getRevision().intValue() != newCategory.getRevision().intValue()){
			isSameData = false;
		}
		
		if (!newCategory.getName().equals(oldCategory.getName())) {
			isSameData = false;
		}
		
		if (newCategory.getKey().longValue() != oldCategory.getKey().longValue()) {
			isSameData = false;
		}
		
		if (!isSameData) {
			try {
				newCategory.setVersion(oldCategory.getVersion());
				update(newCategory);
			} catch (BasePersistenceException e) {
				logger.error(
						"Error updating the TasktypeCategory in the synchronization process",
						e);
			} catch (Exception e) {
				logger.error(
						"Error updating the TasktypeCategory in the synchronization process",
						e);
			}
		}
		
	}
	
	@Override
	public List<TaskTypeCategory> getTaskTypeCategoriesByLaborType(
			LaborType laborType) throws BasePersistenceException {
		
		if(laborType == null){
			return new ArrayList<TaskTypeCategory>();
		}
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT ltc.taskTypeCategory ");
		query.append("FROM  LaborTypeTaskTypeCat ltc ");
		query.append("WHERE ltc.status = :STATUS ");
		query.append("AND ltc.laborType.id = :LABOR_TYPE_ID ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("LABOR_TYPE_ID", laborType.getId());

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException e) {
			logger.error("Error getting the skills by taskType " + laborType.getName(), e);
			throw e;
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
	public DataQueryPage<TaskTypeCategory> getDataPage(Map<String, Object> queryParams, List<String> restrictions,
			List<DataSortField> sortFields, Integer firstResult, Integer pageSize,Boolean fullRecords) {		
		sortFields = new ArrayList<DataSortField>();
		DataSortField dsf = new DataSortField();
		dsf.setName("name");
		dsf.setSortAsc(Boolean.TRUE);
		sortFields.add(dsf);
		DataQueryPage<TaskTypeCategory> registers = super.loadDataPage(queryParams, restrictions, sortFields, firstResult, pageSize,fullRecords); 
		
		
		return registers;
	}
	
}
