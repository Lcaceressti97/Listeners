package com.millicom.rm.ejb.sync;

import java.util.HashMap;
import java.util.Map;

import javax.ejb.Stateless;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.entity.business.TaskStatus;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.sync.ISyncTaskStatusRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "syncTaskStatusBean")
public class SyncTaskStatusBean extends Synchronizer<TaskStatus> implements ISyncTaskStatusRemote {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(SyncTaskStatusBean.class);
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseCreate(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public TaskStatus convertResponseCreate(TaskStatus entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseEdit(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public TaskStatus convertResponseEdit(TaskStatus entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseDelete(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public TaskStatus convertResponseDelete(TaskStatus entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseGet(com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public TaskStatus convertResponseGet(SyncResponseDTO syncResponse) {
		TaskStatus taskStatus = new TaskStatus();
		String taskStatusName = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_NAME));
		Long taskStatusKey = Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY)));
		taskStatus.setKey(taskStatusKey);
		taskStatus.setName(taskStatusName);
		taskStatus.setRevision(Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_REVISION))));
		
		
		String usedInMobile = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_USED_IN_MOBILE));
		
		if(usedInMobile.equals("0")){
			taskStatus.setUsedInMobile(Boolean.FALSE);
		}else{
			taskStatus.setUsedInMobile(Boolean.TRUE);
		}
		
		TaskStatus persistedTaskStatus;	
		try {
			persistedTaskStatus = HandlerLookupEjb.getTaskStatusManager().getTaskStatusByKey(taskStatusKey);
			if(persistedTaskStatus!= null && persistedTaskStatus.getId() != null){
				taskStatus.setId(persistedTaskStatus.getId());
			}
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the task status by its key",e);
		}
		
		return taskStatus;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#getManagerPersistence()
	 */
	@Override
	public IManagerPersistence<TaskStatus> getManagerPersistence() {
		return HandlerLookupEjb.getTaskStatusManager();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsCreate(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsCreate(TaskStatus entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsEdit(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsEdit(TaskStatus entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsDelete(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsDelete(TaskStatus entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsSearch(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsGet(TaskStatus entity) {
		return new HashMap<String, Object>();
	}
}
