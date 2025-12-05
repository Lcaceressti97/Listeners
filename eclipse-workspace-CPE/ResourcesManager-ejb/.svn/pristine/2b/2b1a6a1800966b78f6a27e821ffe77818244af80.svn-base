package com.millicom.rm.ejb.sync;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.api.util.CollectionUtil;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.sync.ISyncDistrictRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "syncDistrictBean")
public class SyncDistrictBean extends Synchronizer<District> implements ISyncDistrictRemote {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(SyncDistrictBean.class);
	
	@Override
	public District convertResponseCreate(District entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	@Override
	public District convertResponseEdit(District entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	@Override
	public District convertResponseDelete(District entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	@Override
	public District convertResponseGet(SyncResponseDTO syncResponse) {
		District district = new District();
		String districtName = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_NAME));
		district.setKey(Long.parseLong(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY))));
		district.setName(districtName);
		district.setRevision(Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_REVISION))));
		Region region;	
		String regionName = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_REGION_PARENT_NAME));
		try {
			region = HandlerLookupEjb.getRegionManager().getRegionByName(regionName);
			if(region != null && region.getId() != null){
				district.setRegionParent(region);
			}
		} catch (BasePersistenceException e) {
			logger.error("Error getting the region by its key",e);
		} 
		
		District persistedDistrict;	
		Long districtKey = Long.parseLong(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY)));
		try {
			persistedDistrict = HandlerLookupEjb.getDistrictManager().getDistrictByName(districtName);
			if(persistedDistrict != null && persistedDistrict.getId() != null){
				district.setId(persistedDistrict.getId());
			}
		} catch (BasePersistenceException e) {
			logger.error("Error getting the district by its key",e);
		}	
		
		
		district.setTimeZone(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_TIMEZONE)));
		district.setSameSiteTimeRadius(Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_SAME_SITE_TIME_RADIUS))));
		district.setSameSiteDistanceRadius(Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_SAME_SITE_DISTANCE_RADIUS))));
		district.setLatitude(Double.parseDouble(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_LATITUDE))));
		district.setLongitude(Double.parseDouble(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_LONGITUDE))));
		district.setGisDataSource(Double.parseDouble(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_GIS_DATA_SOURCE))));
		district.setKey(districtKey);		
		return district;
	}

	@Override
	public IManagerPersistence<District> getManagerPersistence() {
		return HandlerLookupEjb.getDistrictManager();
	}
	
	/**
	 * 
	 * @return
	 */
	public IManagerPersistence<Region> getManagerRegionPersistence() {
		return HandlerLookupEjb.getRegionManager();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsCreate(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsCreate(District entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsEdit(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsEdit(District entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsDelete(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsDelete(District entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsSearch(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsGet(District entity) {
		Map<String, Object> params = new HashMap<String, Object>();
		
		if(entity != null && entity.getRegions() != null && !entity.getRegions().isEmpty()){
			List<String> regions = new ArrayList<String>();
			
			for(Region r : entity.getRegions())
				regions.add(r.getName());
			
			params.put(SyncParameterKey.REGIONS, regions);
		}
		
		return params;
	}
	
	@Override
	public void getData(EnumDataSync enumDataSync) throws SynchronizationException {
		String areaName;
		try {
			areaName = HandlerLookupEjb.getSystemParameterManager().getSystemParameterStringValue(
					EnumSystemParameterName.COUNTRY_NAME
			);
			Area area = HandlerLookupEjb.getAreaManager().getAreaByName(areaName);
			
			if (area != null) {
				District district = new District();
				district.setRegions(new ArrayList<Region>());
				CollectionUtil.addAllIfNotNull(district.getRegions(),
						HandlerLookupEjb.getRegionManager().getRegionByParentArea(area));
				super.getData(enumDataSync, district);
			} else {
				logger.error("Error on sync Disctrict: The Area '"+areaName+"' does not exist");
				throw new SynchronizationException("Error on sync Disctrict: The Area '"+areaName+"' does not exist");
			}
		} catch (BasePersistenceException e) {
			logger.error("Error getting data for parameter system in DistrictJob", e);
			throw new SynchronizationException("Error on sync Disctrict: "+e.getMessage(), e);
		}
	}
}
