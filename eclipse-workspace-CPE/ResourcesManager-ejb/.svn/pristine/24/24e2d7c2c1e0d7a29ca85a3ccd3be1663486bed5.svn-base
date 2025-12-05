package com.millicom.rm.ejb.sync;

import java.util.HashMap;
import java.util.Map;

import javax.ejb.Stateless;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.sync.ISyncTaskTypeCategoryRemote;


/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "syncTaskTypeCategoryBean")
public class SyncTaskTypeCategoryBean extends Synchronizer<TaskTypeCategory> implements ISyncTaskTypeCategoryRemote{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(SyncTaskTypeCategoryBean.class);
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseCreate(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public TaskTypeCategory convertResponseCreate(TaskTypeCategory entity, SyncResponseDTO syncResponse) {
		entity.setKey(Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY))));
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseEdit(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public TaskTypeCategory convertResponseEdit(TaskTypeCategory entity, SyncResponseDTO syncResponse) {		
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseDelete(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public TaskTypeCategory convertResponseDelete(TaskTypeCategory entity, SyncResponseDTO syncResponse) {		
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseGet(com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public TaskTypeCategory convertResponseGet(SyncResponseDTO syncResponse) {
		TaskTypeCategory category = new TaskTypeCategory();
		String categoryName = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_NAME));
		TaskTypeCategory categoryInSystem = null;
		try {
			categoryInSystem = HandlerLookupEjb.getTaskTypeCategoryManager().getTaskTypeCategoryByName(categoryName);
		} catch (BasePersistenceException e) {
			logger.error("Error getting the task type category response",e);
			
		} catch (Exception e) {
			logger.error("Error getting the task type category response",e);
		}
		
		if(categoryInSystem != null){
			category.setId(categoryInSystem.getId());
		}
		category.setKey(Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY))));
		category.setName(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_NAME)));
		category.setRevision(Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_REVISION))));
		return category;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#getManagerPersistence()
	 */
	@Override
	public IManagerPersistence<TaskTypeCategory> getManagerPersistence() {
		return HandlerLookupEjb.getTaskTypeCategoryManager();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsCreate(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsCreate(TaskTypeCategory entity) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.TASK_TYPE_CATEGORY_NAME, entity.getName());
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsEdit(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsEdit(TaskTypeCategory entity) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.KEY, String.valueOf(entity.getKey()));
		parameters.put(SyncParameterKey.TASK_TYPE_CATEGORY_NAME, entity.getName());
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsDelete(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsDelete(TaskTypeCategory entity) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.KEY, String.valueOf(entity.getKey()));
		parameters.put(SyncParameterKey.TASK_TYPE_CATEGORY_NAME, entity.getName());
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsSearch(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsGet(TaskTypeCategory entity) {		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.DICTIONARY_TYPE, "TaskTypeCategory");
		return parameters;
	}
	
	/**
	 * 
	 * @return
	 */
	public IManagerPersistence<TaskTypeCategory> getManagerTaskTypeCategoryPersistence() {
		return HandlerLookupEjb.getTaskTypeCategoryManager();
	}
}
