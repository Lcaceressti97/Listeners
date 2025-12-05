package com.millicom.rm.ejb.sync;

import java.util.HashMap;
import java.util.Map;

import javax.ejb.Stateless;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.enums.EnumClosingReasonType;
import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.entity.business.ClosingReason;
import com.millicom.rm.entity.business.ClosingReasonType;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.sync.ISyncClosingReasonRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName="syncClosingReasonBean")
public class SyncClosingReasonBean extends Synchronizer<ClosingReason> implements ISyncClosingReasonRemote{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(SyncClosingReasonBean.class);

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.sync.Synchronizer#convertResponseCreate(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public ClosingReason convertResponseCreate(ClosingReason entity, SyncResponseDTO syncResponse) {
		entity.setKey(Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY))));
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.sync.Synchronizer#convertResponseEdit(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public ClosingReason convertResponseEdit(ClosingReason entity, SyncResponseDTO syncResponse) {		
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.sync.Synchronizer#convertResponseDelete(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public ClosingReason convertResponseDelete(ClosingReason entity, SyncResponseDTO syncResponse) {		
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.sync.Synchronizer#convertResponseGet(com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public ClosingReason convertResponseGet(SyncResponseDTO syncResponse) {
		
		String typeValue = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_CLOSING_REASON_TYPE));
		
		ClosingReasonType type = new ClosingReasonType();
		
		if(typeValue.equals(SyncParameterKey.CANCELLATION_REASON)){
			type.setId(EnumClosingReasonType.CANCELLATION_REASON.getType());
		}else if(typeValue.equals(SyncParameterKey.REJECTION_REASON)){
			type.setId(EnumClosingReasonType.REJECTION_REASON.getType());
		} else if(typeValue.equals(SyncParameterKey.INCOMPLETE_REASON)){
			type.setId(EnumClosingReasonType.INCOMPLETE_REASON.getType());
		} else if(typeValue.equals(SyncParameterKey.SOLUTION_REASON)){
			type.setId(EnumClosingReasonType.SOLUTION_REASON.getType());
		} else {
			logger.warn("ClosingReason type not supported "+typeValue);
			return null;
		}
		String name = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_NAME));
		
		
		ClosingReason closingReasonPersisted = null;		
		try {			
			closingReasonPersisted = HandlerLookupEjb.getClosingReasonManager().getClosingReasonByNameAndType(name, type);
			logger.debug("Sync closing reason in system "+ReflectionUtil.toStringObject(closingReasonPersisted));
		} catch (BasePersistenceException e) {
			logger.error("Error getting the reason",e);
		} catch (Exception e) {
			logger.error("Error getting the reason",e);
		}	
		
		ClosingReason reason = new ClosingReason();
		
		if(closingReasonPersisted != null){
			reason.setId(closingReasonPersisted.getId());
		}
		
		reason.setType(type);
		reason.setKey(Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY))));
		reason.setName(name);
		reason.setRevision(Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_REVISION))));
				
		TaskType taskType = null;
		
		try {
			String valueOf = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_PARENT_TASK_TYPE));
			
			
			if (StringUtils.isNumeric(valueOf)) {
				
				Long valueOfLong = NumberUtils.toLong(valueOf, NumberUtils.LONG_MINUS_ONE);
				
				StringBuilder query = new StringBuilder();
				query.append("SELECT taskType ");
				query.append("FROM TaskType taskType ");
				query.append("WHERE taskType.key ");
				query.append("= :TYPE_KEY ");
				query.append("AND taskType.status = :STATUS ");
				HashMap<String, Object> params = new HashMap<String, Object>();
				params.put("TYPE_KEY", valueOfLong);
				params.put("STATUS", EnumStatus.ACTIVE);
				taskType = getManagerTaskTypePersistence().getElement(EnumQueryType.QUERY_JPQL, query.toString(),
						params);
				reason.setParentTaskType(taskType);
			}
		} catch (BasePersistenceException e) {
			logger.warn("Error getting the task type",e);
		} catch (Exception e) {
			logger.warn("Error getting the task type",e);
		}
		
		if(reason.getId() == null){
			logger.debug("New closing reason from click "+ReflectionUtil.toStringObject(reason));
		}
				
		return reason;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#getManagerPersistence()
	 */
	@Override
	public IManagerPersistence<ClosingReason> getManagerPersistence() {
		return HandlerLookupEjb.getClosingReasonManager();
	}
	
	/**
	 * 
	 * @return
	 */
	public IManagerPersistence<TaskType> getManagerTaskTypePersistence() {
		return HandlerLookupEjb.getTaskTypeManager();
	}
	
	/**
	 * 
	 * @return
	 */
	public IManagerPersistence<ClosingReason> getManagerClosingReasonPersistence() {
		return HandlerLookupEjb.getClosingReasonManager();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsCreate(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsCreate(ClosingReason entity) {
		Map<String,Object> parameters = new HashMap<String, Object>();
		if(entity.getParentTaskType() == null){
			parameters.put(SyncParameterKey.PARENT_TASK_TYPE_KEY, "-1");
			parameters.put(SyncParameterKey.PARENT_TASK_TYPE_NAME, "Default");
		}else{
			parameters.put(SyncParameterKey.PARENT_TASK_TYPE_KEY, String.valueOf(entity.getParentTaskType().getKey()));	
			parameters.put(SyncParameterKey.PARENT_TASK_TYPE_NAME, entity.getParentTaskType().getName());	
		}		
		parameters.put(SyncParameterKey.CLOSING_REASON_NAME, entity.getName());
		parameters.put(SyncParameterKey.CLOSING_REASON_TYPE, entity.getType().getId());
		
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsEdit(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsEdit(ClosingReason entity) {
		
		Map<String,Object> parameters = new HashMap<String, Object>();		
		if(entity.getParentTaskType() == null){
			parameters.put(SyncParameterKey.PARENT_TASK_TYPE_KEY, "-1");
			parameters.put(SyncParameterKey.PARENT_TASK_TYPE_NAME, "Default");
		}else{
			parameters.put(SyncParameterKey.PARENT_TASK_TYPE_KEY, String.valueOf(entity.getParentTaskType().getKey()));
			parameters.put(SyncParameterKey.PARENT_TASK_TYPE_NAME, entity.getParentTaskType().getName());	
		}	
		parameters.put(SyncParameterKey.CLOSING_REASON_NAME, entity.getName());
		parameters.put(SyncParameterKey.CLOSING_REASON_TYPE, entity.getType().getId());
		parameters.put(SyncParameterKey.KEY, String.valueOf(entity.getKey()));
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsDelete(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsDelete(ClosingReason entity) {
		
		Map<String,Object> parameters = new HashMap<String, Object>();		
		parameters.put(SyncParameterKey.CLOSING_REASON_TYPE, entity.getType().getId());
		parameters.put(SyncParameterKey.KEY, String.valueOf(entity.getKey()));
		parameters.put(SyncParameterKey.CLOSING_REASON_NAME, entity.getName());
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsGet(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsGet(ClosingReason entity) {
		Map<String,Object> parameters = new HashMap<String, Object>();				
		return parameters;
	}
}
