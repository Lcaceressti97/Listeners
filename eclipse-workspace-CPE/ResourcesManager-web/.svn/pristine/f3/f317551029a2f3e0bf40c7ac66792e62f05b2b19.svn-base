package com.millicom.rm.web.beans.audit.config;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.RequiredFieldEntity;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.audit.ClassConfigAudit;
import com.millicom.rm.entity.audit.ConfigurationAudit;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorDelete;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

/**
 * @author gquinones
 *
 */

public class AdminConfigAuditImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete, BehaviorEdit, BehaviorSave, Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(AdminConfigAuditImpl.class);

	/**
	 * 
	 */
	private ConfigurationAuditList configurationAuditList;

	/**
	 * 
	 */
	private List<DetailError> listValidations;
	
	
	/**
	 * 
	 */
	private List<ConfigurationAudit> configurationAuditListEdit;

	/**
	 * 
	 */
	private ConfigurationAudit configurationAudit;

	/**
	 * 
	 */
	private static final String ID_FIELD_ENTITY = "formConfigAudit:tableConfigAudit:%:outputEntity";
	
	/**
	 * 
	 */
	private static final String ID_FIELD_FILE_ENABLE_AUDIT = "formConfigAudit:tableConfigAudit:%:outputEnableAudit";
	
	/**
	 * 
	 */
	private List<ClassConfigAudit> classConfigAuditList;
	
	/**
	 * 
	 */
	private List<DetailValidationRequiredField> listRequiredFields= Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_ENTITY,"entity"),
			new DetailValidationRequiredField(ID_FIELD_FILE_ENABLE_AUDIT,"enableAudit"));
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		configurationAudit = new ConfigurationAudit();
		configurationAudit.setStatus(EnumStatus.ACTIVE);
		configurationAuditList = new ConfigurationAuditList();		
		configurationAuditList.populateQueryParams(configurationAudit);	
		classConfigAuditList = getClassConfigAudit();
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		configurationAuditList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {		
		configurationAudit = (ConfigurationAudit)configurationAuditList.getObjNewRow().clone();		
		configurationAudit.setStatus(EnumStatus.ACTIVE);
		configurationAuditList = new ConfigurationAuditList();		
		configurationAuditList.populateQueryParams(configurationAudit);
		return !configurationAuditList.isEmptyResultList();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();
		
		List<ConfigurationAudit> listSelectedConfigurationAudits = configurationAuditList.getSelectedRows();
		
		ResultMessage resultMessage = new ResultMessage();
		
		if(listSelectedConfigurationAudits ==null || listSelectedConfigurationAudits.isEmpty()){
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}
			
		for(ConfigurationAudit selected: listSelectedConfigurationAudits){
			
			String entity = selected.getEntity().getName();
			
			if(EnumStatus.INACTIVE.equals(selected.getStatus())){				
				resultMessage.addResultMessage(KeyMessages.ERROR_CONFIG_AUDIT_INACTIVE, entity);
			}
		
			try {
				HandlerLookupEjb.getConfigAuditManager().markAsDisabled(selected);
			} catch (EntityWithRelationshipException e) {						
				logger.debug("The configurationAudit can not be deleted, has information related", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_CONFIG_AUDIT_INFO_ASSOCIATED, entity);
			}
			
			init();
			
			resultMessage.addResultMessage(KeyMessages.INFO_CONFIG_AUDIT_SUCCESS_DELETE, entity);
		}
		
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
			if (!configurationAuditListEdit.isEmpty()) {
				Integer modified = Integer.valueOf(configurationAuditListEdit.size());
				configurationAuditListEdit = HandlerLookupEjb.getConfigAuditManager().update(configurationAuditListEdit);
				init();
				return new ResultMessage(KeyMessages.INFO_CONFIG_AUDIT_SUCCESS_UPDATE,	new Object[] { modified });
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
		Collection<ConfigurationAudit> modifiedRecords = configurationAuditList.getModifiedRecords();

		// Se comprueba que se las actividades no esten vacias
		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {
			
			configurationAuditListEdit = new ArrayList<ConfigurationAudit>(modifiedRecords);
			
			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();
			
			//se obtienen los registros modificados para validar campos requeridos
			for (ConfigurationAudit configurationAudit : configurationAuditListEdit) {
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(configurationAudit);
				cre.setRequiredFieldsNameList(listRequiredFields);
				requiredFields.add(cre);
			}
			
			//se validan los campos requeridos de los registros modificados
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));

		} else {
			configurationAuditListEdit = new ArrayList<ConfigurationAudit>();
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
		// se obtiene el registro nuevo a ingresar
		configurationAudit = configurationAuditList.getNewRecord();

		if (configurationAudit != null && listValidations.isEmpty()) {			
			configurationAudit = HandlerLookupEjb.getConfigAuditManager().persist(configurationAudit);
			String configurationAuditName = configurationAudit.getEntity().getName();			
			init();
			
			// Se retorna mensaje de exito
			return new ResultMessage(KeyMessages.INFO_CONFIG_AUDIT_SUCCESS_PERSIST, configurationAuditName);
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

		listValidations = new ArrayList<DetailError>();
		
		configurationAudit = configurationAuditList.getNewRecord();

		if (configurationAudit != null) {
		
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(configurationAudit, listRequiredFields));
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
		configurationAudit = configurationAuditList.getNewRecord();
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(configurationAudit != null){		
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_CONFIG_AUDIT, configurationAudit.getEntity().getName());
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
		
		if(configurationAuditListEdit != null && !configurationAuditListEdit.isEmpty()){
			
			for(ConfigurationAudit configurationAudit : configurationAuditListEdit){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_CONFIG_AUDIT, configurationAudit.getEntity().getName());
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
		
		List<ConfigurationAudit> listSelectedConfigurationAudits = configurationAuditList.getSelectedRows();
		
		if(listSelectedConfigurationAudits != null && !listSelectedConfigurationAudits.isEmpty()){
			
			for(ConfigurationAudit configurationAudit : listSelectedConfigurationAudits){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_CONFIG_AUDIT, configurationAudit.getEntity().getName());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		
		return messageConfirmation.toString();
	}
	
	/**
	 * @return
	 * @throws BaseException
	 */
	private List<ClassConfigAudit> getClassConfigAudit() throws BaseException{
		
		List<ClassConfigAudit> classesConfigAudit = new ArrayList<ClassConfigAudit>();
		
		List<ClassConfigAudit> classConfigAuditAssigned = HandlerLookupEjb.getClassConfigAuditManager().getClassConfigAuditAssigned();
		
		if(classConfigAuditAssigned !=null && !classConfigAuditAssigned.isEmpty()){
			classesConfigAudit.removeAll(classConfigAuditAssigned);
		}
		
		return classesConfigAudit;
	}
	
	/**
	 * @param idCampo
	 */
	public void setFocus(String idCampo){
		FacesUtil.setVariableSesion(SessionVariable.FIELD_FOCUS, idCampo);
	}

	/**
	 * @return
	 */
	public List<DetailError> getListValidations() {
		return listValidations;
	}

	/**
	 * @param listValidations
	 */
	public void setListValidations(List<DetailError> listValidations) {
		this.listValidations = listValidations;
	}	

	/**
	 * @return
	 */
	public ConfigurationAuditList getConfigurationAuditList() {
		return configurationAuditList;
	}

	/**
	 * @param configurationAuditList
	 */
	public void setConfigurationAuditList(ConfigurationAuditList configurationAuditList) {
		this.configurationAuditList = configurationAuditList;
	}

	/**
	 * @return
	 */
	public ConfigurationAudit getConfigurationAudit() {
		return configurationAudit;
	}

	/**
	 * @param configurationAudit
	 */
	public void setConfigurationAudit(ConfigurationAudit configurationAudit) {
		this.configurationAudit = configurationAudit;
	}

	/**
	 * @return
	 */
	public List<ClassConfigAudit> getClassConfigAuditList() {
		return classConfigAuditList;
	}

	/**
	 * @param classConfigAuditList
	 */
	public void setClassConfigAuditList(List<ClassConfigAudit> classConfigAuditList) {
		this.classConfigAuditList = classConfigAuditList;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init();		
	}
}
