/*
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
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeMaterial;
import com.millicom.rm.interfaces.manager.business.IManagerTaskTypeMaterialRemote;

/**
 * ManagerTaskTypeMaterialBean.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 08-jul-2016 11:36:59 2016
 */
@Stateless(mappedName = "managerTaskTypeMaterialBean")
public class ManagerTaskTypeMaterialBean extends
ManagerPersistence<TaskTypeMaterial> implements IManagerTaskTypeMaterialRemote {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;


	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerTaskTypeCategoryBean.class);

	/**
	 * The em attribute

	/** The em attribute. */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerTaskTypeMaterialRemote#getTaskTypeMaterialByTaskTypeId(com.millicom.rm.entity.business.TaskType)
	 */
	@Override
	public List<TaskTypeMaterial> getTaskTypeMaterialByTaskTypeId(TaskType taskType)
			throws BasePersistenceException {
		
		if(taskType == null){
			return  new ArrayList<TaskTypeMaterial>();
		}
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT ttm ");
		query.append("FROM  TaskTypeMaterial ttm ");
		query.append("WHERE ttm.status = :STATUS ");
		query.append("AND ttm.taskType.id = :TASK_TYPE_ID ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("TASK_TYPE_ID", taskType.getId());

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the materials by taskType: "+taskType.getName(), e);
			throw e;
		}
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerTaskTypeMaterialRemote#deleteTaskTypeMaterials(java.util.List)
	 */
	public void deleteTaskTypeMaterials(List<Long> taskTypeMaterialIdList) throws BasePersistenceException {
		if (taskTypeMaterialIdList != null && !taskTypeMaterialIdList.isEmpty()) {
			StringBuilder query = new StringBuilder();
			query.append("DELETE FROM  TaskTypeMaterial ttm ");
			query.append("WHERE ttm.status = :STATUS ");
			query.append("AND ttm.id IN :TASK_TYPE_ID_LIST");

			Map<String, Object> params = new HashMap<String, Object>();
			params.put("STATUS", EnumStatus.ACTIVE);
			params.put("TASK_TYPE_ID_LIST", taskTypeMaterialIdList);

			try {
				executeMassiveQuery(EnumQueryType.QUERY_JPQL, query.toString(), params);

			} catch (BasePersistenceException e) {
				logger.error(
						"Error deleting the task type Material list: " + taskTypeMaterialIdList.toString(), e);
				throw e;
			}
		}
	}
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerTaskTypeMaterialRemote#inavtivateTaskTypeMaterials(java.lang.Long)
	 */
	public void inactivateTaskTypeMaterials(Long id)
			throws BasePersistenceException {

		StringBuilder query = new StringBuilder();
		query.append("UPDATE TaskTypeMaterial ttm SET ttm.status = :INACTIVE_STATUS ");
		query.append("WHERE ttm.status = :STATUS ");
		query.append("AND ttm.taskType.id = :TASK_TYPE_ID");

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("INACTIVE_STATUS", EnumStatus.INACTIVE);
		params.put("TASK_TYPE_ID", id);

		try {
			executeMassiveQuery(EnumQueryType.QUERY_JPQL, query.toString(), params);

		} catch (BasePersistenceException e) {
			logger.error("Error inactivating the task type Material list for the tasktype: " + id, e);
			throw e;
		}
	}
}
