/**
 * 
 */
package com.millicom.rm.web.beans.business.closingreason;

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
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.sync.ISynchronizer;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.RequiredFieldEntity;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.business.ClosingReason;
import com.millicom.rm.entity.business.ClosingReasonType;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.mappedclass.ClosingReasonMappedClass;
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
 * @author stefanini
 *
 */
public class AdminClosingReasonImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete,
		BehaviorEdit, BehaviorSave, BehaviorSync, BehaviorImport, Serializable {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(AdminClosingReasonImpl.class);

	/**
	 * The closingReasonList attribute
	 */
	private ClosingReasonList closingReasonList;

	/**
	 * The listValidations attribute
	 */
	private List<DetailError> listValidations;

	/**
	 * The closingReason attribute
	 */
	private ClosingReason closingReason;
	
	/**
	 * 
	 */
	private List<ClosingReason> closingReasonListEdit;

	/**
	 * 
	 */
	private static final String ID_FIELD_DESCRIPTION = "formAdminClosingReasons:tableAdminClosingReasons:%:outputDescription";

	/**
	 * 
	 */
	private static final String ID_FIELD_NAME = "formAdminClosingReasons:tableAdminClosingReasons:%:outputName";

	/**
	 * 
	 */
	private static final String ID_FIELD_TYPE = "formAdminClosingReasons:tableAdminClosingReasons:%:outputType";

	/**
	 * The listRequiredFields attribute
	 */
	private List<DetailValidationRequiredField> listRequiredFields = Arrays.asList(new DetailValidationRequiredField(
			ID_FIELD_DESCRIPTION, "description"), new DetailValidationRequiredField(ID_FIELD_NAME, "name"),
//			new DetailValidationRequiredField(ID_FIELD_PARENT_TASK_TYPE, "parentTaskType"),
			new DetailValidationRequiredField(ID_FIELD_TYPE, "type"));

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		closingReason = new ClosingReason();
		closingReason.setStatus(EnumStatus.ACTIVE);
		closingReasonList = new ClosingReasonList();
		closingReasonList.populateQueryParams(closingReason);
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		closingReasonList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		closingReason = (ClosingReason)closingReasonList.getObjNewRow().clone();
		closingReason.setStatus(EnumStatus.ACTIVE);
		closingReasonList = new ClosingReasonList();
		closingReasonList.populateQueryParams(closingReason);
		return !closingReasonList.isEmptyResultList();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();

		List<ClosingReason> selectedClosingReasonList = closingReasonList.getSelectedRows();

		ResultMessage resultMessage = new ResultMessage();

		if (selectedClosingReasonList == null || selectedClosingReasonList.isEmpty()) {
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}

		for (ClosingReason selected : selectedClosingReasonList) {

			String closingReasonName = selected.getName();

			if (EnumStatus.INACTIVE.equals(selected.getStatus())) {
				resultMessage.addResultMessage(KeyMessages.ERROR_CLOSE_REASON_INACTIVE, closingReasonName);
			}

			try {
				getSynchronizer().delete(selected, EnumDataSync.SYNC_CLOSING_REASON);
			} catch (EntityWithRelationshipException e) {
				logger.debug("The closingReason can not be deleted, it has related information", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_CLOSE_REASON_INFO_ASSOCIATED, closingReasonName);
			}

			resultMessage.addResultMessage(KeyMessages.INFO_CLOSE_REASON_SUCCESS_DELETE, closingReasonName);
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

			if (!closingReasonListEdit.isEmpty()) {
				Integer modified = Integer.valueOf(closingReasonListEdit.size());
				
				getSynchronizer().edit(closingReasonListEdit, EnumDataSync.SYNC_CLOSING_REASON);
				
				init();
				return new ResultMessage(KeyMessages.INFO_CLOSE_REASON_SUCCESS_UPDATE, new Object[] { modified });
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
		
		Collection<ClosingReason> modifiedRecords = closingReasonList.getModifiedRecords();

		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {

			closingReasonListEdit = new ArrayList<ClosingReason>(modifiedRecords);

			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();

			for (ClosingReason closingReason : closingReasonListEdit) {
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(closingReason);
				cre.setRequiredFieldsNameList(listRequiredFields);
				requiredFields.add(cre);
			}

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			for (ClosingReason closingReasonValidation : closingReasonListEdit) {
				Boolean existName = Boolean.FALSE;

				try {
					existName = HandlerLookupEjb.getClosingReasonManager().existName(closingReasonValidation);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action edit", e);
					throw new ValidationException("Error validating action edit");
				}

				if (existName) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_CLOSE_REASON_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(closingReasonValidation,
							ID_FIELD_NAME));
					listValidations.add(de);
				}
			}

		} else {
			closingReasonListEdit = new ArrayList<ClosingReason>();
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
		closingReason = closingReasonList.getNewRecord();

		if (closingReason != null && listValidations.isEmpty()) {
			closingReason.setKey(null);
			closingReason.setStatus(EnumStatus.ACTIVE);
			closingReason.setRevision(null);
			
			getSynchronizer().create(closingReason, EnumDataSync.SYNC_CLOSING_REASON);
			
			String name = closingReason.getName();
			init();
			return new ResultMessage(KeyMessages.INFO_CLOSE_REASON_SUCCESS_PERSIST, name);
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
		closingReason = closingReasonList.getNewRecord();

		if (closingReason != null) {

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(closingReason,
					listRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			if (!RMUtil.getInstance().isValidAlphanumeric(closingReason.getName())) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(closingReason, ID_FIELD_NAME));
				listValidations.add(de);
			} else {

				Boolean existName = Boolean.FALSE;

				try {
					existName = HandlerLookupEjb.getClosingReasonManager().existName(closingReason);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action save", e);
					throw new ValidationException("Error validating action save");
				}

				if (existName) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_CLOSE_REASON_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(closingReason, ID_FIELD_NAME));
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
		closingReason = closingReasonList.getNewRecord();
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(closingReason != null){		
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_CLOSING_REASON, closingReason.getName());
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
		
		if(closingReasonListEdit != null && !closingReasonListEdit.isEmpty()){
			
			for(ClosingReason closingReason : closingReasonListEdit){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_CLOSING_REASON, closingReason.getName());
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
		
		List<ClosingReason> listSelectedReason = closingReasonList.getSelectedRows();
		
		if(listSelectedReason != null && !listSelectedReason.isEmpty()){
			
			for(ClosingReason closingReason : listSelectedReason){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_CLOSING_REASON, closingReason.getName());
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
		getSynchronizer().getData(EnumDataSync.SYNC_CLOSING_REASON);		
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSync#getSynchronizer()
	 */
	@Override
	@SuppressWarnings("unchecked")
	public ISynchronizer<ClosingReason> getSynchronizer() {
		return (ISynchronizer<ClosingReason>) SynchronizerFactory
				.getInstance().getSynchronizer(EnumDataSync.SYNC_CLOSING_REASON);
	}
	

	/**
	 * @return the closingReasonList
	 */
	public ClosingReasonList getClosingReasonList() {
		return closingReasonList;
	}

	/**
	 * @param closingReasonList
	 *            the closingReasonList to set
	 */
	public void setClosingReasonList(ClosingReasonList closingReasonList) {
		this.closingReasonList = closingReasonList;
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

	/**
	 * @return the closingReason
	 */
	public ClosingReason getClosingReason() {
		return closingReason;
	}

	/**
	 * @param closingReason
	 *            the closingReason to set
	 */
	public void setClosingReason(ClosingReason closingReason) {
		this.closingReason = closingReason;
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
		logger.debug("Start import file for "+ReflectionUtil.toStringList(loadedData));
		
		List<ClosingReasonMappedClass> loadedDataClosingReason = (List<ClosingReasonMappedClass>) loadedData;


		for(ClosingReasonMappedClass closingReasonMapped : loadedDataClosingReason){
			ClosingReason closingReason = new ClosingReason();
			closingReason.setDescription(closingReasonMapped.getDescription());
			closingReason.setName(closingReasonMapped.getName());

			ClosingReasonType closingReasonType = HandlerLookupEjb.getClosingReasonTypeManager().getClosingReasonTypeByName(closingReasonMapped.getClosingReasonType());
			TaskType taskType = HandlerLookupEjb.getTaskTypeManager().getTaskTypeByName(closingReasonMapped.getTaskType());

			closingReason.setType(closingReasonType);
			closingReason.setParentTaskType(taskType);
			closingReason.setStatus(EnumStatus.ACTIVE);

			getSynchronizer().create(closingReason, EnumDataSync.SYNC_CLOSING_REASON);
		}		

		
		init();
			
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorImport#validateImport(java.util.List)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void validateImport(List<? extends MappedFileClassBase> loadedData) throws ValidationException {
		logger.debug("Start validateImport file for "+ReflectionUtil.toStringList(loadedData));
		
		List<ClosingReasonMappedClass> loadedDataClosingReason = (List<ClosingReasonMappedClass>) loadedData;
		

		
		for(ClosingReasonMappedClass closingReasonMapped : loadedDataClosingReason){
			
			Boolean existClosingReason = Boolean.FALSE;
			
			try {
				
				
				TaskType taskType = HandlerLookupEjb.getTaskTypeManager().getTaskTypeByName(closingReasonMapped.getTaskType());
				if(taskType == null){
					DetailError de = new DetailError();
					de.setCustomCodeError("message.error.fileTaskType.taskTypeCatgNoExist");
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(closingReasonMapped.getRowNumber(), closingReasonMapped.getTaskType());
					listValidations.add(de);
				}
				
				ClosingReasonType closingReasonType = HandlerLookupEjb.getClosingReasonTypeManager().getClosingReasonTypeByName(closingReasonMapped.getClosingReasonType());
				
				if(closingReasonType == null){
					DetailError de = new DetailError();
					de.setCustomCodeError("message.error.mandatory.file.closingreasontype");
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(closingReasonMapped.getRowNumber(), closingReasonMapped.getClosingReasonType());
					listValidations.add(de);
					
				} else {
					
					ClosingReason closingReason = new ClosingReason(closingReasonMapped.getName());
					closingReason.setType(closingReasonType);
					existClosingReason = HandlerLookupEjb.getClosingReasonManager().existName(closingReason);
					
					if (existClosingReason) {
						DetailError de = new DetailError();
						de.setCustomCodeError(KeyMessages.ERROR_FILE_CLOSING_REASON_EXISTS);
						de.setErrorType(EnumErrorType.CUSTOM);
						de.setParamsCodeError(closingReasonMapped.getRowNumber(), closingReasonMapped.getName());
						listValidations.add(de);
					}
					
				}
				
				
			} catch (BasePersistenceException e) {
				logger.error("Error error "+e.getMessage(), e);
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_QUERY_SKILL);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(closingReasonMapped.getRowNumber(), closingReasonMapped.getName());
				listValidations.add(de);
			}
		}
		
		if (!listValidations.isEmpty()) {
			throw new ValidationException("Error on validate rows of file", listValidations);
		}
		
	}

	@Override
	public String getFileConfiguration() {
		return EnumFileConfiguration.CLOSING_REASON_FILE_CONFIG.getNameFileConfig();
	}
}
