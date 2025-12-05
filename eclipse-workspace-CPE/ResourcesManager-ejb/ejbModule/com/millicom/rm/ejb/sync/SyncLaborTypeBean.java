/*
 * Classname: SyncLaborTypeBean.java
 * @version 7/04/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.ejb.sync;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.annotation.Resource;
import javax.ejb.EJBContext;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.dto.TaskTypeCategoryDTO;
import com.millicom.rm.api.enums.EnumActionTypeSync;
import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.SyncConnectionException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.ISyncService;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.LaborTypeTaskTypeCat;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.entity.sync.ServiceParamSync;
import com.millicom.rm.entity.sync.ServiceSync;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.manager.business.IManagerLaborTypeTaskTypeCatRemote;
import com.millicom.rm.interfaces.manager.business.IManagerTaskTypeCategoryRemote;
import com.millicom.rm.interfaces.sync.ISyncLaborTypeRemote;

/**
 * The Class SyncLaborTypeBean.
 */
@Stateless(mappedName = "syncLaborTypeBean")
public class SyncLaborTypeBean extends Synchronizer<LaborType> implements ISyncLaborTypeRemote {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The context.
	 */
	@Resource
	private EJBContext context;
	
	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(SyncLaborTypeBean.class);
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsCreate(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsCreate(LaborType entity) {
		Map<String,Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.LABOR_TYPE_NAME, entity.getName());
		parameters.put(SyncParameterKey.LABOR_TYPE_CODE, entity.getCode());
		
		try {
			Area area = getArea();
			if(area != null && area.getName() != null){				
				parameters.put(SyncParameterKey.LABOR_TYPE_COUNTRY, area.getName());
			}
			
		} catch (BasePersistenceException e) {
			logger.error("Error al consultar el parámetro del sistema: "+EnumSystemParameterName.CODE_AREA,e);
		}
		
		List<TaskTypeCategoryDTO> categories = null;
		
		if(entity.getLaborTypeTaskTypeCategories() != null){		
			categories = new ArrayList<TaskTypeCategoryDTO>();
			for(LaborTypeTaskTypeCat category : entity.getLaborTypeTaskTypeCategories()){
				TaskTypeCategoryDTO dto = new TaskTypeCategoryDTO();
				dto.setKey(category.getKey() == null ? null : String.valueOf(category.getKey()));
				dto.setName(category.getTaskTypeCategory().getName());
				dto.setExternalRefID(category.getExternalRefID());
				categories.add(dto);
			}
		}
		
		parameters.put(SyncParameterKey.LABOR_TYPE_TASK_TYPE_CATEGORY, categories);
		
		return parameters;
	}

