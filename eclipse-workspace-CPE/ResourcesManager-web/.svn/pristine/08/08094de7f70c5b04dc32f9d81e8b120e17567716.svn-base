package com.millicom.rm.web.beans.files.row;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumFileFormat;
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
public class ConfigureRowImpl implements BehaviorGlobal, BehaviorEdit, BehaviorSearch, BehaviorClear, BehaviorDelete, BehaviorSave, Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The listValidations
	 */
	private List<DetailError> listValidations;

	/**
	 * The rowConfiguration
	 */
	private RowConfigurationList rowConfigurationList;
	
	/**
	 * 
	 */
	private List<RowConfiguration> rowConfigurationListEdit;
	
	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ConfigureRowImpl.class);

	/**
	 * 
	 */
	private static final String ID_FIELD_NAME = "formConfigureRows:tableConfigureRows:%:outputName";

	/**
	 * 
	 */
	private static final String ID_FIELD_MAPPED_FILE_CLASS = "formConfigureRows:tableConfigureRows:%:outputMappedFileClass";
	
	/**
	 * 
	 */
	private static final String ID_FIELD_CHARACTER_SEPARATOR = "formConfigureRows:tableConfigureRows:%:outputCharacterSeparator";
	
	/**
	 * 
	 */
	private static final String ID_FIELD_SHEET_NUMBER = "formConfigureRows:tableConfigureRows:%:outputSheetNumber";
	
	/**
	 * The rowConfiguration
	 */
	private RowConfiguration rowConfiguration;
	
	/**
	 * 
	 */
	private FileConfiguration fileConfiguration;
	
	/**
	 * The listRequiredFields
	 */
	private List<DetailValidationRequiredField> listRequiredFields= Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_NAME,"name"),
			new DetailValidationRequiredField(ID_FIELD_MAPPED_FILE_CLASS,"mappedFileClass"));
	

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {		
	}
	
	/**
	 * @param fileConfiguration
	 */
	public void init(FileConfiguration fileConfiguration) throws BaseException{
		this.fileConfiguration = fileConfiguration;
		rowConfiguration = new RowConfiguration();
		rowConfiguration.setStatus(EnumStatus.ACTIVE);
		rowConfiguration.setFileConfiguration(fileConfiguration);
		rowConfigurationList = new RowConfigurationList();
		rowConfigurationList.populateQueryParams(rowConfiguration);
		listValidations = new ArrayList<DetailError>();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		rowConfigurationList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		rowConfiguration = (RowConfiguration)rowConfigurationList.getObjNewRow().clone();		
		rowConfiguration.setStatus(EnumStatus.ACTIVE);
		rowConfiguration.setFileConfiguration(fileConfiguration);
		rowConfigurationList = new RowConfigurationList();		
		rowConfigurationList.populateQueryParams(rowConfiguration);
		return !rowConfigurationList.isEmptyResultList();		
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#edit()
	 */
	@Override
	public ResultMessage edit() throws BaseException {
		if (listValidations.isEmpty()) {

			if (!rowConfigurationListEdit.isEmpty()) {
				Integer modified = Integer.valueOf(rowConfigurationListEdit.size());
				rowConfigurationListEdit = HandlerLookupEjb.getRowConfigurationManager().update(rowConfigurationListEdit);
				return new ResultMessage(KeyMessages.INFO_ROW_CONFIG_SUCCESS_UPDATE, new Object[] { modified });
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
		rowConfiguration = rowConfigurationList.getNewRecord();

		if (rowConfiguration != null && listValidations.isEmpty()) {
			rowConfiguration = HandlerLookupEjb.getRowConfigurationManager().persist(rowConfiguration);
			String rowConfigurationname = rowConfiguration.getName();			
			init(fileConfiguration);
			
			return new ResultMessage(KeyMessages.INFO_ROW_CONFIG_SUCCESS_PERSIST, rowConfigurationname);
		}
		return null;
	}
	
	/**
	 * @throws ValidationException
	 */
	@Override
	public void validateSave() throws ValidationException {

		listValidations = new ArrayList<DetailError>();
		
		rowConfiguration = rowConfigurationList.getNewRecord();
		
		List<DetailValidationRequiredField> detailRequiredFields = new ArrayList<DetailValidationRequiredField>();

		if (rowConfiguration != null) {
			
			rowConfiguration.setFileConfiguration(fileConfiguration);
			
			if (rowConfiguration.getFileConfiguration() != null) {
				
				EnumFileFormat fileFormat = rowConfiguration.getFileConfiguration().getFileFormat();
				
				if (EnumFileFormat.SEPARATOR_DELIMITED.equals(fileFormat) || EnumFileFormat.CSV.equals(fileFormat)) {
					detailRequiredFields.add(new DetailValidationRequiredField(ID_FIELD_CHARACTER_SEPARATOR, "characterSeparator"));

				} else if (EnumFileFormat.EXCEL.equals(fileFormat)) {
					detailRequiredFields.add(new DetailValidationRequiredField(ID_FIELD_SHEET_NUMBER, "sheetNumber"));				
				}
			}
			
			detailRequiredFields.addAll(listRequiredFields);

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(rowConfiguration,
					detailRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}
			
			if (!RMUtil.getInstance().isValidAlphanumeric(rowConfiguration.getName())) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(rowConfiguration, ID_FIELD_NAME));
				listValidations.add(de);
			} else {
				
				Boolean existRowConfiguration = Boolean.FALSE;

				try {
					existRowConfiguration= HandlerLookupEjb.getRowConfigurationManager().existRowConfiguration(rowConfiguration);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action save", e);
					throw new ValidationException("Error validating action save");
				}	
				
				if (existRowConfiguration) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_ROW_CONFIG_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(rowConfiguration, ID_FIELD_NAME));
					listValidations.add(de);
				}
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

		Collection<RowConfiguration> modifiedRecords = rowConfigurationList.getModifiedRecords();
		
		List<DetailValidationRequiredField> detailRequiredFields = new ArrayList<DetailValidationRequiredField>();
		
		detailRequiredFields.addAll(listRequiredFields);
		
		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {
			
			rowConfigurationListEdit = new ArrayList<RowConfiguration>(modifiedRecords);
			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();			
			
			for (RowConfiguration rowConfiguration : rowConfigurationListEdit) {
					
				EnumFileFormat fileFormat = rowConfiguration.getFileConfiguration().getFileFormat();
				
				if (EnumFileFormat.SEPARATOR_DELIMITED.equals(fileFormat) || EnumFileFormat.CSV.equals(fileFormat)) {
					detailRequiredFields.add(new DetailValidationRequiredField(ID_FIELD_CHARACTER_SEPARATOR, "characterSeparator"));

				} else if (EnumFileFormat.EXCEL.equals(fileFormat)) {
					detailRequiredFields.add(new DetailValidationRequiredField(ID_FIELD_SHEET_NUMBER, "sheetNumber"));				
				}				
				
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(rowConfiguration);
				cre.setRequiredFieldsNameList(detailRequiredFields);
				requiredFields.add(cre);
			}

			// se validan los campos requeridos de los registros modificados
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			for (RowConfiguration rowConfiguration : rowConfigurationListEdit) {
				Boolean existItem = Boolean.FALSE;
				
				rowConfiguration.setFileConfiguration(fileConfiguration);

				try {
					existItem = HandlerLookupEjb.getRowConfigurationManager().existRowConfiguration(rowConfiguration);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action edit", e);
					throw new ValidationException("Error validating action edit");
				}

				if(existItem) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_ROW_CONFIG_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(rowConfiguration, ID_FIELD_NAME));
					listValidations.add(de);
				}
			}

		} else {
			rowConfigurationListEdit = new ArrayList<RowConfiguration>();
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
		
		List<RowConfiguration> listSelectedRowConfigurations = rowConfigurationList.getSelectedRows();
		
		ResultMessage resultMessage = new ResultMessage();
		
		if(listSelectedRowConfigurations ==null || listSelectedRowConfigurations.isEmpty()){
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}
			
		for(RowConfiguration selected: listSelectedRowConfigurations){
			
			String rowConfigurationname= selected.getName();
			
			if(EnumStatus.INACTIVE.equals(selected.getStatus())){				
				resultMessage.addResultMessage(KeyMessages.ERROR_ROW_CONFIG_INACTIVE, rowConfigurationname);
			}
		
			try {
				HandlerLookupEjb.getRowConfigurationManager().markAsDisabled(selected);
			} catch (EntityWithRelationshipException e) {						
				logger.debug("The rowConfiguration can not be deleted, has information related", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_ROW_CONFIG_INFO_ASSOCIATED, rowConfigurationname);
			}
			
			init(fileConfiguration);
			
			resultMessage.addResultMessage(KeyMessages.INFO_ROW_CONFIG_SUCCESS_DELETE, rowConfigurationname);
		}
		
		return resultMessage;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(rowConfigurationListEdit != null && !rowConfigurationListEdit.isEmpty()){
			
			for(RowConfiguration rowConfiguration : rowConfigurationListEdit){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_ROW_CONFIG, rowConfiguration.getName());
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
		rowConfiguration = rowConfigurationList.getNewRecord();
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(rowConfiguration != null){		
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_ROW_CONFIG, rowConfiguration.getName());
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
		
		List<RowConfiguration> listSelectedRowConfigurations = rowConfigurationList.getSelectedRows();
		
		if(listSelectedRowConfigurations != null && !listSelectedRowConfigurations.isEmpty()){
			
			for(RowConfiguration rowConfiguration : listSelectedRowConfigurations){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_ROW_CONFIG, rowConfiguration.getName());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		
		return messageConfirmation.toString();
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
	 * @return the rowConfigurationList
	 */
	public RowConfigurationList getRowConfigurationList() {
		return rowConfigurationList;
	}

	/**
	 * @param rowConfigurationList the rowConfigurationList to set
	 */
	public void setRowConfigurationList(RowConfigurationList rowConfigurationList) {
		this.rowConfigurationList = rowConfigurationList;
	}

	/**
	 * @return the rowConfiguration
	 */
	public RowConfiguration getRowConfiguration() {
		return rowConfiguration;
	}

	/**
	 * @param rowConfiguration the rowConfiguration to set
	 */
	public void setRowConfiguration(RowConfiguration rowConfiguration) {
		this.rowConfiguration = rowConfiguration;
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
	public List<RowConfiguration> getRowConfigurationListEdit() {
		return rowConfigurationListEdit;
	}

	/**
	 * @param rowConfigurationListEdit
	 */
	public void setRowConfigurationListEdit(List<RowConfiguration> rowConfigurationListEdit) {
		this.rowConfigurationListEdit = rowConfigurationListEdit;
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
		init(fileConfiguration);		
	}
}
