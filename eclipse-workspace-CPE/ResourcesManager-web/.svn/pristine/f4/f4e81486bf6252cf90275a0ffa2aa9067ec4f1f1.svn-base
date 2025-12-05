package com.millicom.rm.web.beans.business.tasktypecategory;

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
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.mappedclass.TaskTypeCatgMappedClass;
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
public class AdminTaskTypeCategoryImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete,
		BehaviorEdit, BehaviorSave, BehaviorSync, BehaviorImport, Serializable {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The taskTypeCategory attribute
	 */
	private TaskTypeCategory taskTypeCategory;

	/**
	 * The taskTypeCategoryList attribute
	 */
	private TaskTypeCategoryList taskTypeCategoryList;

	/**
	 * The taskTypeCategoryEditList attribute
	 */
	private List<TaskTypeCategory> taskTypeCategoryListEdit;

	/**
	 * The listValidations attribute
	 */
	private List<DetailError> listValidations;

	/**
	 * The logger attribute
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(AdminTaskTypeCategoryImpl.class);

	/**
	 * The ID_INPUT_NAME attribute
	 */
	private static final String ID_FIELD_INPUT_NAME = "formAdminTaskTypeCategories:tableAdminTaskTypeCategories:%:outputName";

	/**
	 * The listRequiredFields attribute
	 */
	private List<DetailValidationRequiredField> listRequiredFields = Arrays.asList(new DetailValidationRequiredField(
			ID_FIELD_INPUT_NAME, "name"));

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		taskTypeCategory = new TaskTypeCategory();
		taskTypeCategory.setStatus(EnumStatus.ACTIVE);
		taskTypeCategoryList = new TaskTypeCategoryList();
		taskTypeCategoryList.populateQueryParams(taskTypeCategory);
		listValidations = new ArrayList<DetailError>();			
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		taskTypeCategoryList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		taskTypeCategory = (TaskTypeCategory) taskTypeCategoryList.getObjNewRow().clone();
		taskTypeCategory.setStatus(EnumStatus.ACTIVE);
		taskTypeCategoryList = new TaskTypeCategoryList();
		taskTypeCategoryList.populateQueryParams(taskTypeCategory);
		return !taskTypeCategoryList.isEmptyResultList();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();

		List<TaskTypeCategory> selectedTaskTypeCategoryList = taskTypeCategoryList.getSelectedRows();

		ResultMessage resultMessage = new ResultMessage();

		if (selectedTaskTypeCategoryList == null || selectedTaskTypeCategoryList.isEmpty()) {
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}

		for (TaskTypeCategory selected : selectedTaskTypeCategoryList) {

			String name = selected.getName();

			if (EnumStatus.INACTIVE.equals(selected.getStatus())) {
				resultMessage.addResultMessage(KeyMessages.ERROR_TASK_TYPE_CATG_INACTIVE, name);
			}

			try {
				getSynchronizer().delete(selected, EnumDataSync.SYNC_TASK_TYPE_CATEGORY);
			} catch (EntityWithRelationshipException e) {
				logger.debug("The task type category can not be deleted, has information related", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_CLOSE_REASON_INFO_ASSOCIATED, name);
			}

			

			resultMessage.addResultMessage(KeyMessages.INFO_TASK_TYPE_CATG_SUCCESS_DELETE, name);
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

			if (!taskTypeCategoryListEdit.isEmpty()) {

				Integer modified = Integer.valueOf(taskTypeCategoryListEdit.size());

				getSynchronizer().edit(taskTypeCategoryListEdit, EnumDataSync.SYNC_TASK_TYPE_CATEGORY);

				init();
				return new ResultMessage(KeyMessages.INFO_TASK_TYPE_CATG_SUCCESS_UPDATE, new Object[] { modified });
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
		Collection<TaskTypeCategory> modifiedRecords = taskTypeCategoryList.getModifiedRecords();

		// Se comprueba que se las actividades no esten vacias
		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {

			taskTypeCategoryListEdit = new ArrayList<TaskTypeCategory>(modifiedRecords);

			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();

			// se obtienen los registros modificados para validar campos
			// requeridos
			for (TaskTypeCategory taskTypeCategory : taskTypeCategoryListEdit) {
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(taskTypeCategory);
				cre.setRequiredFieldsNameList(listRequiredFields);
				requiredFields.add(cre);
			}

			// se validan los campos requeridos de los registros modificados
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			for (TaskTypeCategory taskTypeCategoryValidation : taskTypeCategoryListEdit) {
				Boolean existName = Boolean.FALSE;

				try {
					existName = HandlerLookupEjb.getTaskTypeCategoryManager().existTaskTypeCategory(
							taskTypeCategoryValidation);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action edit", e);
					throw new ValidationException("Error validating action edit");
				}

				if (existName) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_TASK_TYPE_CATG_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(taskTypeCategoryValidation,
							ID_FIELD_INPUT_NAME));
					listValidations.add(de);
				}
			}
		} else {
			taskTypeCategoryListEdit = new ArrayList<TaskTypeCategory>();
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

		taskTypeCategory = taskTypeCategoryList.getNewRecord();

		if (taskTypeCategory != null && listValidations.isEmpty()) {
			taskTypeCategory.setStatus(EnumStatus.ACTIVE);
			taskTypeCategory.setKey(null);
			taskTypeCategory.setRevision(null);
			
			getSynchronizer().create(taskTypeCategory, EnumDataSync.SYNC_TASK_TYPE_CATEGORY);

			String name = taskTypeCategory.getName();
			
			init();
			return new ResultMessage(KeyMessages.INFO_TASK_TYPE_CATG_SUCCESS_PERSIST, name);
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

		taskTypeCategory = taskTypeCategoryList.getNewRecord();

		if (taskTypeCategory != null) {

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(taskTypeCategory,
					listRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			if (!RMUtil.getInstance().isValidAlphanumeric(taskTypeCategory.getName())) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(taskTypeCategory, ID_FIELD_INPUT_NAME));
				listValidations.add(de);
			} else {

				Boolean existName = Boolean.FALSE;

				try {
					existName = HandlerLookupEjb.getTaskTypeCategoryManager().existTaskTypeCategory(
							taskTypeCategory);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action save", e);
					throw new ValidationException("Error validating action save");
				}

				if (existName) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_TASK_TYPE_CATG_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields
							.getIdField(taskTypeCategory, ID_FIELD_INPUT_NAME));
					listValidations.add(de);
				}
			}
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#preConfirmationSave()
	 */
	@Override
	public String preConfirmationSave() {
		taskTypeCategory = taskTypeCategoryList.getNewRecord();

		StringBuilder messageConfirmation = new StringBuilder();

		if (taskTypeCategory != null) {
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_TASK_TYPE_CATG,
					taskTypeCategory.getName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}

		return messageConfirmation.toString();

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {

		StringBuilder messageConfirmation = new StringBuilder();

		if (taskTypeCategoryListEdit != null && !taskTypeCategoryListEdit.isEmpty()) {

			for (TaskTypeCategory taskTypeCategory : taskTypeCategoryListEdit) {
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_TASK_TYPE_CATG,
						taskTypeCategory.getName());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}

		return messageConfirmation.toString();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorDelete#preConfirmationDelete()
	 */
	@Override
	public String preConfirmationDelete() {

		StringBuilder messageConfirmation = new StringBuilder();

		List<TaskTypeCategory> listSelectedTaskTypeCatg = taskTypeCategoryList.getSelectedRows();

		if (listSelectedTaskTypeCatg != null && !listSelectedTaskTypeCatg.isEmpty()) {

			for (TaskTypeCategory taskTypeCategory : listSelectedTaskTypeCatg) {
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_TASK_TYPE_CATG,
						taskTypeCategory.getName());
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
		getSynchronizer().getData(EnumDataSync.SYNC_TASK_TYPE_CATEGORY);
		
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSync#getSynchronizer()
	 */
	@Override
	@SuppressWarnings("unchecked")
	public ISynchronizer<TaskTypeCategory> getSynchronizer() {
		return (ISynchronizer<TaskTypeCategory>) SynchronizerFactory
				.getInstance().getSynchronizer(EnumDataSync.SYNC_TASK_TYPE_CATEGORY);	
	}

	/**
	 * @return the taskTypeCategory
	 */
	public TaskTypeCategory getTaskTypeCategory() {
		return taskTypeCategory;
	}

	/**
	 * @param taskTypeCategory
	 *            the taskTypeCategory to set
	 */
	public void setTaskTypeCategory(TaskTypeCategory taskTypeCategory) {
		this.taskTypeCategory = taskTypeCategory;
	}

	/**
	 * @return the taskTypeCategoryList
	 */
	public TaskTypeCategoryList getTaskTypeCategoryList() {
		return taskTypeCategoryList;
	}

	/**
	 * @param taskTypeCategoryList
	 *            the taskTypeCategoryList to set
	 */
	public void setTaskTypeCategoryList(TaskTypeCategoryList taskTypeCategoryList) {
		this.taskTypeCategoryList = taskTypeCategoryList;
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

	/*
	 * (non-Javadoc)
	 * 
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
		
		List<TaskTypeCatgMappedClass> loadedDataTaskTypeCatg = (List<TaskTypeCatgMappedClass>) loadedData;
		
		for(TaskTypeCatgMappedClass taskTypeCatgMapped : loadedDataTaskTypeCatg){
			TaskTypeCategory taskTypeCategory = new TaskTypeCategory();
			taskTypeCategory.setName(taskTypeCatgMapped.getName());
			taskTypeCategory.setStatus(EnumStatus.ACTIVE);
			taskTypeCategory.setKey(null);
			taskTypeCategory.setRevision(null);
			
			getSynchronizer().create(taskTypeCategory, EnumDataSync.SYNC_TASK_TYPE_CATEGORY);
			
		}		
		
		init();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorImport#validateImport(java.util.List)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void validateImport(List<? extends MappedFileClassBase> loadedData) throws ValidationException {
		
		List<TaskTypeCatgMappedClass> loadedDataTaskTypeCatg = (List<TaskTypeCatgMappedClass>) loadedData;
		
		for(TaskTypeCatgMappedClass taskTypeCatgMapped : loadedDataTaskTypeCatg){
		
			Boolean existTaskTypeCatg = Boolean.FALSE;
			
			try {
				TaskTypeCategory taskTypeCatg = new TaskTypeCategory(taskTypeCatgMapped.getName());
				existTaskTypeCatg = HandlerLookupEjb.getTaskTypeCategoryManager().existTaskTypeCategory(taskTypeCatg);
				
				if (existTaskTypeCatg) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_FILE_TASK_TYPE_CATG_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(taskTypeCatgMapped.getRowNumber());
					listValidations.add(de);
				}
				
			} catch (BasePersistenceException e) {
				logger.error("Error query task type category", e);
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_QUERY_TASK_TYPE_CATG);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(taskTypeCatgMapped.getRowNumber(), taskTypeCatgMapped.getName());
				listValidations.add(de);
			}
		}
		
		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorImport#getFileConfiguration()
	 */
	@Override
	public String getFileConfiguration() {
		return EnumFileConfiguration.TASK_TYPE_CATG_FILE_CONFIG.getNameFileConfig();
	}

	
}