	/**
	 * Gets the area.
	 *
	 * @return the area
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	private Area getArea() throws BasePersistenceException {
		final String idCodeArea = HandlerLookupEjb.getSystemParameterManager().getSystemParameterStringValue(EnumSystemParameterName.CODE_AREA);
		Area area = HandlerLookupEjb.getAreaManager().findById(Long.valueOf(idCodeArea));
		return area;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsEdit(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsEdit(LaborType entity) {
		Map<String,Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.LABOR_TYPE_NAME, entity.getName());
		parameters.put(SyncParameterKey.LABOR_TYPE_CODE, entity.getCode());
		
		try {
			Area area = getArea();
			if(area != null && area.getName() != null){				
				parameters.put(SyncParameterKey.LABOR_TYPE_COUNTRY, area.getName());
			}
			
		} catch (BasePersistenceException e) {
			logger.error("Error al consultar el parámetro del sistema: PARAM_COUNTRY_NAME",e);
		}
		
		List<TaskTypeCategoryDTO> categories = null;
		
		if(entity.getLaborTypeTaskTypeCategories() != null){		
			categories = new ArrayList<TaskTypeCategoryDTO>();
			for(LaborTypeTaskTypeCat category : entity.getLaborTypeTaskTypeCategories()){
				TaskTypeCategoryDTO dto = new TaskTypeCategoryDTO();
				dto.setKey(category.getKey() == null ? null : String.valueOf(category.getKey()));
				dto.setName(category.getTaskTypeCategory().getName());
				dto.setExternalRefID(category.getExternalRefID());
				categories.add(dto);
			}				
		}
		
		List<TaskTypeCategoryDTO> categoriesDelete = null;
		
		if(entity.getLaborTypeTaskTypeCategoriesDelete() != null){		
			categoriesDelete = new ArrayList<TaskTypeCategoryDTO>();
			for(LaborTypeTaskTypeCat category : entity.getLaborTypeTaskTypeCategoriesDelete()){
				TaskTypeCategoryDTO dto = new TaskTypeCategoryDTO();
				dto.setKey(category.getKey() == null ? null : String.valueOf(category.getKey()));
				dto.setName(category.getTaskTypeCategory().getName());
				dto.setExternalRefID(category.getExternalRefID());
				categoriesDelete.add(dto);
			}				
		}
				
		parameters.put(SyncParameterKey.LABOR_TYPE_TASK_TYPE_CATEGORY, categories);
		parameters.put(SyncParameterKey.LABOR_TYPE_TASK_TYPE_CATEGORY_DELETE, categoriesDelete);
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsDelete(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsDelete(LaborType entity) {
		Map<String,Object> parameters = new HashMap<String, Object>();
		List<TaskTypeCategoryDTO> categoriesDelete = null;
		
		if(entity.getLaborTypeTaskTypeCategoriesDelete() != null){		
			categoriesDelete = new ArrayList<TaskTypeCategoryDTO>();
			for(LaborTypeTaskTypeCat category : entity.getLaborTypeTaskTypeCategoriesDelete()){
				
				TaskTypeCategoryDTO dto = new TaskTypeCategoryDTO();
				dto.setExternalRefID(category.getExternalRefID());
				categoriesDelete.add(dto);
				
			}				
		}
		
		parameters.put(SyncParameterKey.LABOR_TYPE_TASK_TYPE_CATEGORY_DELETE, categoriesDelete);
		
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsGet(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsGet(LaborType entity) {
		Map<String,Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.DICTIONARY_TYPE, "laborType");
		
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseCreate(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.dto.SyncResponseDTO)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public LaborType convertResponseCreate(LaborType entity,
			SyncResponseDTO syncResponse) {
		HashMap<String, String> keys = (HashMap<String, String>) syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY);
		
		for(LaborTypeTaskTypeCat category : entity.getLaborTypeTaskTypeCategories()){
			category.setKey(Long.valueOf(keys.get(category.getExternalRefID())));
		}
		
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseEdit(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.dto.SyncResponseDTO)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public LaborType convertResponseEdit(LaborType entity,
			SyncResponseDTO syncResponse) {
		HashMap<String, String> keys = (HashMap<String, String>) syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY);
		
		for(LaborTypeTaskTypeCat category : entity.getLaborTypeTaskTypeCategories()){
			if(keys.get(category.getExternalRefID()) != null)
				category.setKey(Long.valueOf(keys.get(category.getExternalRefID())));
		}
		
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseDelete(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.dto.SyncResponseDTO)
	 */
	@Override
	public LaborType convertResponseDelete(LaborType entity,
			SyncResponseDTO syncResponse) {
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseGet(com.millicom.rm.api.dto.SyncResponseDTO)
	 */
	@Override
	public LaborType convertResponseGet(SyncResponseDTO syncResponse) {
		LaborType laborType = new LaborType();
		laborType.setLaborTypeTaskTypeCategories(new ArrayList<LaborTypeTaskTypeCat>());
		String laborTypeName = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_NAME));
		
		LaborType laborTypePersisted = null;
		
		try {
			laborTypePersisted = HandlerLookupEjb.getLaborTypeManager().getLaborTypeByName(laborTypeName);
		} catch (BasePersistenceException e) {
			logger.error("Error getting the labor type",e);
		} catch (Exception e) {
			logger.error("Error getting the labor type",e);
		}
		
