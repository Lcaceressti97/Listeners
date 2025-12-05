package com.millicom.rm.web.beans.files;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.RequiredFieldEntity;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.files.FileConfiguration;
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

public class ConfigureFileImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete, BehaviorEdit, BehaviorSave, Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ConfigureFileImpl.class);

	/**
	 * 
	 */
	private FileConfigurationList fileConfigurationList;

	/**
	 * 
	 */
	private List<DetailError> listValidations;
	
	
	/**
	 * 
	 */
	private List<FileConfiguration> fileConfigurationListEdit;

	/**
	 * 
	 */
	private FileConfiguration fileConfiguration;

	/**
	 * 
	 */
	private static final String ID_FIELD_NAME = "formConfigureFile:tableConfigureFile:%:outputName";
	
	/**
	 * 
	 */
	private static final String ID_FIELD_FILE_FORMAT = "formConfigureFile:tableConfigureFile:%:outputFileFormat";
	
	/**
	 * 
	 */
	private static final String ID_FIELD_FILE_CONFIG_TYPE = "formConfigureFile:tableConfigureFile:%:outputFileConfigType";
	
	/**
	 * 
	 */
	private List<DetailValidationRequiredField> listRequiredFields= Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_NAME,"name"),
			new DetailValidationRequiredField(ID_FIELD_FILE_FORMAT,"fileFormat"),
			new DetailValidationRequiredField(ID_FIELD_FILE_CONFIG_TYPE,"fileConfigType"));
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		fileConfiguration = new FileConfiguration();
		fileConfiguration.setStatus(EnumStatus.ACTIVE);
		fileConfigurationList = new FileConfigurationList();		
		fileConfigurationList.populateQueryParams(fileConfiguration);		
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		fileConfigurationList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {		
		fileConfiguration = (FileConfiguration)fileConfigurationList.getObjNewRow().clone();		
		fileConfiguration.setStatus(EnumStatus.ACTIVE);
		fileConfigurationList = new FileConfigurationList();		
		fileConfigurationList.populateQueryParams(fileConfiguration);
		return !fileConfigurationList.isEmptyResultList();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();
		
		List<FileConfiguration> listSelectedFileConfigurations = fileConfigurationList.getSelectedRows();
		
		ResultMessage resultMessage = new ResultMessage();
		
		if(listSelectedFileConfigurations ==null || listSelectedFileConfigurations.isEmpty()){
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}
			
		for(FileConfiguration selected: listSelectedFileConfigurations){
			
			String fileConfigurationName= selected.getName();
			
			if(EnumStatus.INACTIVE.equals(selected.getStatus())){				
				resultMessage.addResultMessage(KeyMessages.ERROR_FILE_CONFIG_INACTIVE, fileConfigurationName);
			}
		
			try {
				HandlerLookupEjb.getFileConfigurationManager().markAsDisabled(selected);
			} catch (EntityWithRelationshipException e) {						
				logger.debug("The fileConfiguration can not be deleted, has information related", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_FILE_CONFIG_INFO_ASSOCIATED, fileConfigurationName);
			}
			
			init();
			
			resultMessage.addResultMessage(KeyMessages.INFO_FILE_CONFIG_SUCCESS_DELETE, fileConfigurationName);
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
			if (!fileConfigurationListEdit.isEmpty()) {
				Integer modified = Integer.valueOf(fileConfigurationListEdit.size());
				fileConfigurationListEdit = HandlerLookupEjb.getFileConfigurationManager().update(fileConfigurationListEdit);
				init();
				return new ResultMessage(KeyMessages.INFO_FILE_CONFIG_SUCCESS_UPDATE,	new Object[] { modified });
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
		Collection<FileConfiguration> modifiedRecords = fileConfigurationList.getModifiedRecords();

		// Se comprueba que se las actividades no esten vacias
		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {
			
			fileConfigurationListEdit = new ArrayList<FileConfiguration>(modifiedRecords);

			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();
			
			//se obtienen los registros modificados para validar campos requeridos
			for (FileConfiguration fileConfiguration : fileConfigurationListEdit) {
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(fileConfiguration);
				cre.setRequiredFieldsNameList(listRequiredFields);
				requiredFields.add(cre);
			}
			
			//se validan los campos requeridos de los registros modificados
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));
			
			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			for (FileConfiguration fileConfigurationValidation : fileConfigurationListEdit) {				
				Boolean existName = Boolean.FALSE;

				try {
					existName = HandlerLookupEjb.getFileConfigurationManager().existFileConfig(fileConfigurationValidation);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action edit", e);
					throw new ValidationException("Error validating action edit");
				}

				if (existName) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_FILE_CONFIG_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(fileConfigurationValidation,ID_FIELD_NAME));
					listValidations.add(de);
				}
			}

		} else {
			fileConfigurationListEdit = new ArrayList<FileConfiguration>();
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
		fileConfiguration = fileConfigurationList.getNewRecord();

		if (fileConfiguration != null && listValidations.isEmpty()) {			
			fileConfiguration = HandlerLookupEjb.getFileConfigurationManager().persist(fileConfiguration);
			String fileConfigurationName = fileConfiguration.getName();			
			init();
			
			// Se retorna mensaje de exito
			return new ResultMessage(KeyMessages.INFO_FILE_CONFIG_SUCCESS_PERSIST, fileConfigurationName);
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
		
		fileConfiguration = fileConfigurationList.getNewRecord();

		if (fileConfiguration != null) {
		
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(fileConfiguration, listRequiredFields));
			
			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}
			
			if (!RMUtil.getInstance().isValidAlphanumeric(fileConfiguration.getName())) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(fileConfiguration, ID_FIELD_NAME));
				listValidations.add(de);
			} else {
				
				Boolean existFileConfiguration = Boolean.FALSE;

				try {
					existFileConfiguration= HandlerLookupEjb.getFileConfigurationManager().existFileConfig(fileConfiguration);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action edit", e);
					throw new ValidationException("Error validating action save");
				}	
				
				if (existFileConfiguration) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_FILE_CONFIG_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(fileConfiguration, ID_FIELD_NAME));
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
		fileConfiguration = fileConfigurationList.getNewRecord();
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(fileConfiguration != null){		
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_FILE_CONFIG, fileConfiguration.getName());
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
		
		if(fileConfigurationListEdit != null && !fileConfigurationListEdit.isEmpty()){
			
			for(FileConfiguration fileConfiguration : fileConfigurationListEdit){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_FILE_CONFIG, fileConfiguration.getName());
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
		
		List<FileConfiguration> listSelectedFileConfigurations = fileConfigurationList.getSelectedRows();
		
		if(listSelectedFileConfigurations != null && !listSelectedFileConfigurations.isEmpty()){
			
			for(FileConfiguration fileConfiguration : listSelectedFileConfigurations){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_FILE_CONFIG, fileConfiguration.getName());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		
		return messageConfirmation.toString();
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
	public FileConfigurationList getFileConfigurationList() {
		return fileConfigurationList;
	}

	/**
	 * @param fileConfigurationList
	 */
	public void setFileConfigurationList(FileConfigurationList fileConfigurationList) {
		this.fileConfigurationList = fileConfigurationList;
	}

	/**
	 * @return
	 */
	public FileConfiguration getFileConfiguration() {
		return fileConfiguration;
	}

	/**
	 * @param fileConfiguration
	 */
	public void setFileConfiguration(FileConfiguration fileConfiguration) {
		this.fileConfiguration = fileConfiguration;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init();		
	}
}
