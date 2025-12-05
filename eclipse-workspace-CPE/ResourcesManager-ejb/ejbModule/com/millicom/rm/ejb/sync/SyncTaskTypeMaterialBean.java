package com.millicom.rm.ejb.sync;

import java.util.HashMap;
import java.util.Map;

import javax.ejb.Stateless;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.entity.business.TaskTypeMaterial;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.sync.ISyncTaskTypeMaterialRemote;

/**
 * SyncTaskTypeMaterialBean.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 19-jul-2016 16:00:07 2016
 */
@Stateless(mappedName = "syncTaskTypeMaterialBean")
public class SyncTaskTypeMaterialBean extends Synchronizer<TaskTypeMaterial> implements
		ISyncTaskTypeMaterialRemote {

	/** The serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseCreate(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.dto.SyncResponseDTO)
	 */
	@Override
	public TaskTypeMaterial convertResponseCreate(TaskTypeMaterial entity, SyncResponseDTO syncResponse) {

		entity.setKey(Long.valueOf(String
				.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY))));
		return entity;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.sync.Synchronizer#convertResponseEdit(com.millicom
	 * .rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public TaskTypeMaterial convertResponseEdit(TaskTypeMaterial entity, SyncResponseDTO syncResponse) {
		return entity;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.sync.Synchronizer#convertResponseDelete(com.millicom
	 * .rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public TaskTypeMaterial convertResponseDelete(TaskTypeMaterial entity, SyncResponseDTO syncResponse) {
		return entity;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.sync.Synchronizer#convertResponseGet(com.millicom
	 * .rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public TaskTypeMaterial convertResponseGet(SyncResponseDTO syncResponse) {
		TaskTypeMaterial taskTypeMaterial = new TaskTypeMaterial();
		taskTypeMaterial.setKey(Long.valueOf(String.valueOf(syncResponse.getParams().get(
				SyncParameterKey.RESPONSE_KEY))));
		return taskTypeMaterial;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.ejb.sync.Synchronizer#getManagerPersistence()
	 */
	@Override
	public IManagerPersistence<TaskTypeMaterial> getManagerPersistence() {
		return HandlerLookupEjb.getTaskTypeMaterialManager();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.sync.Synchronizer#populateParamsCreate(com.millicom
	 * .rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsCreate(TaskTypeMaterial entity) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.TASK_TYPE_MATERIAL, entity.getTaskTypeMaterilaSyncDTO());
		return parameters;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.sync.Synchronizer#populateParamsEdit(com.millicom
	 * .rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsEdit(TaskTypeMaterial entity) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.TASK_TYPE_MATERIAL, entity.getTaskTypeMaterilaSyncDTO());
		return parameters;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.sync.Synchronizer#populateParamsDelete(com.millicom
	 * .rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsDelete(TaskTypeMaterial entity) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.TASK_TYPE_MATERIAL, entity.getTaskTypeMaterilaSyncDTO());
		return parameters;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.sync.Synchronizer#populateParamsSearch(com.millicom
	 * .rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsGet(TaskTypeMaterial entity) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.DICTIONARY_TYPE, "TaskTypeMaterial");
		return parameters;
	}

	/**
	 * Gets the manager task type material persistence.
	 *
	 * @return the manager task type material persistence
	 */
	public IManagerPersistence<TaskTypeMaterial> getManagerTaskTypeMaterialPersistence() {
		return HandlerLookupEjb.getTaskTypeMaterialManager();
	}
}