		laborType.setName(laborTypeName);
		laborType.setRevision(Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_REVISION))));
		laborType.setCode(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_CODE)));
		
		List<Map<String, Object>> laborTypeCategories =
				(ArrayList<Map<String, Object>>) syncResponse.getParams().get(SyncParameterKey.RESPONSE_TASK_TYPE_CATEGORY);
		
		IManagerTaskTypeCategoryRemote managerTaskTypeCategory = HandlerLookupEjb.getTaskTypeCategoryManager();
		try {
			for(Map<String, Object> category : laborTypeCategories){
				LaborTypeTaskTypeCat newCategory = new LaborTypeTaskTypeCat();
				TaskTypeCategory ttc = managerTaskTypeCategory.getTaskTypeCategoryByName(
						String.valueOf(category.get(SyncParameterKey.RESPONSE_TASK_TYPE_CATEGORY_NAME)));
				newCategory.setTaskTypeCategory(ttc);
				newCategory.setKey(Long.valueOf(String.valueOf(category.get(SyncParameterKey.RESPONSE_KEY))));
				newCategory.setExternalRefID(String.valueOf(category.get(SyncParameterKey.RESPONSE_EXTERNAL_REF_ID)));
				laborType.getLaborTypeTaskTypeCategories().add(newCategory);
			}
		} catch (BasePersistenceException e) {
			logger.error(
					"Error updating the LaborTypeTaskTypeCat in the synchronization process [convertResponseGet]", e);
		} catch (Exception e) {
			logger.error(
					"Error updating the LaborTypeTaskTypeCat in the synchronization process [convertResponseGet]", e);
		}
		
		if(laborTypePersisted != null){
			laborType.setId(laborTypePersisted.getId());
			laborType.setCode(laborTypePersisted.getCode());
			laborType.setDescription(laborTypePersisted.getDescription());
			laborType.setPrice(laborTypePersisted.getPrice());
			laborType.setStatus(laborTypePersisted.getStatus());
			
			List<Provider> providers = new ArrayList<Provider>();
			List<TaskTypeCategory> categories = new ArrayList<TaskTypeCategory>();
			
			try {
				providers = HandlerLookupEjb.getProviderManager().getProvidersByLaborType(laborTypePersisted);
				laborType.setProviders(providers);
			} catch (BasePersistenceException e) {
				logger.error("Error getting the providers by labor type = " + laborTypePersisted, e);
			}
			
			try {
				categories = HandlerLookupEjb.getTaskTypeCategoryManager().getTaskTypeCategoriesByLaborType(laborTypePersisted);
				laborType.setTaskTypeCategories(categories);
			} catch (BasePersistenceException e) {
				logger.error("Error getting the categories by labor type = " + laborTypePersisted, e);
			}
		}
		
		return laborType;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#getManagerPersistence()
	 */
	@Override
	public IManagerPersistence<LaborType> getManagerPersistence() {
		return HandlerLookupEjb.getLaborTypeManager();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#create(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.enums.EnumDataSync)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public LaborType create(LaborType entity, EnumDataSync enumDataSync) throws SynchronizationException {
		createTaskTypeCategory(entity.getTaskTypeCategories());
		
		try{
			entity = getManagerPersistence().persist(entity);
			
			StringBuilder externalRefID = new StringBuilder();
			for(TaskTypeCategory c : entity.getTaskTypeCategories()){
				LaborTypeTaskTypeCat laborTypeCat = new LaborTypeTaskTypeCat();
				
				TaskTypeCategory newCategory = new TaskTypeCategory();
				newCategory.setId(c.getId());
				newCategory.setName(c.getName());
				laborTypeCat.setTaskTypeCategory(newCategory);
				
				LaborType newlaborType = new LaborType();
				newlaborType.setId(entity.getId());
				laborTypeCat.setLaborType(newlaborType);
				
				externalRefID.append(UUID.randomUUID().toString());
				externalRefID.append("-");
				externalRefID.append(Calendar.getInstance().getTimeInMillis());
				laborTypeCat.setExternalRefID(externalRefID.toString());
				
				HandlerLookupEjb.getLaborTypeTaskTypeCatManager().persist(laborTypeCat);
				entity.getLaborTypeTaskTypeCategories().add(laborTypeCat);
				externalRefID.setLength(0);
			}
			
			synchronize(entity, enumDataSync, EnumActionTypeSync.CREATE);
		} catch (BasePersistenceException e) {
			logger.error("Error creating "+entity.getClass().getName() +" id:"+entity.getId(), e);
			context.setRollbackOnly();
			throw new SynchronizationException(e.getMessage(), e);
		}
		
		return entity;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#edit(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.enums.EnumDataSync)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void edit(LaborType entity, EnumDataSync enumDataSync) throws SynchronizationException {
		try{
			editCategories(entity);
			createTaskTypeCategory(entity.getTaskTypeCategories());
			entity = getManagerPersistence().update(entity);
			synchronize(entity, enumDataSync, EnumActionTypeSync.EDIT);
			
		} catch (BasePersistenceException e) {
			logger.error("Error updating "+entity.getClass().getName() +" id:"+entity.getId(), e);
			context.setRollbackOnly();
			throw new SynchronizationException(e.getMessage(), e);
		}
	}
	
	/**
	 * Mark as disable the relationships with categories that was deleted.
	 * Insert new relationships with categories that was included.
	 * 
	 * @throws BasePersistenceException 
	 */
	private void editCategories(LaborType entity) throws BasePersistenceException {
		IManagerLaborTypeTaskTypeCatRemote categoryManager = HandlerLookupEjb.getLaborTypeTaskTypeCatManager();
		List<LaborTypeTaskTypeCat> categoriesInDB = categoryManager.getByLaborType(entity);
		List<TaskTypeCategory> categoriesInView = entity.getTaskTypeCategories();
		entity.setLaborTypeTaskTypeCategories(new ArrayList<LaborTypeTaskTypeCat>());
		entity.setLaborTypeTaskTypeCategoriesDelete(new ArrayList<LaborTypeTaskTypeCat>());
		boolean exist;
		StringBuilder externalRefID = new StringBuilder();
		
		for(LaborTypeTaskTypeCat ltc : categoriesInDB){
			exist = false;
			for(TaskTypeCategory c : categoriesInView){
				if(ltc.getTaskTypeCategory().equals(c)){
					exist = true;
					break;
				}
			}
			
			if(!exist){
				categoryManager.markAsDisabled(ltc);
				entity.getLaborTypeTaskTypeCategoriesDelete().add(ltc);
			}
		}
	
		for(TaskTypeCategory c : categoriesInView){
			exist = false;
			for(LaborTypeTaskTypeCat ltc : categoriesInDB){
				if(c.equals(ltc.getTaskTypeCategory())){
					exist = true;
					break;
				}
			}
			
			if(!exist){
				LaborTypeTaskTypeCat laborTypeCat = new LaborTypeTaskTypeCat();
				
				TaskTypeCategory newCategory = new TaskTypeCategory();
				newCategory.setId(c.getId());
				newCategory.setName(c.getName());
				laborTypeCat.setTaskTypeCategory(newCategory);
				
				LaborType newlaborType = new LaborType();
				newlaborType.setId(entity.getId());
				laborTypeCat.setLaborType(newlaborType);
				
				externalRefID.append(UUID.randomUUID().toString());
				externalRefID.append("-");
				externalRefID.append(Calendar.getInstance().getTimeInMillis());
				laborTypeCat.setExternalRefID(externalRefID.toString());
				
				categoryManager.persist(laborTypeCat);
				entity.getLaborTypeTaskTypeCategories().add(laborTypeCat);
				externalRefID.setLength(0);
			}
		}
	}
	
	/**
	 * Create task type categories passed by list on Click if not exists
	 * 
	 * @param categories
	 * @throws SynchronizationException
	 */
	private void createTaskTypeCategory(List<TaskTypeCategory> categories) throws SynchronizationException{
		Map<String, Object> params = new HashMap<String, Object>();
		SyncTaskTypeCategoryBean ttcBean = new SyncTaskTypeCategoryBean();
		
		params.putAll(ttcBean.populateParamsGet(null));
		
		ServiceSync serviceSync = getServiceSync(EnumDataSync.SYNC_TASK_TYPE_CATEGORY);
		
		if(serviceSync == null){
			logger.error("Synchronization service not found id=" + EnumDataSync.SYNC_TASK_TYPE_CATEGORY.getId());
			throw new SynchronizationException("Synchronization service not found id=" + EnumDataSync.SYNC_TASK_TYPE_CATEGORY.getId());
		}
		
		ISyncService syncService = getImplServiceSync(serviceSync);
		List<ServiceParamSync> listServiceParamSync = getServiceParamSync(serviceSync.getId());
		
		if(listServiceParamSync != null)
			for(ServiceParamSync paramSync : listServiceParamSync)
				params.put(paramSync.getName(), paramSync.getValue());
		
		try {
			List<TaskTypeCategory> taskTypeCatList = new ArrayList<TaskTypeCategory>();
			List<SyncResponseDTO> listSyncResponse = syncService.getData(params);
			
			if(listSyncResponse != null)
				for(SyncResponseDTO syncResponse: listSyncResponse)
					taskTypeCatList.add(ttcBean.convertResponseGet(syncResponse));
			
			boolean existCategory;
			for(TaskTypeCategory category : categories){
				existCategory = false;
				for(TaskTypeCategory ttc : taskTypeCatList){
					if(category.equals(ttc)){
						existCategory = true;
						break;
					}
				}
				
				if(!existCategory){
					params.putAll(ttcBean.populateParamsCreate(category));
					SyncResponseDTO syncResponse = syncService.create(params);
					category = ttcBean.convertResponseCreate(category, syncResponse);
					HandlerLookupEjb.getTaskTypeCategoryManager().update(category);
				}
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
		} catch (BasePersistenceException e) {
			logger.error("Error updating task type category key, error unexpected ");
			throw new SynchronizationException(e.getMessage(), e);
		}
		
	}
	
}
