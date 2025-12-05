package com.millicom.rm.web.beans.audit.config;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import com.millicom.rm.api.enums.EnumReturnType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.FieldData;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.RequiredFieldEntity;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.audit.ClassConfigAudit;
import com.millicom.rm.entity.audit.ConfigurationAudit;
import com.millicom.rm.entity.audit.DetailConfigAudit;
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
 * @author stefanini
 *
 */
public class AdminDetailAuditImpl implements BehaviorGlobal, BehaviorEdit, BehaviorSearch, BehaviorClear, BehaviorDelete, BehaviorSave, Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The listValidations
	 */
	private List<DetailError> listValidations;

	/**
	 * The detailConfigAudit
	 */
	private DetailConfigAuditList detailConfigAuditList;
	
	/**
	 * 
	 */
	private List<DetailConfigAudit> detailConfigAuditListEdit;
	
	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(AdminDetailAuditImpl.class);

	/**
	 * 
	 */
	private static final String ID_FIELD_NAME_FIELD = "formDetailAudit:tableDetailAudit:%:outputFieldName";

	/**
	 * 
	 */
	private static final String ID_FIELD_ENABLE_AUDIT = "formDetailAudit:tableDetailAudit:%:outputEnableAudit";
	
	/**
	 * The detailConfigAudit
	 */
	private DetailConfigAudit detailConfigAudit;
	
	/**
	 * 
	 */
	private ConfigurationAudit configurationAudit;
	
	/**
	 * 
	 */
	private List<String> fieldEntityList;
	
	/**
	 * The listRequiredFields
	 */
	private List<DetailValidationRequiredField> listRequiredFields= Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_NAME_FIELD,"fieldName"),
			new DetailValidationRequiredField(ID_FIELD_ENABLE_AUDIT,"enableAudit"));
	

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {		
	}
	
	/**
	 * @param configurationAudit
	 */
	public void init(ConfigurationAudit configurationAudit) throws BaseException{
		this.configurationAudit = configurationAudit;
		detailConfigAudit = new DetailConfigAudit();
		detailConfigAudit.setStatus(EnumStatus.ACTIVE);
		detailConfigAudit.setConfigurationAudit(configurationAudit);
		detailConfigAuditList = new DetailConfigAuditList();
		detailConfigAuditList.populateQueryParams(detailConfigAudit);
		fieldEntityList = getFieldsEntity(configurationAudit.getEntity());
		listValidations = new ArrayList<DetailError>();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		detailConfigAuditList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		detailConfigAudit = (DetailConfigAudit)detailConfigAuditList.getObjNewRow().clone();		
		detailConfigAudit.setStatus(EnumStatus.ACTIVE);
		detailConfigAudit.setConfigurationAudit(configurationAudit);
		detailConfigAuditList = new DetailConfigAuditList();		
		detailConfigAuditList.populateQueryParams(detailConfigAudit);
		return !detailConfigAuditList.isEmptyResultList();		
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#edit()
	 */
	@Override
	public ResultMessage edit() throws BaseException {
		if (listValidations.isEmpty()) {

			if (!detailConfigAuditListEdit.isEmpty()) {
				Integer modified = Integer.valueOf(detailConfigAuditListEdit.size());
				detailConfigAuditListEdit = HandlerLookupEjb.getDetailConfigAuditManager().update(detailConfigAuditListEdit);
				return new ResultMessage(KeyMessages.INFO_DETAIL_AUDIT_SUCCESS_UPDATE, new Object[] { modified });
			}
		}
		return null;
	}
	
	/**
	 * @return
	 * @throws BaseException
	 */
	@Override
	public ResultMessage save() throws BaseException {
		detailConfigAudit = detailConfigAuditList.getNewRecord();

		if (detailConfigAudit != null && listValidations.isEmpty()) {
			detailConfigAudit = HandlerLookupEjb.getDetailConfigAuditManager().persist(detailConfigAudit);
			String detailConfigAuditname = detailConfigAudit.getFieldName();			
			init(configurationAudit);
			
			return new ResultMessage(KeyMessages.INFO_DETAIL_AUDIT_SUCCESS_PERSIST, detailConfigAuditname);
		}
		return null;
	}
	
	/**
	 * @throws ValidationException
	 */
	@Override
	public void validateSave() throws ValidationException {

		listValidations = new ArrayList<DetailError>();
		
		detailConfigAudit = detailConfigAuditList.getNewRecord();
		
		List<DetailValidationRequiredField> detailRequiredFields = new ArrayList<DetailValidationRequiredField>();

		if (detailConfigAudit != null) {
			
			detailConfigAudit.setConfigurationAudit(configurationAudit);
			
			detailRequiredFields.addAll(listRequiredFields);

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(detailConfigAudit,
					detailRequiredFields));
		}
		
		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#validateEdit()
	 */
	@Override
	public void validateEdit() throws ValidationException {
		
		listValidations = new ArrayList<DetailError>();

		Collection<DetailConfigAudit> modifiedRecords = detailConfigAuditList.getModifiedRecords();
		
		List<DetailValidationRequiredField> detailRequiredFields = new ArrayList<DetailValidationRequiredField>();
		
		detailRequiredFields.addAll(listRequiredFields);
		
		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {
			
			detailConfigAuditListEdit = new ArrayList<DetailConfigAudit>(modifiedRecords);

			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();			
			
			for (DetailConfigAudit detailConfigAudit : detailConfigAuditListEdit) {
				
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(detailConfigAudit);
				cre.setRequiredFieldsNameList(detailRequiredFields);
				requiredFields.add(cre);
			}

			// se validan los campos requeridos de los registros modificados
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));

		} else {
			detailConfigAuditListEdit = new ArrayList<DetailConfigAudit>();
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();
		
		List<DetailConfigAudit> listSelectedDetailConfigAudits = detailConfigAuditList.getSelectedRows();
		
		ResultMessage resultMessage = new ResultMessage();
		
		if(listSelectedDetailConfigAudits ==null || listSelectedDetailConfigAudits.isEmpty()){
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}
			
		for(DetailConfigAudit selected: listSelectedDetailConfigAudits){
			
			String fieldName= selected.getFieldName();
			
			if(EnumStatus.INACTIVE.equals(selected.getStatus())){				
				resultMessage.addResultMessage(KeyMessages.ERROR_DETAIL_AUDIT_INACTIVE, fieldName);
			}
		
			try {
				HandlerLookupEjb.getDetailConfigAuditManager().markAsDisabled(selected);
			} catch (EntityWithRelationshipException e) {						
				logger.debug("The detailConfigAudit can not be deleted, has information related", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_DETAIL_AUDIT_INFO_ASSOCIATED, fieldName);
			}
			
			init(configurationAudit);
			
			resultMessage.addResultMessage(KeyMessages.INFO_DETAIL_AUDIT_SUCCESS_DELETE, fieldName);
		}
		
		return resultMessage;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(detailConfigAuditListEdit != null && !detailConfigAuditListEdit.isEmpty()){
			
			for(DetailConfigAudit detailConfigAudit : detailConfigAuditListEdit){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_DETAIL_AUDIT, detailConfigAudit.getFieldName());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		
		return messageConfirmation.toString();
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSave#preConfirmationSave()
	 */
	@Override
	public String preConfirmationSave() {
		detailConfigAudit = detailConfigAuditList.getNewRecord();
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(detailConfigAudit != null){		
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_DETAIL_AUDIT, detailConfigAudit.getFieldName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}
		
		return messageConfirmation.toString();
		
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#preConfirmationDelete()
	 */
	@Override
	public String preConfirmationDelete() {
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		List<DetailConfigAudit> listSelectedDetailConfigAudits = detailConfigAuditList.getSelectedRows();
		
		if(listSelectedDetailConfigAudits != null && !listSelectedDetailConfigAudits.isEmpty()){
			
			for(DetailConfigAudit detailConfigAudit : listSelectedDetailConfigAudits){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_DETAIL_AUDIT, detailConfigAudit.getFieldName());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		
		return messageConfirmation.toString();
	}
	
	/**
	 * @param mappedFileClass
	 * @return
	 * @throws BaseException
	 */
	private List<String> getFieldsEntity(ClassConfigAudit classConfigAudit) throws BaseException{
		List<String> fields = new ArrayList<String>();
		
		Class<?> entityClass = null;
		try {
			entityClass = Class.forName(classConfigAudit.getClassEntity());
		} catch (ClassNotFoundException e) {
			logger.error("Cannot locate the class " + classConfigAudit.getClassEntity(), e);
			throw new BaseException("Cannot locate the class " + classConfigAudit.getClassEntity(), e);
		}
		
		List<FieldData> attributeList = ReflectionUtil.getInstance().getAttributes(entityClass);
		
		for(FieldData fieldData: attributeList){
			if(EnumReturnType.STANDARD.equals(fieldData.getReturnType())){
				fields.add(fieldData.getField().getName());
			}
		}
		
		List<String> fieldsAssigned = HandlerLookupEjb.getDetailConfigAuditManager().getListFieldsAudit(classConfigAudit);
		
		if(fieldsAssigned !=null && !fieldsAssigned.isEmpty()){
			fields.removeAll(fieldsAssigned);
		}
		
		return fields;
	}

	/**
	 * @param field
	 */
	public void setFocus(String field) {
		FacesUtil.setVariableSesion(SessionVariable.FIELD_FOCUS, field);
	}

	/**
	 * @return the listValidations
	 */
	public List<DetailError> getListValidations() {
		return listValidations;
	}

	/**
	 * @param listValidations the listValidations to set
	 */
	public void setListValidations(List<DetailError> listValidations) {
		this.listValidations = listValidations;
	}

	/**
	 * @return the detailConfigAuditList
	 */
	public DetailConfigAuditList getDetailConfigAuditList() {
		return detailConfigAuditList;
	}

	/**
	 * @param detailConfigAuditList the detailConfigAuditList to set
	 */
	public void setDetailConfigAuditList(DetailConfigAuditList detailConfigAuditList) {
		this.detailConfigAuditList = detailConfigAuditList;
	}

	/**
	 * @return the detailConfigAudit
	 */
	public DetailConfigAudit getDetailConfigAudit() {
		return detailConfigAudit;
	}

	/**
	 * @param detailConfigAudit the detailConfigAudit to set
	 */
	public void setDetailConfigAudit(DetailConfigAudit detailConfigAudit) {
		this.detailConfigAudit = detailConfigAudit;
	}

	/**
	 * @return the listRequiredFields
	 */
	public List<DetailValidationRequiredField> getListRequiredFields() {
		return listRequiredFields;
	}

	/**
	 * @param listRequiredFields the listRequiredFields to set
	 */
	public void setListRequiredFields(List<DetailValidationRequiredField> listRequiredFields) {
		this.listRequiredFields = listRequiredFields;
	}

	/**
	 * @return
	 */
	public List<DetailConfigAudit> getDetailConfigAuditListEdit() {
		return detailConfigAuditListEdit;
	}

	/**
	 * @param detailConfigAuditListEdit
	 */
	public void setDetailConfigAuditListEdit(List<DetailConfigAudit> detailConfigAuditListEdit) {
		this.detailConfigAuditListEdit = detailConfigAuditListEdit;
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
	public List<String> getFieldEntityList() {
		return fieldEntityList;
	}

	/**
	 * @param fieldEntityList
	 */
	public void setFieldEntityList(List<String> fieldEntityList) {
		this.fieldEntityList = fieldEntityList;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init(configurationAudit);		
	}
}
