package com.millicom.rm.web.beans.business.taskerror;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.RequiredFieldEntity;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.business.TaskError;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSearch;

/**
 * @author stefanini
 *
 */
public class AdminTaskErrorImpl implements BehaviorGlobal, BehaviorEdit, BehaviorSearch,BehaviorClear, Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The listValidations
	 */
	private List<DetailError> listValidations;

	/**
	 * The taskError
	 */
	private TaskErrorList taskErrorList;
	
	/**
	 * 
	 */
	private List<TaskError> taskErrorListEdit;

	/**
	 * 
	 */
	private static final String ID_FIELD_STATUS_ERROR = "formTaskError:tableTaskError:%:outputStatusError";
	
	/**
	 * The taskError
	 */
	private TaskError taskError;
	
	/**
	 * The listRequiredFields
	 */
	private List<DetailValidationRequiredField> listRequiredFields= Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_STATUS_ERROR,"statusError"));
	

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		taskError = new TaskError();
		taskError.setStatus(EnumStatus.ACTIVE);
		taskErrorList = new TaskErrorList();
		taskErrorList.populateQueryParams(taskError);
		listValidations = new ArrayList<DetailError>();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		taskErrorList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		taskError = (TaskError)taskErrorList.getObjNewRow().clone();		
		taskError.setStatus(EnumStatus.ACTIVE);
		taskErrorList = new TaskErrorList();		
		taskErrorList.populateQueryParams(taskError);
		// Se revisa si la consulta arrojo algun resultado
		return !taskErrorList.isEmptyResultList();		
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#edit()
	 */
	@Override
	public ResultMessage edit() throws BaseException {
		if (listValidations.isEmpty()) {

			if (!taskErrorListEdit.isEmpty()) {
				Integer modified = Integer.valueOf(taskErrorListEdit.size());
				taskErrorListEdit = HandlerLookupEjb.getTaskErrorManager().update(taskErrorListEdit);
				return new ResultMessage(KeyMessages.INFO_TASK_ERROR_SUCCESS_UPDATE, new Object[] { modified });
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

		Collection<TaskError> modifiedRecords = taskErrorList.getModifiedRecords();
		
		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {

			taskErrorListEdit = new ArrayList<TaskError>(modifiedRecords);
			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();			
			
			for (TaskError taskError : taskErrorListEdit) {
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(taskError);
				cre.setRequiredFieldsNameList(listRequiredFields);
				requiredFields.add(cre);
			}

			// se validan los campos requeridos de los registros modificados
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));
		} else {
			taskErrorListEdit = new ArrayList<TaskError>();
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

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
	 * @return the taskErrorList
	 */
	public TaskErrorList getTaskErrorList() {
		return taskErrorList;
	}

	/**
	 * @param taskErrorList the taskErrorList to set
	 */
	public void setTaskErrorList(TaskErrorList taskErrorList) {
		this.taskErrorList = taskErrorList;
	}

	/**
	 * @return the taskError
	 */
	public TaskError getTaskError() {
		return taskError;
	}

	/**
	 * @param taskError the taskError to set
	 */
	public void setTaskError(TaskError taskError) {
		this.taskError = taskError;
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
	public List<TaskError> getTaskErrorListEdit() {
		return taskErrorListEdit;
	}

	/**
	 * @param taskErrorListEdit
	 */
	public void setTaskErrorListEdit(List<TaskError> taskErrorListEdit) {
		this.taskErrorListEdit = taskErrorListEdit;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(taskErrorListEdit != null && !taskErrorListEdit.isEmpty()){
			
			for(com.millicom.rm.entity.business.TaskError taskError : taskErrorListEdit){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_TASK_ERROR, taskError.getTaskNumber());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		
		return messageConfirmation.toString();
	}
	
	/**
	 * 
	 * @return
	 */
	public void viewDetail(TaskError taskError) {
		this.taskError = taskError;
	}	

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init();		
	}
}
