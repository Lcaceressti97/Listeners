package com.millicom.rm.web.beans.async.jobparam;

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
import com.millicom.rm.entity.async.JobBatch;
import com.millicom.rm.entity.async.JobParameter;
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
public class AdminJobParameterImpl implements BehaviorGlobal, BehaviorEdit, BehaviorSearch, BehaviorClear, BehaviorDelete, BehaviorSave, Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The listValidations
	 */
	private List<DetailError> listValidations;

	/**
	 * The jobParameter
	 */
	private JobParameterList jobParameterList;
	
	/**
	 * 
	 */
	private List<JobParameter> jobParameterListEdit;
	
	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(AdminJobParameterImpl.class);

	/**
	 * 
	 */
	private static final String ID_FIELD_NAME = "formAdminJobParameters:tableAdminJobParameters:%:outputName";

	/**
	 * 
	 */
	private static final String ID_FIELD_VALUE = "formAdminJobParameters:tableAdminJobParameters:%:outputValue";
	
	/**
	 * The jobParameter
	 */
	private JobParameter jobParameter;
	
	/**
	 * 
	 */
	private JobBatch jobBatch;
	
	/**
	 * The listRequiredFields
	 */
	private List<DetailValidationRequiredField> listRequiredFields= Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_NAME,"name"),
			new DetailValidationRequiredField(ID_FIELD_VALUE,"value"));
	

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {		
	}
	
	/**
	 * @param job
	 */
	public void init(JobBatch jobBatch) throws BaseException{
		this.jobBatch = jobBatch;
		jobParameter = new JobParameter();
		jobParameter.setStatus(EnumStatus.ACTIVE);
		jobParameter.setJobBatch(jobBatch);
		jobParameterList = new JobParameterList();
		jobParameterList.populateQueryParams(jobParameter);
		listValidations = new ArrayList<DetailError>();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		jobParameterList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		jobParameter = (JobParameter)jobParameterList.getObjNewRow().clone();		
		jobParameter.setStatus(EnumStatus.ACTIVE);
		jobParameter.setJobBatch(jobBatch);
		jobParameterList = new JobParameterList();		
		jobParameterList.populateQueryParams(jobParameter);
		return !jobParameterList.isEmptyResultList();		
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#edit()
	 */
	@Override
	public ResultMessage edit() throws BaseException {
		if (listValidations.isEmpty()) {

			if (!jobParameterListEdit.isEmpty()) {
				Integer modified = Integer.valueOf(jobParameterListEdit.size());
				jobParameterListEdit = HandlerLookupEjb.getJobParameterManager().update(jobParameterListEdit);
				return new ResultMessage(KeyMessages.INFO_JOB_PARAM_SUCCESS_UPDATE, new Object[] { modified });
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
		jobParameter = jobParameterList.getNewRecord();

		if (jobParameter != null && listValidations.isEmpty()) {
			jobParameter.setJobBatch(jobBatch);
			jobParameter = HandlerLookupEjb.getJobParameterManager().persist(jobParameter);
			String jobParametername = jobParameter.getName();			
			init(jobBatch);
			
			return new ResultMessage(KeyMessages.INFO_JOB_PARAM_SUCCESS_PERSIST, jobParametername);
		}
		return null;
	}
	
	/**
	 * @throws ValidationException
	 */
	@Override
	public void validateSave() throws ValidationException {

		listValidations = new ArrayList<DetailError>();
		
		jobParameter = jobParameterList.getNewRecord();

		if (jobParameter != null) {
			
			jobParameter.setJobBatch(jobBatch);
		
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(jobParameter, listRequiredFields));
			
			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}
			
			if (!RMUtil.getInstance().isValidAlphanumeric(jobParameter.getName())) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(jobParameter, ID_FIELD_NAME));
				listValidations.add(de);
			} else {
				
				Boolean existJobParameter = Boolean.FALSE;

				try {
					existJobParameter= HandlerLookupEjb.getJobParameterManager().existJobParameter(jobParameter);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action save", e);
					throw new ValidationException("Error validating action save");
				}	
				
				if (existJobParameter) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_JOB_PARAM_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(jobParameter, ID_FIELD_NAME));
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

		Collection<JobParameter> modifiedRecords = jobParameterList.getModifiedRecords();
		
		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {
			jobParameterListEdit = new ArrayList<JobParameter>(modifiedRecords);
			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();			
			
			for (JobParameter jobParameter : jobParameterListEdit) {
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(jobParameter);
				cre.setRequiredFieldsNameList(listRequiredFields);
				requiredFields.add(cre);
			}

			// se validan los campos requeridos de los registros modificados
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			for (JobParameter jobParameter : jobParameterListEdit) {
				Boolean existItem = Boolean.FALSE;
				
				jobParameter.setJobBatch(jobBatch);

				try {
					existItem = HandlerLookupEjb.getJobParameterManager().existJobParameter(jobParameter);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action edit", e);
					throw new ValidationException("Error validating action edit");
				}

				if(existItem) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_JOB_PARAM_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(jobParameter, ID_FIELD_NAME));
					listValidations.add(de);
				}
			}

		} else {
			jobParameterListEdit = new ArrayList<JobParameter>();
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
		
		List<JobParameter> listSelectedJobParameters = jobParameterList.getSelectedRows();
		
		ResultMessage resultMessage = new ResultMessage();
		
		if(listSelectedJobParameters ==null || listSelectedJobParameters.isEmpty()){
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}
			
		for(JobParameter selected: listSelectedJobParameters){
			
			String jobParametername= selected.getName();
			
			if(EnumStatus.INACTIVE.equals(selected.getStatus())){				
				resultMessage.addResultMessage(KeyMessages.ERROR_JOB_PARAM_INACTIVE, jobParametername);
			}
		
			try {
				HandlerLookupEjb.getJobParameterManager().markAsDisabled(selected);
			} catch (EntityWithRelationshipException e) {						
				logger.debug("The jobParameter can not be deleted, has information related", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_JOB_PARAM_INFO_ASSOCIATED, jobParametername);
			}
			
			init(jobBatch);
			
			resultMessage.addResultMessage(KeyMessages.INFO_JOB_PARAM_SUCCESS_DELETE, jobParametername);
		}
		
		return resultMessage;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(jobParameterListEdit != null && !jobParameterListEdit.isEmpty()){
			
			for(JobParameter jobParameter : jobParameterListEdit){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_JOB_PARAM, jobParameter.getName());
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
		jobParameter = jobParameterList.getNewRecord();
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(jobParameter != null){		
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_JOB_PARAM, jobParameter.getName());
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
		
		List<JobParameter> listSelectedJobParameters = jobParameterList.getSelectedRows();
		
		if(listSelectedJobParameters != null && !listSelectedJobParameters.isEmpty()){
			
			for(JobParameter jobParameter : listSelectedJobParameters){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_JOB_PARAM, jobParameter.getName());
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
	 * @return the jobParameterList
	 */
	public JobParameterList getJobParameterList() {
		return jobParameterList;
	}

	/**
	 * @param jobParameterList the jobParameterList to set
	 */
	public void setJobParameterList(JobParameterList jobParameterList) {
		this.jobParameterList = jobParameterList;
	}

	/**
	 * @return the jobParameter
	 */
	public JobParameter getJobParameter() {
		return jobParameter;
	}

	/**
	 * @param jobParameter the jobParameter to set
	 */
	public void setJobParameter(JobParameter jobParameter) {
		this.jobParameter = jobParameter;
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
	public List<JobParameter> getJobParameterListEdit() {
		return jobParameterListEdit;
	}

	/**
	 * @param jobParameterListEdit
	 */
	public void setJobParameterListEdit(List<JobParameter> jobParameterListEdit) {
		this.jobParameterListEdit = jobParameterListEdit;
	}

	/**
	 * @return
	 */
	public JobBatch getJobBatch() {
		return jobBatch;
	}

	/**
	 * @param jobBatch
	 */
	public void setJobBatch(JobBatch jobBatch) {
		this.jobBatch = jobBatch;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init(jobBatch);		
	}
}
