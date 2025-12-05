package com.millicom.rm.ejb.sync;

import java.util.HashMap;
import java.util.Map;

import javax.ejb.Stateless;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.entity.business.EngineerType;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.manager.business.IManagerEngineerTypeRemote;
import com.millicom.rm.interfaces.sync.ISyncEngineerTypeRemote;

/**
 * @author jhernandezo
 *
 */
@Stateless(mappedName = "syncEngineerTypeBean")
public class SyncEngineerTypeBean extends Synchronizer<EngineerType> implements ISyncEngineerTypeRemote {
	
	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(SyncEngineerTypeBean.class);

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseCreate(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public EngineerType convertResponseCreate(EngineerType entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseEdit(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public EngineerType convertResponseEdit(EngineerType entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseDelete(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public EngineerType convertResponseDelete(EngineerType entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseGet(com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public EngineerType convertResponseGet(SyncResponseDTO syncResponse) {
		EngineerType engineerType = new EngineerType();
		String name = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_NAME));
		Long key = Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY)));
		Integer revision = Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_REVISION)));
		
		try {
			EngineerType persistedEngineerType = ((IManagerEngineerTypeRemote) getManagerPersistence()).getTypeByName(name);
			
			if(persistedEngineerType != null && persistedEngineerType.getId() != null){
				engineerType.setId(persistedEngineerType.getId());
			}
		} catch (BasePersistenceException e) {
			logger.error("Error getting the enngineer type by its name", e);
		}
		
		engineerType.setKey(key);
		engineerType.setName(name);
		engineerType.setRevision(revision);		
		
		return engineerType;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#getManagerPersistence()
	 */
	@Override
	public IManagerPersistence<EngineerType> getManagerPersistence() {
		return HandlerLookupEjb.getEngineerTypeManager();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsCreate(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsCreate(EngineerType entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsEdit(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsEdit(EngineerType entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsDelete(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsDelete(EngineerType entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsGet(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsGet(EngineerType entity) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.DICTIONARY_TYPE, "EngineerType");
		
		return parameters;
	}
	
}
