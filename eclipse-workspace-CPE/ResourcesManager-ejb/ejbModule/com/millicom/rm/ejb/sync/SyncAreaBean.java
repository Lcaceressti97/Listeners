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
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.sync.ISyncAreaRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "syncAreaBean")
public class SyncAreaBean extends Synchronizer<Area> implements ISyncAreaRemote{
	
	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(SyncAreaBean.class);

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseCreate(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Area convertResponseCreate(Area entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseEdit(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Area convertResponseEdit(Area entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseDelete(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Area convertResponseDelete(Area entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseGet(com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Area convertResponseGet(SyncResponseDTO syncResponse) {
		Area area = new Area();
		String areaName = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_NAME));
		Long keyArea = Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY)));
		try {
			Area persistedArea = HandlerLookupEjb.getAreaManager().getAreaByName(areaName);
			if(persistedArea != null && persistedArea.getId() != null){
				area.setId(persistedArea.getId());
			}
		} catch (BasePersistenceException e) {
			logger.error("Error getting the area by its key",e);
		}
		area.setKey(keyArea);
		area.setName(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_NAME)));
		area.setRevision(Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_REVISION))));		
		
		return area;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#getManagerPersistence()
	 */
	@Override
	public IManagerPersistence<Area> getManagerPersistence() {
		return HandlerLookupEjb.getAreaManager();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsCreate(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsCreate(Area entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsEdit(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsEdit(Area entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsDelete(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsDelete(Area entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsGet(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsGet(Area entity) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.DICTIONARY_TYPE, "Area");
		
		if(entity != null && !StringUtils.isEmpty(entity.getName()))
			parameters.put(SyncParameterKey.AREA_NAME, entity.getName());
		
		return parameters;
	}

	@Override
	public void getData(EnumDataSync enumDataSync) throws SynchronizationException {
		Area area = new Area();

		try {
			String name = HandlerLookupEjb.getSystemParameterManager()
					.getSystemParameterStringValue(EnumSystemParameterName.COUNTRY_NAME);
			area.setName(name);

			if (!StringUtils.isEmpty(name)) {
				super.getData(enumDataSync, area);
			} else {
				logger.error("Debe configurar el parámetro del sistema COUNTRY_NAME");
				throw new SynchronizationException("Error on sync Disctrict: The COUNTRY_NAME '"+name+"' does not exist");
			}
			
			Area area2 = HandlerLookupEjb.getAreaManager().getAreaByName(name);
			
			if(area2 == null){
				logger.error("Error on sync Area: The Area '"+name+"' does not exist");
				throw new SynchronizationException("Error on sync Area: The Area '"+name+"' does not exist in Click");
			}
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting data for parameter system in AreaJob", e);
			throw new SynchronizationException("Error on sync Area: "+e.getMessage(), e);
		}

	}
}
