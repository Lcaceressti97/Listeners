package com.millicom.rm.ejb.sync;

import java.util.HashMap;
import java.util.Map;

import javax.ejb.Stateless;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.entity.business.Skill;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.sync.ISyncSkillRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "syncSkillBean")
public class SyncSkillBean extends Synchronizer<Skill> implements ISyncSkillRemote {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(SyncSkillBean.class);
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseCreate(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Skill convertResponseCreate(Skill entity, SyncResponseDTO syncResponse) {
		entity.setKey(Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY))));
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseEdit(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Skill convertResponseEdit(Skill entity, SyncResponseDTO syncResponse) {		
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseDelete(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Skill convertResponseDelete(Skill entity, SyncResponseDTO syncResponse) {		
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseGet(com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Skill convertResponseGet(SyncResponseDTO syncResponse) {
		Skill skill = new Skill();
		
		String skillName = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_NAME));
		
		Skill skillPersisted = null;
		try {
			skillPersisted = HandlerLookupEjb.getSkillManager().getSkillsByName(skillName);
		} catch (BasePersistenceException e) {
			logger.error("Error getting the skill",e);
		} catch (Exception e) {
			logger.error("Error getting the skill",e);
		}
		
		if(skillPersisted != null){
			skill.setId(skillPersisted.getId());
		}
		
		skill.setKey(Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY))));
		skill.setName(skillName);
		skill.setRevision(Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_REVISION))));
		
		return skill;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#getManagerPersistence()
	 */
	@Override
	public IManagerPersistence<Skill> getManagerPersistence() {
		return HandlerLookupEjb.getSkillManager();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsCreate(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsCreate(Skill entity) {
		Map<String , Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.SKILL_NAME, entity.getName());
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsEdit(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsEdit(Skill entity) {
		Map<String , Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.SKILL_NAME, entity.getName());
		parameters.put(SyncParameterKey.KEY, entity.getKey());
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsDelete(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsDelete(Skill entity) {
		Map<String , Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.SKILL_NAME, entity.getName());
		parameters.put(SyncParameterKey.KEY, entity.getKey());
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsSearch(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsGet(Skill entity) {		
		Map<String, Object> parameters = new HashMap<String, Object>();		
		return parameters;
	}
	
	/**
	 * 
	 * @return
	 */
	public IManagerPersistence<Skill> getManagerSkillPersistence() {
		return HandlerLookupEjb.getSkillManager();
	}
}
