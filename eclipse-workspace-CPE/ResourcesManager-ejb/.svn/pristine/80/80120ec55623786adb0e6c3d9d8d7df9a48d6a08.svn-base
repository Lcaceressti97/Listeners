package com.millicom.rm.ejb.sync;

import java.util.HashMap;
import java.util.Map;

import javax.ejb.Stateless;

import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.sync.ISyncRegionRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "syncRegionBean")
public class SyncRegionBean extends Synchronizer<Region> implements ISyncRegionRemote{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(SyncRegionBean.class);
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseCreate(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Region convertResponseCreate(Region entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseEdit(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Region convertResponseEdit(Region entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseDelete(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Region convertResponseDelete(Region entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseGet(com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Region convertResponseGet(SyncResponseDTO syncResponse) {
		Region region = new Region();
		String regionName = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_NAME));
		region.setName(regionName);
		region.setRevision(Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_REVISION))));
		Area area;
		String areaName = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_AREA_NAME));
		try {
			area = HandlerLookupEjb.getAreaManager().getAreaByName(areaName);
			if(area!= null && area.getId() != null){
				region.setAreaParent(area);
			}			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the area by its key",e);
		}
		
		Long regionKey = Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY)));
		Region persistedRegion;
		try {
			persistedRegion = HandlerLookupEjb.getRegionManager().getRegionByName(regionName);
			if(persistedRegion != null && persistedRegion.getId() != null){
				region.setId(persistedRegion.getId());
			}			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the region by its key",e);
		}
		
		region.setKey(regionKey);
				
	
		return region;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#getManagerPersistence()
	 */
	@Override
	public IManagerPersistence<Region> getManagerPersistence() {
		return HandlerLookupEjb.getRegionManager();
	}
	
	/**
	 * 
	 * @return
	 */
	public IManagerPersistence<Area> getManagerAreaPersistence() {
		return HandlerLookupEjb.getAreaManager();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsCreate(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsCreate(Region entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsEdit(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsEdit(Region entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsDelete(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsDelete(Region entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsSearch(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsGet(Region entity) {
		Map<String, Object> params = new HashMap<String, Object>();
		
		if(entity != null && entity.getAreaParent() != null
				&& !StringUtils.isEmpty(entity.getAreaParent().getName()))
			params.put(SyncParameterKey.AREA_NAME, entity.getAreaParent().getName());
		
		return params;
	}
	
	@Override
	public void getData(EnumDataSync enumDataSync) throws SynchronizationException {
		
		try {
			String areaName = HandlerLookupEjb.getSystemParameterManager().getSystemParameterStringValue(
					EnumSystemParameterName.COUNTRY_NAME
			);
			Area area = HandlerLookupEjb.getAreaManager().getAreaByName(areaName);
			
			if(area != null){
				Region region = new Region();
				region.setAreaParent(area);
				
				super.getData(enumDataSync, region);
			} else {
				logger.error("Error on sync Region: The Area '"+areaName+"' does not exist");
				throw new SynchronizationException("Error on sync Region: The Area '"+areaName+"' does not exist");
			}
		} catch (BasePersistenceException e) {
			logger.error("Error getting data for parameter system in RegionJob", e);
			throw new SynchronizationException("Error on sync Region: "+e.getMessage(), e);
		}
	}
}
