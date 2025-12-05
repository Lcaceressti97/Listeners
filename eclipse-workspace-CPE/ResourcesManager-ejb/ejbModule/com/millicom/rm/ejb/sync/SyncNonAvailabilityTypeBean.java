package com.millicom.rm.ejb.sync;

import java.util.HashMap;
import java.util.Map;

import javax.ejb.Stateless;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.entity.business.NonAvailabilityType;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.sync.ISyncNonAvailabilityTypeRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "syncNonAvailabilityTypeBean")
public class SyncNonAvailabilityTypeBean extends Synchronizer<NonAvailabilityType> implements ISyncNonAvailabilityTypeRemote {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(SyncNonAvailabilityTypeBean.class);
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseCreate(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public NonAvailabilityType convertResponseCreate(NonAvailabilityType entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseEdit(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public NonAvailabilityType convertResponseEdit(NonAvailabilityType entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseDelete(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public NonAvailabilityType convertResponseDelete(NonAvailabilityType entity, SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseGet(com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public NonAvailabilityType convertResponseGet(SyncResponseDTO syncResponse) {
		NonAvailabilityType type = new NonAvailabilityType();
		String name = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_NAME));
		Long nonAvailabilityKey = Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY)));
		type.setKey(nonAvailabilityKey);
		type.setName(name);
		type.setRevision(Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_REVISION))));
		type.setModifiable(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_MODIFIABLE)));		
		
		NonAvailabilityType persistedNonAvailabilityType;
		try {
			persistedNonAvailabilityType = HandlerLookupEjb.getNonAvailabilityTypeManager().getNonAvailabiltyTypeByName(name);
			if(persistedNonAvailabilityType != null && persistedNonAvailabilityType.getId() != null){
				type.setId(persistedNonAvailabilityType.getId());
			}
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the non availabilty type by its key", e);
		}
		return type;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#getManagerPersistence()
	 */
	@Override
	public IManagerPersistence<NonAvailabilityType> getManagerPersistence() {
		return HandlerLookupEjb.getNonAvailabilityTypeManager();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsCreate(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsCreate(NonAvailabilityType entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsEdit(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsEdit(NonAvailabilityType entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsDelete(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsDelete(NonAvailabilityType entity) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsSearch(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsGet(NonAvailabilityType entity) {
		return new HashMap<String, Object>();
	}
}
