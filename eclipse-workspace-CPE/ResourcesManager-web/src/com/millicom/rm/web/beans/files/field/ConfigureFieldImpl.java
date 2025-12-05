package com.millicom.rm.web.beans.files.field;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import com.millicom.rm.api.enums.EnumErrorType;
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
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.RequiredFieldEntity;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.files.FieldConfiguration;
import com.millicom.rm.entity.files.MappedFileClass;
import com.millicom.rm.entity.files.RowConfiguration;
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
public class ConfigureFieldImpl implements BehaviorGlobal, BehaviorEdit, BehaviorSearch, BehaviorClear, BehaviorDelete, BehaviorSave, Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The listValidations
	 */
	private List<DetailError> listValidations;

	/**
	 * The fieldConfiguration
	 */
	private FieldConfigurationList fieldConfigurationList;
	
	/**
	 * 
	 */
	private List<FieldConfiguration> fieldConfigurationListEdit;
	
	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ConfigureFieldImpl.class);

	/**
	 * 
	 */
	private static final String ID_FIELD_NAME = "formConfigureFields:tableConfigureFields:%:outputName";
	
	/**
	 * 
	 */
	private static final String ID_FIELD_DATA_TYPE = "formConfigureFields:tableConfigureFields:%:outputDataType";
	
	/**
	 * 
	 */
	private static final String ID_FIELD_IS_REQUIRED = "formConfigureFields:tableConfigureFields:%:outputIsRequired";
	
	/**
	 * 
	 */
	private static final String ID_FIELD_MAPPED_ATTRIBUTE = "formConfigureFields:tableConfigureFields:%:outputMappedAttribute";
	
	/**
	 * 
	 */
	private static final String ID_FIELD_PROCESSING_ORDER = "formConfigureFields:tableConfigureFields:%:outputProcessingOrder";
	
	/**
	 * The fieldConfiguration
	 */
	private FieldConfiguration fieldConfiguration;
	
	/**
	 * 
	 */
	private List<String> mappedAttributeList;
	
	/**
	 * 
	 */
	private RowConfiguration rowConfiguration;
	
	/**
	 * The listRequiredFields
	 */
	private List<DetailValidationRequiredField> listRequiredFields= Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_NAME,"name"),
			new DetailValidationRequiredField(ID_FIELD_DATA_TYPE,"dataType"),
			new DetailValidationRequiredField(ID_FIELD_IS_REQUIRED,"isRequired"),
			new DetailValidationRequiredField(ID_FIELD_MAPPED_ATTRIBUTE,"mappedAttribute"),
			new DetailValidationRequiredField(ID_FIELD_PROCESSING_ORDER,"processingOrder"));
	

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {		
	}
	
	/**
	 * @param rowConfiguration
	 */
	public void init(RowConfiguration rowConfiguration) throws BaseException{
		this.rowConfiguration = rowConfiguration;
		fieldConfiguration = new FieldConfiguration();
		fieldConfiguration.setStatus(EnumStatus.ACTIVE);
		fieldConfiguration.setRowConfiguration(rowConfiguration);
		fieldConfigurationList = new FieldConfigurationList();
		fieldConfigurationList.populateQueryParams(fieldConfiguration);
		mappedAttributeList = getMappedAttributes(rowConfiguration.getMappedFileClass());
		listValidations = new ArrayList<DetailError>();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		fieldConfigurationList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		fieldConfiguration = (FieldConfiguration)fieldConfigurationList.getObjNewRow().clone();		
		fieldConfiguration.setStatus(EnumStatus.ACTIVE);
		fieldConfiguration.setRowConfiguration(rowConfiguration);
		fieldConfigurationList = new FieldConfigurationList();		
		fieldConfigurationList.populateQueryParams(fieldConfiguration);
		return !fieldConfigurationList.isEmptyResultList();		
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#edit()
	 */
	@Override
	public ResultMessage edit() throws BaseException {
		if (listValidations.isEmpty()) {

			if (!fieldConfigurationListEdit.isEmpty()) {
				Integer modified = Integer.valueOf(fieldConfigurationListEdit.size());
				fieldConfigurationListEdit = HandlerLookupEjb.getFieldConfigurationManager().update(fieldConfigurationListEdit);
				return new ResultMessage(KeyMessages.INFO_FIELD_CONFIG_SUCCESS_UPDATE, new Object[] { modified });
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
		fieldConfiguration = fieldConfigurationList.getNewRecord();

		if (fieldConfiguration != null && listValidations.isEmpty()) {
			fieldConfiguration = HandlerLookupEjb.getFieldConfigurationManager().persist(fieldConfiguration);
			String fieldConfigurationname = fieldConfiguration.getName();			
			init(rowConfiguration);
			
			return new ResultMessage(KeyMessages.INFO_FIELD_CONFIG_SUCCESS_PERSIST, fieldConfigurationname);
		}
		return null;
	}
	
	/**
	 * @throws ValidationException
	 */
	@Override
	public void validateSave() throws ValidationException {

		listValidations = new ArrayList<DetailError>();
		
		fieldConfiguration = fieldConfigurationList.getNewRecord();

		if (fieldConfiguration != null) {
			
			fieldConfiguration.setRowConfiguration(rowConfiguration);
		
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(fieldConfiguration, listRequiredFields));
			
			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}
			
			if (!RMUtil.getInstance().isValidAlphanumeric(fieldConfiguration.getName())) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(fieldConfiguration, ID_FIELD_NAME));
				listValidations.add(de);
			}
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

		Collection<FieldConfiguration> modifiedRecords = fieldConfigurationList.getModifiedRecords();
		
		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {
			
			fieldConfigurationListEdit = new ArrayList<FieldConfiguration>(modifiedRecords);
			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();			
			
			for (FieldConfiguration fieldConfiguration : fieldConfigurationListEdit) {
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(fieldConfiguration);
				cre.setRequiredFieldsNameList(listRequiredFields);
				requiredFields.add(cre);
			}

			// se validan los campos requeridos de los registros modificados
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));
		} else {
			fieldConfigurationListEdit = new ArrayList<FieldConfiguration>();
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
		
		List<FieldConfiguration> listSelectedFieldConfigurations = fieldConfigurationList.getSelectedRows();
		
		ResultMessage resultMessage = new ResultMessage();
		
		if(listSelectedFieldConfigurations ==null || listSelectedFieldConfigurations.isEmpty()){
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}
			
		for(FieldConfiguration selected: listSelectedFieldConfigurations){
			
			String fieldConfigurationname= selected.getName();
			
			if(EnumStatus.INACTIVE.equals(selected.getStatus())){				
				resultMessage.addResultMessage(KeyMessages.ERROR_FIELD_CONFIG_INACTIVE, fieldConfigurationname);
			}
		
			try {
				HandlerLookupEjb.getFieldConfigurationManager().markAsDisabled(selected);
			} catch (EntityWithRelationshipException e) {						
				logger.debug("The fieldConfiguration can not be deleted, has information related", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_FIELD_CONFIG_INFO_ASSOCIATED, fieldConfigurationname);
			}
			
			init(rowConfiguration);
			
			resultMessage.addResultMessage(KeyMessages.INFO_FIELD_CONFIG_SUCCESS_DELETE, fieldConfigurationname);
		}
		
		return resultMessage;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(fieldConfigurationListEdit != null && !fieldConfigurationListEdit.isEmpty()){
			
			for(FieldConfiguration fieldConfiguration : fieldConfigurationListEdit){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_FIELD_CONFIG, fieldConfiguration.getName());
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
		fieldConfiguration = fieldConfigurationList.getNewRecord();
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(fieldConfiguration != null){		
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_FIELD_CONFIG, fieldConfiguration.getName());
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
		
		List<FieldConfiguration> listSelectedFieldConfigurations = fieldConfigurationList.getSelectedRows();
		
		if(listSelectedFieldConfigurations != null && !listSelectedFieldConfigurations.isEmpty()){
			
			for(FieldConfiguration fieldConfiguration : listSelectedFieldConfigurations){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_FIELD_CONFIG, fieldConfiguration.getName());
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
	private List<String> getMappedAttributes(MappedFileClass mappedFileClass) throws BaseException{
		List<String> mappedAttributes = new ArrayList<String>();
		
		Class<?> mappedClass = null;
		try {
			mappedClass = Class.forName(mappedFileClass.getImplClass());
		} catch (ClassNotFoundException e) {
			logger.error("Cannot locate the class " + mappedFileClass.getImplClass(), e);
			throw new BaseException("Cannot locate the class " + mappedFileClass.getImplClass(), e);
		}
		
		List<FieldData> attributeList = ReflectionUtil.getInstance().getAttributes(mappedClass);
		
		for(FieldData fieldData: attributeList){
			if(EnumReturnType.STANDARD.equals(fieldData.getReturnType())){
				mappedAttributes.add(fieldData.getField().getName());
			}
		}
		
		List<Object> mappedAttributesAssigned = HandlerLookupEjb.getFieldConfigurationManager().getAttributesAssigned(rowConfiguration);
		
		if(mappedAttributesAssigned !=null && !mappedAttributesAssigned.isEmpty()){
			mappedAttributes.removeAll(mappedAttributesAssigned);
		}
		
		return mappedAttributes;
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
	 * @return the fieldConfigurationList
	 */
	public FieldConfigurationList getFieldConfigurationList() {
		return fieldConfigurationList;
	}

	/**
	 * @param fieldConfigurationList the fieldConfigurationList to set
	 */
	public void setFieldConfigurationList(FieldConfigurationList fieldConfigurationList) {
		this.fieldConfigurationList = fieldConfigurationList;
	}

	/**
	 * @return the fieldConfiguration
	 */
	public FieldConfiguration getFieldConfiguration() {
		return fieldConfiguration;
	}

	/**
	 * @param fieldConfiguration the fieldConfiguration to set
	 */
	public void setFieldConfiguration(FieldConfiguration fieldConfiguration) {
		this.fieldConfiguration = fieldConfiguration;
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
	public List<FieldConfiguration> getFieldConfigurationListEdit() {
		return fieldConfigurationListEdit;
	}

	/**
	 * @param fieldConfigurationListEdit
	 */
	public void setFieldConfigurationListEdit(List<FieldConfiguration> fieldConfigurationListEdit) {
		this.fieldConfigurationListEdit = fieldConfigurationListEdit;
	}

	/**
	 * @return
	 */
	public RowConfiguration getRowConfiguration() {
		return rowConfiguration;
	}

	/**
	 * @param rowConfiguration
	 */
	public void setRowConfiguration(RowConfiguration rowConfiguration) {
		this.rowConfiguration = rowConfiguration;
	}
	
	/**
	 * @return
	 */
	public List<String> getMappedAttributeList() {
		return mappedAttributeList;
	}
	
	/**
	 * @param mappedAttributeList
	 */
	public void setMappedAttributeList(List<String> mappedAttributeList) {
		this.mappedAttributeList = mappedAttributeList;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init(rowConfiguration);		
	}

}
