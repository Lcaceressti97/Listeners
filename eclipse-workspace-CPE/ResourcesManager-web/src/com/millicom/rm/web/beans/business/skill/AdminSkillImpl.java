package com.millicom.rm.web.beans.business.skill;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumFileConfiguration;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.ISynchronizer;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.RequiredFieldEntity;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.business.Skill;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.mappedclass.SkillMappedClass;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.sync.SynchronizerFactory;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorDelete;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorImport;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.common.BehaviorSync;

/**
 * 
 * @author stefanini
 *
 */
public class AdminSkillImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete, BehaviorEdit,
		BehaviorSave, BehaviorSync, BehaviorImport, Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The skill
	 */
	private Skill skill;

	/**
	 * The skillList
	 */
	private SkillList skillList;
	
	/**
	 * 
	 */
	private List<Skill> skillListEdit;

	/**
	 * The listValidations attribute
	 */
	private List<DetailError> listValidations;

	/**
	 * The ID_INPUT_NAME
	 */
	private static final String ID_FIELD_NAME = "formAdminSkills:tableAdminSkills:%:outputName";

	/**
	 * The logger attribute
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(AdminSkillImpl.class);

	/**
	 * The listRequiredFields attribute
	 */
	private List<DetailValidationRequiredField> listRequiredFields = Arrays.asList(new DetailValidationRequiredField(
			ID_FIELD_NAME, "name"));

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		skill = new Skill();
		skill.setStatus(EnumStatus.ACTIVE);
		skillList = new SkillList();
		skillList.populateQueryParams(skill);
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		skillList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		skill = (Skill) skillList.getObjNewRow().clone();
		skill.setStatus(EnumStatus.ACTIVE);
		skillList = new SkillList();
		skillList.populateQueryParams(skill);
		return !skillList.isEmptyResultList();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();

		List<Skill> selectedSkillList = skillList.getSelectedRows();

		ResultMessage resultMessage = new ResultMessage();

		if (selectedSkillList == null || selectedSkillList.isEmpty()) {
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}

		for (Skill selected : selectedSkillList) {

			String skillName = selected.getName();

			if (EnumStatus.INACTIVE.equals(selected.getStatus())) {
				resultMessage.addResultMessage(KeyMessages.ERROR_SKILL_INACTIVE, skillName);
			}

			try {
				getSynchronizer().delete(selected, EnumDataSync.SYNC_SKILL);
			} catch (EntityWithRelationshipException e) {
				logger.debug("The skill can not be deleted, it has related information ", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_SKILL_INFO_ASSOCIATED, skillName);
			}

			resultMessage.addResultMessage(KeyMessages.INFO_SKILL_SUCCESS_DELETE, skillName);
		}

		init();
		
		return resultMessage;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#edit()
	 */
	@Override
	public ResultMessage edit() throws BaseException {

		if (listValidations.isEmpty()) {

			// Se comprueba que se hallan modificado algún registro
			if (!skillListEdit.isEmpty()) {
				Integer modified = Integer.valueOf(skillListEdit.size());
				
				getSynchronizer().edit(skillListEdit, EnumDataSync.SYNC_SKILL);
				
				init();
				return new ResultMessage(KeyMessages.INFO_SKILL_SUCCESS_UPDATE, new Object[] { modified });
			}
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#validateEdit()
	 */
	@Override
	public void validateEdit() throws ValidationException {
		
		listValidations = new ArrayList<DetailError>();
		
		// Se obtiene la lista de registros modificados
		Collection<Skill> modifiedRecords = skillList.getModifiedRecords();

		// Se comprueba que se las actividades no esten vacias
		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {

			skillListEdit = new ArrayList<Skill>(modifiedRecords);

			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();

			// se obtienen los registros modificados para validar campos
			// requeridos
			for (Skill skill : skillListEdit) {
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(skill);
				cre.setRequiredFieldsNameList(listRequiredFields);
				requiredFields.add(cre);
			}

			// se validan los campos requeridos de los registros modificados
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			for (Skill skillValidation : skillListEdit) {
				Boolean existName = Boolean.FALSE;

				try {
					existName = HandlerLookupEjb.getSkillManager().existName(skillValidation);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action edit", e);
					throw new ValidationException("Error validating action edit");
				}

				if (existName) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_CLOSE_REASON_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(skillValidation, ID_FIELD_NAME));
					listValidations.add(de);
				}
			}

		} else {
			skillListEdit = new ArrayList<Skill>();
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#save()
	 */
	@Override
	public ResultMessage save() throws BaseException {
		skill = skillList.getNewRecord();
		if (skill != null && listValidations.isEmpty()) {
			skill.setStatus(EnumStatus.ACTIVE);
			skill.setKey(null);
			skill.setRevision(null);
			
			getSynchronizer().create(skill, EnumDataSync.SYNC_SKILL);
			
			String name = skill.getName();
			init();
			return new ResultMessage(KeyMessages.INFO_SKILL_SUCCESS_PERSIST, name);
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#validateSave()
	 */
	@Override
	public void validateSave() throws ValidationException {
		// se obtiene el registro nuevo
		listValidations = new ArrayList<DetailError>();
		
		skill = skillList.getNewRecord();

		if (skill != null) {

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(skill,
					listRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			if (!RMUtil.getInstance().isValidAlphanumeric(skill.getName())) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.INFO_SKILL_SUCCESS_PERSIST);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(skill, ID_FIELD_NAME));
				listValidations.add(de);
			} else {

				Boolean existName = Boolean.FALSE;

				try {
					existName = HandlerLookupEjb.getSkillManager().existName(skill);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action save", e);
					throw new ValidationException("Error validating action save");
				}

				if (existName) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_SKILL_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(skill, ID_FIELD_NAME));
					listValidations.add(de);
				}
			}
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSave#preConfirmationSave()
	 */
	@Override
	public String preConfirmationSave() {
		skill = skillList.getNewRecord();
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(skill != null){		
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_SKILL, skill.getName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}
		
		return messageConfirmation.toString();
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {		
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(skillListEdit != null && !skillListEdit.isEmpty()){
			
			for(Skill skill : skillListEdit){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_SKILL, skill.getName());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		
		return messageConfirmation.toString();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#preConfirmationDelete()
	 */
	@Override
	public String preConfirmationDelete() {
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		List<Skill> listSelectedSkill = skillList.getSelectedRows();
		
		if(listSelectedSkill != null && !listSelectedSkill.isEmpty()){
			
			for(Skill skill : listSelectedSkill){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_SKILL, skill.getName());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		
		return messageConfirmation.toString();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSync#sync()
	 */
	@Override
	public void synchronize() throws SynchronizationException {
		getSynchronizer().getData(EnumDataSync.SYNC_SKILL);		
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSync#getSynchronizer()
	 */
	@Override
	@SuppressWarnings("unchecked")
	public ISynchronizer<Skill> getSynchronizer() {
		return (ISynchronizer<Skill>) SynchronizerFactory
				.getInstance().getSynchronizer(EnumDataSync.SYNC_SKILL);	
	}

	/**
	 * @return the skill
	 */
	public Skill getSkill() {
		return skill;
	}

	/**
	 * @param skill
	 *            the skill to set
	 */
	public void setSkill(Skill skill) {
		this.skill = skill;
	}

	/**
	 * @return the skillList
	 */
	public SkillList getSkillList() {
		return skillList;
	}

	/**
	 * @param skillList
	 *            the skillList to set
	 */
	public void setSkillList(SkillList skillList) {
		this.skillList = skillList;
	}

	/**
	 * @return the listValidations
	 */
	public List<DetailError> getListValidations() {
		return listValidations;
	}

	/**
	 * @param listValidations
	 *            the listValidations to set
	 */
	public void setListValidations(List<DetailError> listValidations) {
		this.listValidations = listValidations;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init();		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorImport#importFile(java.util.List)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void importFile(List<? extends MappedFileClassBase> loadedData) throws BaseException {
		
		List<SkillMappedClass> loadedDataSkill = (List<SkillMappedClass>) loadedData;
		
		for(SkillMappedClass skillMapped : loadedDataSkill){
			Skill skill = new Skill();
			skill.setName(skillMapped.getName());
			skill.setStatus(EnumStatus.ACTIVE);
			skill.setKey(null);
			skill.setRevision(null);
			
			getSynchronizer().create(skill, EnumDataSync.SYNC_SKILL);
		}		
		
		init();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorImport#validateImport(java.util.List)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void validateImport(List<? extends MappedFileClassBase> loadedData) throws ValidationException {
		
		List<SkillMappedClass> loadedDataSkill = (List<SkillMappedClass>) loadedData;
		
		for(SkillMappedClass skillMapped : loadedDataSkill){
		
			Boolean existSkill = Boolean.FALSE;
			
			try {
				Skill skill = new Skill(skillMapped.getName());
				existSkill = HandlerLookupEjb.getSkillManager().existName(skill);
				
				if (existSkill) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_FILE_SKILL_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(skillMapped.getRowNumber(), skillMapped.getName());
					listValidations.add(de);
				}
				
			} catch (BasePersistenceException e) {
				logger.error("Error query skill", e);
				
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_QUERY_SKILL);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(skillMapped.getRowNumber(), skillMapped.getName());
				listValidations.add(de);
			}
		}
		
		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}
	}

	@Override
	public String getFileConfiguration() {
		return EnumFileConfiguration.SKILL_FILE_CONFIG.getNameFileConfig();
	}
}
