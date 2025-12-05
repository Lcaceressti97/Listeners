package com.millicom.rm.ejb.sync;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.ejb.EJBContext;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;

import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;
import org.apache.commons.lang.math.NumberUtils;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumActionTypeSync;
import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.SyncConnectionException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.logger.RMTimeLogger;
import com.millicom.rm.api.logger.TimerLogLatch;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.sync.ISyncService;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.entity.ISyncEntity;
import com.millicom.rm.entity.business.ClosingReason;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.LaborTypeTaskTypeCat;
import com.millicom.rm.entity.business.Skill;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.entity.sync.ServiceParamSync;
import com.millicom.rm.entity.sync.ServiceSync;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

import net.sf.ehcache.transaction.TransactionTimeoutException;

/**
 * @author gquinones
 *
 */
public abstract class Synchronizer<T extends EntityBase> implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(Synchronizer.class);
	
	private static RMTimeLogger TIMER_LOGGER = RMLoggerFactory.getTimeLogger(Synchronizer.class);
	
	/**
	 * 
	 */
	@Resource
	private EJBContext context;
	
	/**
	 * @param entity
	 * @param enumDataSync
	 * @param actionTypeSync
	 * @throws SynchronizationException
	 */
	protected void synchronize(T entity, EnumDataSync enumDataSync, EnumActionTypeSync actionTypeSync) throws SynchronizationException{
		
		Map<String, Object> params = new HashMap<String, Object>();
		
		ServiceSync serviceSync = getServiceSync(enumDataSync);
		
		if(serviceSync == null){
			logger.error("Synchronization service not found id="+enumDataSync.getId());
			throw new SynchronizationException("Synchronization service not found id="+enumDataSync.getId());
		}
		
		ISyncService syncService = getImplServiceSync(serviceSync);
		List<ServiceParamSync> listServiceParamSync = getServiceParamSync(serviceSync.getId());
		
		if(listServiceParamSync != null){
			
			for(ServiceParamSync paramSync : listServiceParamSync){
				params.put(paramSync.getName(), paramSync.getValue());
			}
		}
		
		TimerLogLatch latch = TIMER_LOGGER.startTimeLog("call synchronize action "+actionTypeSync.toString()+" for "+enumDataSync.toString());
		
		try {
			if(!EnumActionTypeSync.GET.equals(actionTypeSync)){
				
				params.putAll(populateParams(entity, actionTypeSync));			
				SyncResponseDTO syncResponse = executeAction(actionTypeSync, syncService, params);
				entity = convertResponse(actionTypeSync, entity, syncResponse);
				
				if(EnumActionTypeSync.CREATE.equals(actionTypeSync) || (entity instanceof LaborType)){
					try {
						getManagerPersistence().update(entity);
					} catch (BasePersistenceException e) {
						logger.error("Error updating information "+entity.getClass().getName());
						throw new SynchronizationException("Error updating information "+entity.getClass().getName(), e);
					}
				}
				
			}else{
				List<T> newData = new ArrayList<T>();
				params.putAll(populateParams(entity, actionTypeSync));
				List<SyncResponseDTO> listSyncResponse = getData(syncService, params);
				
				if(listSyncResponse != null){
					for(SyncResponseDTO syncResponse: listSyncResponse){	
						
						T convertResponse = convertResponse(actionTypeSync, null, syncResponse);
						
						if(convertResponse != null){
							
							newData.add(convertResponse);
						}
					}
					
					List<T> currentData = null;
					try{	
						currentData = getManagerPersistence().getActiveCompleteList();
					} catch (BasePersistenceException e) {
						logger.error("Error getting synchronization service data", e);
						throw new SynchronizationException("Error getting synchronization service data");
					}
					
					try{
						merge(currentData, newData);
					}catch(Exception ex){
						logger.error("Error getting synchronization service data", ex);
					}

				}	
			}
		} finally {
			TIMER_LOGGER.stoptTimeLog(latch);
		}
	}
	
	/**
	 * @param enumDataSync
	 * @return
	 */
	protected ISyncService getImplServiceSync(ServiceSync serviceSync) throws SynchronizationException{		
		Class<?> serviceSyncImpl = null;		
		ISyncService instance = null;
		
		try {
			serviceSyncImpl = Class.forName(serviceSync.getImplSync(),true,Thread.currentThread().getContextClassLoader());
			instance = (ISyncService)serviceSyncImpl.newInstance();
		} catch (ClassNotFoundException e) {
			logger.error("Class not found "+serviceSync.getImplSync());
			throw new SynchronizationException("Class not found "+serviceSync.getImplSync(), e);
		}catch (InstantiationException e) {
			logger.error("Error instantiating "+serviceSync.getImplSync());
			throw new SynchronizationException("Error instantiating "+serviceSync.getImplSync(), e);
		} catch (IllegalAccessException e) {
			logger.error("Error instantiating "+serviceSync.getImplSync());
			throw new SynchronizationException("Error instantiating "+serviceSync.getImplSync(), e);
		}
		
		return instance;
	}
	
	/**
	 * @param enumDataSync
	 * @return
	 * @throws SynchronizationException
	 */
	protected ServiceSync getServiceSync(EnumDataSync enumDataSync) throws SynchronizationException{
		
		ServiceSync serviceSync = null;
		
		try {
			serviceSync = HandlerLookupEjb.getServiceSyncManager().findById(enumDataSync.getId());
		} catch (BasePersistenceException e) {
			logger.error("Error getting synchronization service data", e);
			throw new SynchronizationException("Error getting synchronization service data");
		}
		
		return serviceSync;
		
	}
	
	/**
	 * @param serviceSyncId
	 * @return
	 * @throws SynchronizationException
	 */
	protected List<ServiceParamSync> getServiceParamSync(Long serviceSyncId) throws SynchronizationException{
		
		List<ServiceParamSync> serviceParamSyncList = null;
		
		try {
			serviceParamSyncList = HandlerLookupEjb.getServiceParamSyncManager().getListServiceParamsSync(serviceSyncId);
		} catch (BasePersistenceException e) {
			logger.error("Error getting synchronization service data", e);
			throw new SynchronizationException("Error getting synchronization service data");
		}
		
		return serviceParamSyncList;		
	}
	
	/**
	 * @param entity
	 * @param enumDataSync
	 * @return
	 */
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public T create(T entity, EnumDataSync enumDataSync) throws SynchronizationException{
		
		try{	
			entity = getManagerPersistence().persist(entity);
			synchronize(entity, enumDataSync, EnumActionTypeSync.CREATE);
			return entity;
			
		} catch (BasePersistenceException e) {
			logger.error("Error creating "+entity.getClass().getName() +" id:"+entity.getId(), e);
			context.setRollbackOnly();
			throw new SynchronizationException(e.getMessage(), e);
		}
	}
	
	/**
	 * @param entity
	 * @return
	 */
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void edit(T entity, EnumDataSync enumDataSync) throws SynchronizationException{
		
		try{	
			entity = getManagerPersistence().update(entity);
			synchronize(entity, enumDataSync, EnumActionTypeSync.EDIT);
			
		} catch (BasePersistenceException e) {
			logger.error("Error updating "+entity.getClass().getName() +" id:"+entity.getId(), e);
			context.setRollbackOnly();
			throw new SynchronizationException(e.getMessage(), e);
		}
	}
	
	/**
	 * @param entities
	 * @param enumDataSync
	 */
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void edit(List<T> entities, EnumDataSync enumDataSync) throws SynchronizationException{
		
		for(T entity: entities){
			edit(entity, enumDataSync);
		}
	}
	
	/**
	 * @param entity
	 * @param enumDataSync
	 * @throws SynchronizationException
	 * @throws EntityWithRelationshipException 
	 */
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void delete(T entity,EnumDataSync enumDataSync) throws SynchronizationException, EntityWithRelationshipException{
		
		try {
			getManagerPersistence().markAsDisabled(entity);
			synchronize(entity, enumDataSync, EnumActionTypeSync.DELETE);
		} catch (EntityWithRelationshipException e) {
			logger.debug("The entity +"+entity.getClass().getName()+"+ can not be deleted, it has related information");
			context.setRollbackOnly();
			throw e;
		} catch (BasePersistenceException e) {
			logger.error("Error deleting "+entity.getClass().getName() +" id:"+entity.getId(), e);
			context.setRollbackOnly();
			throw new SynchronizationException(e.getMessage(), e);
		}
	}
	
	/**
	 * @param entities
	 * @param enumDataSync
	 * @throws SynchronizationException
	 */
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void delete(List<T> entities,EnumDataSync enumDataSync) throws SynchronizationException{
		
		for(T entity: entities){
			edit(entity, enumDataSync);
		}
	}
	
	/**
	 * @param enumDataSync
	 * @throws SynchronizationException
	 */
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void getData(EnumDataSync enumDataSync) throws SynchronizationException{
		synchronize(null, enumDataSync, EnumActionTypeSync.GET);
	}
	
	/**
	 * @param enumDataSync
	 * @throws SynchronizationException
	 */
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void getData(EnumDataSync enumDataSync, T entity) throws SynchronizationException{
		synchronize(entity, enumDataSync, EnumActionTypeSync.GET);
	}
	
	/**
	 * @param entity
	 * @param syncResponse
	 * @return
	 */
	private T convertResponse(EnumActionTypeSync actionTypeSync, T entity, SyncResponseDTO syncResponse){
		
		switch (actionTypeSync) {
		case CREATE:			
			return convertResponseCreate(entity, syncResponse);
			
		case EDIT:			
			return convertResponseEdit(entity, syncResponse);
			
		case DELETE:			
			return convertResponseDelete(entity, syncResponse);
			
		case GET:			
			return convertResponseGet(syncResponse);

		default:
			return null;
		}		
	}
	
	/**
	 * @param actionTypeSync
	 * @return
	 */
	private Map<String, Object> populateParams(T entity, EnumActionTypeSync actionTypeSync){
		
		switch (actionTypeSync) {
		case CREATE:			
			return populateParamsCreate(entity);
			
		case EDIT:			
			return populateParamsEdit(entity);
			
		case DELETE:			
			return populateParamsDelete(entity);
			
		case GET:			
			return populateParamsGet(entity);

		default:
			return null;
		}
		
	}
	
	/**
	 * @param actionTypeSync
	 * @return
	 * @throws SynchronizationException 
	 */
	private SyncResponseDTO executeAction(EnumActionTypeSync actionTypeSync, ISyncService syncService, Map<String, Object> params) throws SynchronizationException{
		
		try {
			
			switch (actionTypeSync) {
			case CREATE:			
				return syncService.create(params);
				
			case EDIT:			
				return syncService.edit(params);
				
			case DELETE:			
				return syncService.delete(params);

			default:
				return null;
			}
		} catch (SyncActionException e) {
			logger.error("Error synchronization, error invoking la operation create:");
			throw new SynchronizationException(e.getMessage(), e);
		} catch (SyncConnectionException e) {
			logger.error("Error synchronization, error connecting to the service");
			throw new SynchronizationException(e.getMessage(), e);
		} catch (UnexpectedException e) {
			logger.error("Error synchronization, error unexpected ");
			throw new SynchronizationException(e.getMessage(), e);
		}catch (TransactionTimeoutException e) {
			logger.error("Error synchronization, timeout transaction ");
			throw new SynchronizationException(e.getMessage(), e);
		}
	}
	
	
	/**
	 * @param syncService
	 * @param params
	 * @return
	 * @throws SynchronizationException
	 */
	private List<SyncResponseDTO> getData(ISyncService syncService, Map<String, Object> params) throws SynchronizationException{
		try {
			return syncService.getData(params);
		} catch (SyncActionException e) {
			logger.error("Error synchronization, error invoking la operation getData:");
			throw new SynchronizationException(e.getMessage(), e);
		} catch (SyncConnectionException e) {
			logger.error("Error synchronization, error connecting to the service");
			throw new SynchronizationException(e.getMessage(), e);
		} catch (UnexpectedException e) {
			logger.error("Error synchronization, error unexpected ");
			throw new SynchronizationException(e.getMessage(), e);
		}catch (TransactionTimeoutException e) {
			logger.error("Error synchronization, timeout transaction ");
			throw new SynchronizationException(e.getMessage(), e);
		}
	}
	
	

	/**
	 * @param currentData
	 * @param newData
	 * @throws SynchronizationException 
	 */
	@SuppressWarnings("unchecked")
	private void merge(List<T> currentData, List<T> newData) throws SynchronizationException{
		
		Map<Long, T> mapData = (Map<Long, T>) RMUtil.getInstance().convertToMap(currentData);
		
		if(logger.isDebugEnabled()){			
			logger.debug("RM CURRENT DATA : "+ReflectionToStringBuilder.toString(currentData, ToStringStyle.MULTI_LINE_STYLE));
			for (T t : newData) {
				logger.debug("DATA FROM CLIC : "+ReflectionUtil.toStringObject(t));
			}
		}
		

		
		for(T entity: newData){
			if(currentData.contains(entity)){
				
				if(entity instanceof TaskType){
					HandlerLookupEjb.getTaskTypeManager().synchronizeData((TaskType)entity,(TaskType)mapData.get(entity.getId()));
				}else if(entity instanceof TaskTypeCategory){
					HandlerLookupEjb.getTaskTypeCategoryManager().synchronizeData((TaskTypeCategory)entity,(TaskTypeCategory)mapData.get(entity.getId()));
				}else if(entity instanceof ClosingReason){
					HandlerLookupEjb.getClosingReasonManager().synchronizeData((ClosingReason)entity,(ClosingReason)mapData.get(entity.getId()));
				}else if(entity instanceof Skill){
					HandlerLookupEjb.getSkillManager().synchronizeData((Skill)entity,(Skill)mapData.get(entity.getId()));
				}else if(entity instanceof LaborType){
					HandlerLookupEjb.getLaborTypeManager().synchronizeData((LaborType)entity,(LaborType)mapData.get(entity.getId()));
				}
				else{
					Boolean sameDate = ReflectionUtil.getInstance().hasSameData(entity, mapData.get(entity.getId()));					
					if(!sameDate){
						try {
							getManagerPersistence().update(entity);	
						} catch (BasePersistenceException e) {
							logger.error("Error updating information "+this.getClass().getName());
							throw new SynchronizationException("Error updating information "+entity.getClass().getName(), e);
						}
					}
				}
			}else{
				try {									
					if(entity instanceof TaskType){
						TaskType taskType = (TaskType) entity;
						logger.info("After casting");
						if(taskType.getTaskTypeCategory() != null && taskType.getTaskTypeCategory().getId() != null){
							logger.info("inside if 1");
							List<Skill> skills = taskType.getSkills();
							logger.info("tasktype name is :" + taskType.getName());
							
							if(skills == null || skills.isEmpty()){
								logger.info("The skills are empty for "+taskType.getName());
							}
							
							taskType = HandlerLookupEjb.getTaskTypeManager().persist(taskType);						
							logger.info("create tasktype :" + taskType.getName() +"---"+taskType.getId());
							HandlerLookupEjb.getTaskTypeSkillManager().createTaskTypeSkill(taskType, skills);
							logger.info("The skill were associated :" + taskType.getName() +"---"+taskType.getId());
						}else{
							logger.error("The TaskType "+ taskType + "cannot be updated because the category is null");
						}
					}else{
						Long id = getManagerPersistence().persist(entity).getId();
						
						if(entity instanceof LaborType){
							LaborType laborType = new LaborType();
							laborType.setId(id);
							List<LaborTypeTaskTypeCat> laborTypeCategories = ((LaborType) entity).getLaborTypeTaskTypeCategories();
							
							for(LaborTypeTaskTypeCat laborTypeTaskTypeCat : laborTypeCategories){
								laborTypeTaskTypeCat.setLaborType(laborType);
							}
							
							HandlerLookupEjb.getLaborTypeTaskTypeCatManager().persist(laborTypeCategories);
						}
					}
				} catch (BasePersistenceException e) {
					logger.error("Error updating information "+this.getClass().getName());
					throw new SynchronizationException("Error updating information "+entity.getClass().getName(), e);
				}
			}
		}
		
		for(T entity: currentData){
			if(!newData.contains(entity)){
				
				try {
					Long key = ((ISyncEntity)entity).getKey();
					
					if(entity instanceof ISyncEntity && key != null && !key.equals(NumberUtils.LONG_MINUS_ONE)){
						logger.debug("Object to inactivate: "+entity.getClass().getName()+" RM DATA: "+entity.toString());
						getManagerPersistence().markAsDisabled(entity);						
					}					
				} catch (BasePersistenceException e) {
					logger.error("Error deleting information "+this.getClass().getName());
					throw new SynchronizationException("Error deleting information "+entity.getClass().getName(), e);
				}	
			}
		}
	}
	
	/**
	 * @return
	 */
	public abstract Map<String, Object> populateParamsCreate(T entity);
	
	/**
	 * @return
	 */
	public abstract Map<String, Object> populateParamsEdit(T entity);
	
	/**
	 * @return
	 */
	protected abstract Map<String, Object> populateParamsDelete(T entity);
	
	/**
	 * @return
	 */
	protected abstract Map<String, Object> populateParamsGet(T entity);
	
	/**
	 * @param entity
	 * @param syncResponse
	 * @return
	 */
	protected abstract T convertResponseCreate(T entity, SyncResponseDTO syncResponse);
	
	/**
	 * @param entity
	 * @param syncResponse
	 * @return
	 */
	protected abstract T convertResponseEdit(T entity, SyncResponseDTO syncResponse);
	
	/**
	 * @param entity
	 * @param syncResponse
	 * @return
	 */
	protected abstract T convertResponseDelete(T entity, SyncResponseDTO syncResponse);
	
	/**
	 * @param syncResponse
	 * @return
	 */
	protected abstract T convertResponseGet(SyncResponseDTO syncResponse);
	
	/**
	 * @return
	 */
	protected abstract IManagerPersistence<T> getManagerPersistence();
	
}
