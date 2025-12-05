package com.millicom.rm.web.beans.async.job;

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
import com.millicom.rm.entity.async.Job;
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

public class AdminJobImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete, BehaviorEdit, BehaviorSave, Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(AdminJobImpl.class);

	/**
	 * 
	 */
	private JobList jobList;

	/**
	 * 
	 */
	private List<DetailError> listValidations;
	
	
	/**
	 * 
	 */
	private List<Job> jobListEdit;

	/**
	 * 
	 */
	private Job job;

	/**
	 * 
	 */
	private static final String ID_FIELD_NAME = "formAdminJobs:tableAdminJobs:%:outputName";
	
	/**
	 * 
	 */
	private static final String ID_FIELD_JOB_CLASS= "formAdminJobs:tableAdminJobs:%:outputJobClass";
	
	/**
	 * 
	 */
	private List<DetailValidationRequiredField> listRequiredFields= Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_NAME,"name"),
			new DetailValidationRequiredField(ID_FIELD_JOB_CLASS,"jobClass"));
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		job = new Job();
		job.setStatus(EnumStatus.ACTIVE);
		jobList = new JobList();		
		jobList.populateQueryParams(job);		
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		jobList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {		
		job = (Job)jobList.getObjNewRow().clone();		
		job.setStatus(EnumStatus.ACTIVE);
		jobList = new JobList();		
		jobList.populateQueryParams(job);
		return !jobList.isEmptyResultList();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();
		
		List<Job> listSelectedJobs = jobList.getSelectedRows();
		
		ResultMessage resultMessage = new ResultMessage();
		
		if(listSelectedJobs ==null || listSelectedJobs.isEmpty()){
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}
			
		for(Job selected: listSelectedJobs){
			
			String jobName= selected.getName();
			
			if(EnumStatus.INACTIVE.equals(selected.getStatus())){				
				resultMessage.addResultMessage(KeyMessages.ERROR_JOB_INACTIVE, jobName);
			}
		
			try {
				HandlerLookupEjb.getJobManager().markAsDisabled(selected);
			} catch (EntityWithRelationshipException e) {						
				logger.debug("The job can not be deleted, has information related", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_JOB_INFO_ASSOCIATED, jobName);
			}
			
			init();
			
			resultMessage.addResultMessage(KeyMessages.INFO_JOB_SUCCESS_DELETE, jobName);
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
			if (!jobListEdit.isEmpty()) {
				Integer modified = Integer.valueOf(jobListEdit.size());
				jobListEdit = HandlerLookupEjb.getJobManager().update(jobListEdit);
				init();
				return new ResultMessage(KeyMessages.INFO_JOB_SUCCESS_UPDATE,	new Object[] { modified });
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
		Collection<Job> modifiedRecords = jobList.getModifiedRecords();

		// Se comprueba que se las actividades no esten vacias
		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {
			
			jobListEdit = new ArrayList<Job>(modifiedRecords);
			
			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();
			
			//se obtienen los registros modificados para validar campos requeridos
			for (Job job : jobListEdit) {
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(job);
				cre.setRequiredFieldsNameList(listRequiredFields);
				requiredFields.add(cre);
			}
			
			//se validan los campos requeridos de los registros modificados
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));
			
			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			for (Job jobValidation : jobListEdit) {				
				Boolean existName = Boolean.FALSE;

				try {
					existName = HandlerLookupEjb.getJobManager().existJob(jobValidation);
				} catch (BasePersistenceException e) {
					logger.error("Error validating edit", e);
					throw new ValidationException("Error validating action edit");
				}

				if (existName) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_JOB_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(jobValidation,ID_FIELD_NAME));
					listValidations.add(de);
				}
			}

		} else {
			jobListEdit = new ArrayList<Job>();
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
		job = jobList.getNewRecord();

		if (job != null && listValidations.isEmpty()) {			
			job = HandlerLookupEjb.getJobManager().persist(job);
			String jobName = job.getName();			
			init();
			
			// Se retorna mensaje de exito
			return new ResultMessage(KeyMessages.INFO_JOB_SUCCESS_PERSIST, jobName);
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
		
		job = jobList.getNewRecord();

		if (job != null) {
		
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(job, listRequiredFields));
			
			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}
			
			if (!RMUtil.getInstance().isValidAlphanumeric(job.getName())) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(job, ID_FIELD_NAME));
				listValidations.add(de);
			} else {
				
				Boolean existJob = Boolean.FALSE;

				try {
					existJob= HandlerLookupEjb.getJobManager().existJob(job);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action save", e);
					throw new ValidationException("Error validating action save");
				}	
				
				if (existJob) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_JOB_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(job, ID_FIELD_NAME));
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
		job = jobList.getNewRecord();
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(job != null){		
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_JOB, job.getName());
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
		
		if(jobListEdit != null && !jobListEdit.isEmpty()){
			
			for(Job job : jobListEdit){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_JOB, job.getName());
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
		
		List<Job> listSelectedJobs = jobList.getSelectedRows();
		
		if(listSelectedJobs != null && !listSelectedJobs.isEmpty()){
			
			for(Job job : listSelectedJobs){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_JOB, job.getName());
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
	public JobList getJobList() {
		return jobList;
	}

	/**
	 * @param jobList
	 */
	public void setJobList(JobList jobList) {
		this.jobList = jobList;
	}

	/**
	 * @return
	 */
	public Job getJob() {
		return job;
	}

	/**
	 * @param job
	 */
	public void setJob(Job job) {
		this.job = job;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init();		
	}
}
