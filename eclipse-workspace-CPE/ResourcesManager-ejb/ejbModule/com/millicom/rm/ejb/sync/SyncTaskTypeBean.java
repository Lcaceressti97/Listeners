package com.millicom.rm.ejb.sync;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.ejb.EJBContext;
import javax.ejb.Stateless;

import org.apache.commons.lang.math.NumberUtils;

import com.millicom.rm.api.dto.SkillDTO;
import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.dto.TaskTypeDTO;
import com.millicom.rm.api.enums.EnumActionTypeSync;
import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.entity.business.Skill;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.sync.ISyncTaskTypeRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "syncTaskTypeBean")
public class SyncTaskTypeBean extends Synchronizer<TaskType> implements ISyncTaskTypeRemote{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(SyncTaskTypeBean.class);
	
	@Resource
	private EJBContext context;
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseCreate(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public TaskType convertResponseCreate(TaskType entity, SyncResponseDTO syncResponse) {
		entity.setKey(Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY))));
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseEdit(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public TaskType convertResponseEdit(TaskType entity, SyncResponseDTO syncResponse) {		
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseDelete(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public TaskType convertResponseDelete(TaskType entity, SyncResponseDTO syncResponse) {		
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseGet(com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public TaskType convertResponseGet(SyncResponseDTO syncResponse) {
		TaskType type = new TaskType();
		String taskTypeName = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_NAME));
		
		TaskType typePersisted = null;
		try {
		
			typePersisted = HandlerLookupEjb.getTaskTypeManager().getTaskTypeByName(taskTypeName);
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the task type",e);
		} catch (Exception e) {
			logger.error("Error getting the task type",e);
		}
		
		type.setKey(Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY))));
		type.setName(taskTypeName);
		type.setRevision(Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_REVISION))));
		type.setDuration(Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.DURATION))));
		type.setPriority(Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.PRIORITY))));
		
		
		
		
		if(typePersisted != null){
			type.setStatus(typePersisted.getStatus());
			type.setId(typePersisted.getId());
			
			Integer duration = typePersisted.getDuration();
						
			if(duration != null){
				type.setDuration(duration);				
			}
			
			final Integer priority = typePersisted.getPriority();
			
			if(priority != null){				
				type.setPriority(priority);
			}
			
			if(typePersisted.getSkills() == null || typePersisted.getSkills().isEmpty()){
				
				List<SkillDTO> skillsDTO = (List<SkillDTO>) syncResponse.getParams().get(SyncParameterKey.TASK_TYPE_SKILLS);
				
				if(skillsDTO != null && !skillsDTO.isEmpty()){			
					List<Skill> skills = new ArrayList<Skill>();
					for(SkillDTO dto: skillsDTO){
						
						try {
							Skill sk = HandlerLookupEjb.getSkillManager().getSkillsByName(dto.getName());
							if(sk == null){
								throw new BasePersistenceException("Error getting the skill with key "+dto.getName());
							}else{
								skills.add(sk);
							}					
						} catch (BasePersistenceException e) {
							logger.error("Error getting the skill with key "+dto.getName(),e);
						} catch (Exception e) {
							logger.error("Error getting the skill with key "+dto.getName(),e);
						}
					}
					type.setSkills(skills);
				}
				
			}
			
		}
		
		TaskTypeCategory category = new TaskTypeCategory();
		Long taskTypeCategoryKey = Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_TASK_TYPE_CATEGORY)));
		
		String taskTypeCategoryName = String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_TASK_TYPE_CATEGORY_NAME));
		
		if(taskTypeCategoryKey != null && taskTypeCategoryKey.longValue() != NumberUtils.LONG_MINUS_ONE.longValue()){
			try {
				
				category = HandlerLookupEjb.getTaskTypeCategoryManager().getTaskTypeCategoryByName(taskTypeCategoryName);
				
			} catch (BasePersistenceException e) {
				logger.error("Error getting the category of the task type",e);
			} catch (Exception e) {
				logger.error("Error getting the category of the task type",e);
			}
		}
		

		
		type.setTaskTypeCategory(category);
				
		return type;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#getManagerPersistence()
	 */
	@Override
	public IManagerPersistence<TaskType> getManagerPersistence() {
		return HandlerLookupEjb.getTaskTypeManager();
	}
	
	/**
	 * 
	 * @return
	 */
	public IManagerPersistence<TaskTypeCategory> getManagerTaskTypeCategoryPersistence() {
		return HandlerLookupEjb.getTaskTypeCategoryManager();
	}
	
	/**
	 * 
	 * @return
	 */
	public IManagerPersistence<TaskType> getManagerTaskTypePersistence() {
		return HandlerLookupEjb.getTaskTypeManager();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsCreate(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsCreate(TaskType entity) {
		Map<String,Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.TASK_TYPE_NAME, entity.getName());
		parameters.put(SyncParameterKey.TASK_TYPE_CATEGORY_KEY, entity.getTaskTypeCategory().getKey());
		parameters.put(SyncParameterKey.TASK_TYPE_CATEGORY_NAME, entity.getTaskTypeCategory().getName());
		parameters.put(SyncParameterKey.DURATION, entity.getDuration());
		parameters.put(SyncParameterKey.PRIORITY, entity.getPriority());
		
		TaskTypeDTO taskTypeDTO = null;
		if(entity.getSkills() != null){		
			taskTypeDTO = new TaskTypeDTO();
			taskTypeDTO.setSkills(new ArrayList<SkillDTO>());
			for(Skill skill : entity.getSkills()){
				SkillDTO dto = new SkillDTO();
				dto.setKey(String.valueOf(skill.getKey()));
				dto.setName(skill.getName());
				taskTypeDTO.getSkills().add(dto);
			}				
		}
		parameters.put(SyncParameterKey.TASK_TYPE_SKILLS, taskTypeDTO);
		
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsEdit(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsEdit(TaskType entity) {
		Map<String,Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.KEY, entity.getKey());
		parameters.put(SyncParameterKey.TASK_TYPE_NAME, entity.getName());
		parameters.put(SyncParameterKey.TASK_TYPE_CATEGORY_KEY, entity.getTaskTypeCategory().getKey());
		parameters.put(SyncParameterKey.TASK_TYPE_CATEGORY_NAME, entity.getTaskTypeCategory().getName());
		parameters.put(SyncParameterKey.DURATION, entity.getDuration());
		parameters.put(SyncParameterKey.PRIORITY, entity.getPriority());
		
		TaskTypeDTO taskTypeDTO = null;
		if(entity.getSkills() != null){		
			taskTypeDTO = new TaskTypeDTO();
			taskTypeDTO.setSkills(new ArrayList<SkillDTO>());
			for(Skill skill : entity.getSkills()){
				SkillDTO dto = new SkillDTO();
				dto.setKey(String.valueOf(skill.getKey()));
				dto.setName(skill.getName());
				taskTypeDTO.getSkills().add(dto);
			}				
		}
		parameters.put(SyncParameterKey.TASK_TYPE_SKILLS, taskTypeDTO);
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsDelete(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsDelete(TaskType entity) {
		Map<String,Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.KEY, entity.getKey());	
		parameters.put(SyncParameterKey.TASK_TYPE_NAME, entity.getName());	
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsSearch(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsGet(TaskType entity) {		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.DICTIONARY_TYPE, "TaskType");
		return parameters;
	}
	
	@Override
	public void edit(TaskType entity, EnumDataSync enumDataSync) throws SynchronizationException {
		try{
			TaskType actualEntity = getManagerPersistence().findById(entity.getId());
			entity = getManagerPersistence().update(entity);
			
			// Mantis 5705: Validate changes on tasktype before synchronize.
			if(!entity.getName().equals(actualEntity.getName())
					|| !entity.getTaskTypeCategory().getName().equals(actualEntity.getTaskTypeCategory().getName()))
				synchronize(entity, enumDataSync, EnumActionTypeSync.EDIT);
			
		} catch (BasePersistenceException e) {
			logger.error("Error updating "+entity.getClass().getName() +" id:"+entity.getId(), e);
			context.setRollbackOnly();
			throw new SynchronizationException(e.getMessage(), e);
		}
	}
}
