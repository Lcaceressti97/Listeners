package com.millicom.rm.ejb.sync;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.enums.MaterialTypeCategory;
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
import com.millicom.rm.entity.sync.ServiceParamSync;
import com.millicom.rm.entity.sync.ServiceSync;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.sync.ISyncMaterialTypeCategory;
import com.millicom.rm.sync.client.MaterialTypeCategoryService;

/**
 * @author jhernandezo
 *
 */
public class SyncMaterialTypeCategory implements ISyncMaterialTypeCategory {
	
	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(Synchronizer.class);
	
	@Override
	public void create(MaterialTypeCategory materialTypeCategory) throws BasePersistenceException, SynchronizationException {
		Map<String, Object> params = new HashMap<String, Object>();
		SyncTaskTypeCategoryBean ttcBean = new SyncTaskTypeCategoryBean();
		
		params.putAll(ttcBean.populateParamsGet(null));
		
		ServiceSync serviceSync = null;
		List<ServiceParamSync> listServiceParamSync = null;
		
		try {
			serviceSync = HandlerLookupEjb.getServiceSyncManager().findById(EnumDataSync.SYNC_MATERIAL_TYPE_CATEGORY.getId());
			listServiceParamSync = HandlerLookupEjb.getServiceParamSyncManager().getListServiceParamsSync(EnumDataSync.SYNC_MATERIAL_TYPE_CATEGORY.getId());
		} catch (BasePersistenceException e) {
			logger.error("Error getting synchronization service data", e);
			throw e;
		}
		
		if(serviceSync == null){
			logger.error("Synchronization service not found id=" + EnumDataSync.SYNC_MATERIAL_TYPE_CATEGORY.getId());
			throw new SynchronizationException("Synchronization service not found id=" + EnumDataSync.SYNC_MATERIAL_TYPE_CATEGORY.getId());
		}
		
		if(listServiceParamSync != null)
			for(ServiceParamSync paramSync : listServiceParamSync)
				params.put(paramSync.getName(), paramSync.getValue());
		
		ISyncService syncService = new MaterialTypeCategoryService();
		
		try {
			List<SyncResponseDTO> listSyncResponse = syncService.getData(params);
			String categoryName = MessagesProperties.getProperty(materialTypeCategory.getMaterialTypeCategory());
			
			boolean exist = false;
			
			if(listSyncResponse != null) {
				for(SyncResponseDTO syncResponse : listSyncResponse) {
					if(categoryName.equals(syncResponse.getParams().get(SyncParameterKey.RESPONSE_NAME))){						
						exist = true;
						break;
					}					
				}
			}
			
			if(!exist){
				params.put(SyncParameterKey.MATERIAL_TYPE_CATEGORY_NAME, categoryName);
				syncService.create(params);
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
		} 
		
	}
	
}
