package com.millicom.rm.ejb.sync;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import com.millicom.rm.api.dto.MaterialTypeSyncDTO;
import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.enums.EnumMeasure;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.SyncConnectionException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.ISyncService;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.entity.business.Material;
import com.millicom.rm.entity.sync.ServiceParamSync;
import com.millicom.rm.entity.sync.ServiceSync;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.sync.ISyncMaterialType;
import com.millicom.rm.sync.client.MaterialTypeService;

/**
 * @author jhernandezo
 *
 */
public class SyncMaterialType implements ISyncMaterialType {
	
	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(Synchronizer.class);
	
	@Override
	public void create(Material materialType) throws SynchronizationException {
		Map<String, Object> params = getServiceSyncParameters();
		
		ISyncService syncService = new MaterialTypeService();
		
		try {
			
			String name = materialType.getName();
			boolean showMeterStartFinish = EnumMeasure.UNITS != materialType.getMeasure() ? true : false;
			String categoryName = MessagesProperties.getProperty(materialType.getMaterialTypeCategory().getMaterialTypeCategory());
			EnumMeasure units = materialType.getMeasure();
			String description = materialType.getDescription();
			String code = materialType.getCode();
			String externalRefId = materialType.getExternalRefID();
			
			params.put(SyncParameterKey.MATERIAL_TYPE_CODE, code);
			params.put(SyncParameterKey.MATERIAL_TYPE_EXTERNAL_REF_ID, externalRefId);
			params.put(SyncParameterKey.MATERIAL_TYPE_NAME, name);
			params.put(SyncParameterKey.MATERIAL_TYPE_CATEGORY_NAME, categoryName);
			params.put(SyncParameterKey.MATERIAL_TYPE_UNITS, units);
			params.put(SyncParameterKey.MATERIAL_TYPE_SHOW_METER, showMeterStartFinish);
			params.put(SyncParameterKey.MATERIAL_TYPE_DESCRIPTION, description);
			
			SyncResponseDTO response = syncService.create(params);
			materialType.setKey(Long.valueOf(String.valueOf(response.getParams().get(SyncParameterKey.RESPONSE_KEY))));
				
		} catch (SyncActionException e) {
			logger.error("Error synchronization, error invoking la operation create:");
			throw new SynchronizationException(e.getMessage(), e);
		} catch (SyncConnectionException e) {
			logger.error("Error synchronization, error connecting to the service");
			throw new SynchronizationException(e.getMessage(), e);
		} catch (UnexpectedException e) {
			logger.error("Error synchronization, error unexpected ");
			throw new SynchronizationException(e.getMessage(), e);
		}
		
	}
	
	

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.sync.ISyncMaterialType#getData()
	 */
	@Override
	public Map<String, Long> getData() throws SynchronizationException {
		
		Map<String, Object> params = getServiceSyncParameters();
		ISyncService syncService = new MaterialTypeService();
		
		List<SyncResponseDTO> listSyncResponse = null;
		
		try {
			listSyncResponse = syncService.getData(params);
		} catch (SyncActionException e) {
			logger.error("Error synchronization, error invoking la operation get data:", e);
			throw new SynchronizationException(e.getMessage(), e);
		} catch (SyncConnectionException e) {
			logger.error("Error synchronization, error connecting to the service", e);
			throw new SynchronizationException(e.getMessage(), e);
		} catch (UnexpectedException e) {
			logger.error("Error synchronization, error unexpected ", e);
			throw new SynchronizationException(e.getMessage(), e);
		}
		
		
		Map<String, Long> nameKey = new HashMap<String, Long>();
		
		if(listSyncResponse != null){
			
			for(SyncResponseDTO syncResponse : listSyncResponse) {
				nameKey.put(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_NAME)), 
						Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY))));
			}
			

		}
		
		return nameKey;
	}



	@Override
	public void delete(List<Material> materialTypeList) throws SynchronizationException {

		Map<String, Object> params = getServiceSyncParameters();
		
		ISyncService syncService = new MaterialTypeService();
		
		try {
			Iterator<Material> i = materialTypeList.iterator();
			List<Long> keys = new ArrayList<Long>();
			
			while(i.hasNext())
				keys.add(i.next().getKey());
			
			params.put(SyncParameterKey.KEY, keys);
			
			syncService.delete(params);
		} catch (SyncActionException e) {
			logger.error("Error synchronization, error invoking la operation create:");
			throw new SynchronizationException(e.getMessage(), e);
		} catch (SyncConnectionException e) {
			logger.error("Error synchronization, error connecting to the service");
			throw new SynchronizationException(e.getMessage(), e);
		} catch (UnexpectedException e) {
			logger.error("Error synchronization, error unexpected ");
			throw new SynchronizationException(e.getMessage(), e);
		}
	
	}



	private Map<String, Object> getServiceSyncParameters()
			throws SynchronizationException {
		Map<String, Object> params = new HashMap<String, Object>();
		
		ServiceSync serviceSync = null;
		List<ServiceParamSync> listServiceParamSync = null;
		
		try {
			serviceSync = HandlerLookupEjb.getServiceSyncManager().findById(EnumDataSync.SYNC_MATERIAL_TYPE.getId());
			listServiceParamSync = HandlerLookupEjb.getServiceParamSyncManager().getListServiceParamsSync(EnumDataSync.SYNC_MATERIAL_TYPE.getId());
		} catch (BasePersistenceException e) {
			logger.error("Error getting synchronization service data", e);
			throw new SynchronizationException("Error getting synchronization service data");
		}
		
		if(serviceSync == null){
			logger.error("Synchronization service not found id=" + EnumDataSync.SYNC_MATERIAL_TYPE.getId());
			throw new SynchronizationException("Synchronization service not found id=" + EnumDataSync.SYNC_MATERIAL_TYPE.getId());
		}
		
		if(listServiceParamSync != null) {
			for(ServiceParamSync paramSync : listServiceParamSync) {
				params.put(paramSync.getName(), paramSync.getValue());							
			}
		}
		return params;
	}

	@Override
	public void update(List<Material> materialTypeList) throws SynchronizationException {

		Map<String, Object> params = getServiceSyncParameters();
		
		ISyncService syncService = new MaterialTypeService();
		
		try {	
			List<MaterialTypeSyncDTO> listMtsdto = new ArrayList<MaterialTypeSyncDTO>();
			
			for (Material materialList : materialTypeList) {
				MaterialTypeSyncDTO mtsdto = new MaterialTypeSyncDTO();
				
				String categoryName = MessagesProperties.getProperty(materialList.getMaterialTypeCategory().getMaterialTypeCategory());
				boolean showMeterStartFinish = EnumMeasure.UNITS != materialList.getMeasure() ? true : false;
				
				mtsdto.setId(materialList.getId());
				mtsdto.setKey(materialList.getKey());
				mtsdto.setCode(materialList.getCode());
				mtsdto.setName(materialList.getName());
				mtsdto.setDescription(materialList.getDescription());
				mtsdto.setType(materialList.getType());
				mtsdto.setMeasure(materialList.getMeasure());
				mtsdto.setStatus(materialList.getStatus());
				mtsdto.setVersion(materialList.getVersion());
				mtsdto.setMaterialTypeCategory(categoryName);
				mtsdto.setShowMeterStartFinish(showMeterStartFinish);
				mtsdto.setExternalRefId(materialList.getExternalRefID());
				
				listMtsdto.add(mtsdto);
			}
			
			params.put(SyncParameterKey.MATERIAL_LIST, listMtsdto);
			syncService.edit(params);
			
		} catch (SyncActionException e) {
			logger.error("Error synchronization, error invoking la operation create:");
			throw new SynchronizationException(e.getMessage(), e);
		} catch (SyncConnectionException e) {
			logger.error("Error synchronization, error connecting to the service");
			throw new SynchronizationException(e.getMessage(), e);
		} catch (UnexpectedException e) {
			logger.error("Error synchronization, error unexpected ");
			throw new SynchronizationException(e.getMessage(), e);
		}
		
	}
	
}
