package com.millicom.rm.web.beans.async.jobgroup;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.primefaces.model.DualListModel;

import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumExecutionStatus;
import com.millicom.rm.api.enums.EnumExecutionType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.exceptions.JobExecutionException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.CronUtil;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.async.Job;
import com.millicom.rm.entity.async.JobBatch;
import com.millicom.rm.entity.async.JobGroup;
import com.millicom.rm.entity.async.JobParameter;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorDelete;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorForward;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

/**
 * @author gquinones
 *
 */

public class JobSchedulingImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete, BehaviorEdit,
		BehaviorSave, BehaviorForward, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(JobSchedulingImpl.class);

	/**
	 * 
	 */
	private JobGroupList jobGroupList;

	/**
	 * 
	 */
	private List<DetailError> listValidations;

	/**
	 * 
	 */
	private List<Job> jobOriginalList;

	/**
	 * 
	 */
	private DualListModel<Job> jobDualList;

	/**
	 * 
	 */
	private JobGroup jobGroup;
	
	/**
	 * 
	 */
	private Date minDate;
	
	/**
	 * 
	 */
	private static final String ID_FIELD_NAME = "formJobGroup:inputName";

	/**
	 * 
	 */
	private static final String ID_FIELD_EXECUTION_TYPE = "formJobGroup:inputExecutionType";

	/**
	 * 
	 */
	private static final String ID_FIELD_MEASURE_TIME = "formJobGroup:inputMeasureTime";

	/**
	 * 
	 */
	private static final String ID_FIELD_TIME_VALUE = "formJobGroup:inputTimeValue";

	/**
	 * 
	 */
	private static final String ID_FIELD_CRON = "formJobGroup:inputCron";

	/**
	 * 
	 */
	private static final String ID_FIELD_PLANNED_START_DATE = "formJobGroup:inputPlannedStartDate";
	
	/**
	 * 
	 */
	private static final String PAGE_JOB_GROUP_FORM = "jobGroupForm.xhtml";
	
	/**
	 * 
	 */
	private static final String PAGE_JOB_SCHEDULING = "jobScheduling.xhtml";

	/**
	 * 
	 */
	private List<DetailValidationRequiredField> listRequiredFields = Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_NAME, "name"), 
			new DetailValidationRequiredField(ID_FIELD_EXECUTION_TYPE, "executionType"));

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		jobGroup = new JobGroup();
		jobGroup.setStatus(EnumStatus.ACTIVE);
		jobGroupList = new JobGroupList();
		jobGroupList.populateQueryParams(jobGroup);
		listValidations = new ArrayList<DetailError>();
		jobOriginalList = new ArrayList<Job>();
		jobDualList = new DualListModel<Job>(new ArrayList<Job>(), new ArrayList<Job>());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		jobGroupList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		jobGroup = (JobGroup) jobGroupList.getObjNewRow().clone();
		jobGroup.setStatus(EnumStatus.ACTIVE);
		jobGroupList = new JobGroupList();
		jobGroupList.populateQueryParams(jobGroup);
		return !jobGroupList.isEmptyResultList();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();

		List<JobGroup> listSelectedJobGroups = jobGroupList.getSelectedRows();

		ResultMessage resultMessage = new ResultMessage();

		if (listSelectedJobGroups == null || listSelectedJobGroups.isEmpty()) {
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}

		for (JobGroup selected : listSelectedJobGroups) {

			String name = selected.getName();

			if (EnumStatus.INACTIVE.equals(selected.getStatus())) {
				resultMessage.addResultMessage(KeyMessages.ERROR_JOB_GROUP_INACTIVE, name);
			}

			if (EnumExecutionStatus.SCHEDULED.equals(selected.getExecutionStatus())) {
				resultMessage.addResultMessage(KeyMessages.ERROR_DELETE_JOB_GROUP_SCHEDULED, name);
				continue;
			}

			try {
				HandlerLookupEjb.getJobGroupManager().markAsDisabled(selected);
			} catch (EntityWithRelationshipException e) {
				logger.debug("The jobGroup can not be deleted, has information related", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_JOB_GROUP_INFO_ASSOCIATED, name);
			}

			init();

			resultMessage.addResultMessage(KeyMessages.INFO_JOB_GROUP_SUCCESS_DELETE, name);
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

		if (listValidations.isEmpty() && jobGroup.getId() != null) {
			jobGroup = HandlerLookupEjb.getJobGroupManager().update(jobGroup);
			String name = jobGroup.getName();
			init();
			return new ResultMessage(KeyMessages.INFO_JOB_GROUP_SUCCESS_UPDATE, name);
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
		
		List<DetailValidationRequiredField> detailRequiredFields = new ArrayList<DetailValidationRequiredField>();

		if (jobGroup != null && jobGroup.getId() != null) {
			
			if (jobGroup.getExecutionType() != null) {
				
				if (EnumExecutionType.PERIODIC.equals(jobGroup.getExecutionType())) {
					detailRequiredFields.add(new DetailValidationRequiredField(ID_FIELD_MEASURE_TIME, "measureTime"));
					detailRequiredFields.add(new DetailValidationRequiredField(ID_FIELD_TIME_VALUE, "timeValue"));

				} else if (EnumExecutionType.CRON.equals(jobGroup.getExecutionType())) {
					detailRequiredFields.add(new DetailValidationRequiredField(ID_FIELD_CRON, "cron"));
				
				} else if(jobGroup.getPlannedEndDate() != null){
					detailRequiredFields.add(new DetailValidationRequiredField(ID_FIELD_PLANNED_START_DATE, "plannedStartDate"));
				}
			}
			
			detailRequiredFields.addAll(listRequiredFields);

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(jobGroup,
					detailRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			if (!RMUtil.getInstance().isValidAlphanumeric(jobGroup.getName())) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(jobGroup, ID_FIELD_NAME));
				listValidations.add(de);
			} else {

				Boolean existName = Boolean.FALSE;

				try {
					existName = HandlerLookupEjb.getJobGroupManager().existJobGroup(jobGroup.getName(), jobGroup.getId());
				} catch (BasePersistenceException e) {
					logger.error("Error validating action edit", e);
					throw new ValidationException("Error validating action edit");
				}

				if (existName) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_JOB_GROUP_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(jobGroup, ID_FIELD_NAME));
					listValidations.add(de);
				}
				
				if(jobGroup.getPlannedStartDate()!=null && jobGroup.getPlannedEndDate()!=null){
					if(jobGroup.getPlannedEndDate().compareTo(jobGroup.getPlannedStartDate()) == -1){
						DetailError de = new DetailError();
						de.setCustomCodeError(KeyMessages.ERROR_JOB_GROUP_DATE_START_HIGHER);
						de.setErrorType(EnumErrorType.CUSTOM);
						de.setIdFieldError(HandlerValidationFormFields.getIdField(jobGroup, ID_FIELD_PLANNED_START_DATE));
						listValidations.add(de);
					}
				}
				if(jobGroup.getCron() != null && !"".equals(jobGroup.getCron())){
					if(!CronUtil.getInstance().isValidExpressionCron(jobGroup.getCron())){
						DetailError de = new DetailError();
						de.setCustomCodeError(KeyMessages.ERROR_JOB_GROUP_INVALID_CRON);
						de.setErrorType(EnumErrorType.CUSTOM);
						de.setIdFieldError(HandlerValidationFormFields.getIdField(jobGroup, ID_FIELD_CRON));
						listValidations.add(de);
					}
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
	 * @see com.millicom.rm.web.common.BehaviorSave#save()
	 */
	@Override
	public ResultMessage save() throws BaseException {

		if (jobGroup != null && jobGroup.getId() == null && listValidations.isEmpty()) {
			
			
			jobGroup.setExecutionStatus(EnumExecutionStatus.REGISTERED);
			jobGroup = HandlerLookupEjb.getJobGroupManager().persist(jobGroup);
			String name = jobGroup.getName();

			init();

			// Se retorna mensaje de exito
			return new ResultMessage(KeyMessages.INFO_JOB_GROUP_SUCCESS_PERSIST, name);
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
		
		List<DetailValidationRequiredField> detailRequiredFields = new ArrayList<DetailValidationRequiredField>();
		
		if (jobGroup != null && jobGroup.getId() == null) {
			
			if (jobGroup.getExecutionType() != null) {
				
				if (EnumExecutionType.PERIODIC.equals(jobGroup.getExecutionType())) {
					detailRequiredFields.add(new DetailValidationRequiredField(ID_FIELD_MEASURE_TIME, "measureTime"));
					detailRequiredFields.add(new DetailValidationRequiredField(ID_FIELD_TIME_VALUE, "timeValue"));

				} else if (EnumExecutionType.CRON.equals(jobGroup.getExecutionType())) {
					detailRequiredFields.add(new DetailValidationRequiredField(ID_FIELD_CRON, "cron"));
				
				} else if(jobGroup.getPlannedEndDate() != null){
					detailRequiredFields.add(new DetailValidationRequiredField(ID_FIELD_PLANNED_START_DATE, "plannedStartDate"));
				}
			}
			
			detailRequiredFields.addAll(listRequiredFields);

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(jobGroup,
					detailRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			if (!RMUtil.getInstance().isValidAlphanumeric(jobGroup.getName())) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(jobGroup, ID_FIELD_NAME));
				listValidations.add(de);
			} else {

				Boolean existName = Boolean.FALSE;

				try {
					existName = HandlerLookupEjb.getJobGroupManager().existJobGroup(jobGroup.getName());
				} catch (BasePersistenceException e) {
					logger.error("Error validating action edit", e);
					throw new ValidationException("Error validating action edit");
				}

				if (existName) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_JOB_GROUP_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(jobGroup, ID_FIELD_NAME));
					listValidations.add(de);
				}
				
				if(jobGroup.getPlannedStartDate()!=null && jobGroup.getPlannedEndDate()!=null){
					if(jobGroup.getPlannedEndDate().compareTo(jobGroup.getPlannedStartDate()) == -1){
						DetailError de = new DetailError();
						de.setCustomCodeError(KeyMessages.ERROR_JOB_GROUP_DATE_START_HIGHER);
						de.setErrorType(EnumErrorType.CUSTOM);
						de.setIdFieldError(HandlerValidationFormFields.getIdField(jobGroup, ID_FIELD_PLANNED_START_DATE));
						listValidations.add(de);
					}
				}
				if(jobGroup.getCron() != null && !"".equals(jobGroup.getCron())){
					if(!CronUtil.getInstance().isValidExpressionCron(jobGroup.getCron())){
						DetailError de = new DetailError();
						de.setCustomCodeError(KeyMessages.ERROR_JOB_GROUP_INVALID_CRON);
						de.setErrorType(EnumErrorType.CUSTOM);
						de.setIdFieldError(HandlerValidationFormFields.getIdField(jobGroup, ID_FIELD_CRON));
						listValidations.add(de);
					}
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

		StringBuilder messageConfirmation = new StringBuilder();

		if (jobGroup != null) {
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_JOB_GROUP,
					jobGroup.getName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}
		setFocus(ID_FIELD_NAME);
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

		if (jobGroup != null && jobGroup.getId() != null) {
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_JOB_GROUP,
					jobGroup.getName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}
		setFocus(ID_FIELD_NAME);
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

		List<JobGroup> listSelectedJobGroups = jobGroupList.getSelectedRows();

		if (listSelectedJobGroups != null && !listSelectedJobGroups.isEmpty()) {

			for (JobGroup jobGroup : listSelectedJobGroups) {
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_JOB_GROUP,
						jobGroup.getName());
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
	 * @see com.millicom.rm.web.common.BehaviorForward#forwardCreate()
	 */
	@Override
	public String forwardCreate() throws BaseException {
		jobGroup = new JobGroup();
		jobGroup.setStatus(EnumStatus.ACTIVE);
		setFocus(ID_FIELD_NAME);
		return PAGE_JOB_GROUP_FORM;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorForward#forwardEdit()
	 */
	@Override
	public String forwardEdit() throws BaseException {
		jobGroup = jobGroupList.getSelectedRows().get(0);
		setFocus(ID_FIELD_NAME);
		return PAGE_JOB_GROUP_FORM;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorForward#forwardCancel()
	 */
	@Override
	public String forwardBack() throws BaseException {
		jobGroup = new JobGroup();
		jobGroupList.getSelectedRows().addAll(new ArrayList<JobGroup>());
		return PAGE_JOB_SCHEDULING;
	}
	
	/**
	 * @param idCampo
	 */
	public void setFocus(String idCampo) {
		FacesUtil.setVariableSesion(SessionVariable.FIELD_FOCUS, idCampo);
	}

	/**
	 * @throws BasePersistenceException
	 * 
	 */
	@SuppressWarnings("unchecked")
	public void initAssignJob(JobGroup jobGroup) throws BaseException {

		this.jobGroup = jobGroup;

		List<Job> jobSourceList = HandlerLookupEjb.getJobManager().getActiveCompleteList();
		jobOriginalList = HandlerLookupEjb.getJobManager().getJobsByGroup(jobGroup);
		jobSourceList.removeAll(jobOriginalList);
		jobDualList = new DualListModel<Job>(jobSourceList, (List<Job>) RMUtil.getInstance().cloneList(jobOriginalList));
	}

	/**
	 * @return
	 * @throws BaseException
	 */
	public ResultMessage assignJob() throws BaseException {

		List<JobBatch> newJobList = new ArrayList<JobBatch>();

		for (Job job : jobDualList.getTarget()) {

			if (!jobOriginalList.contains(job)) {
				JobBatch jobBatch = new JobBatch();
				jobBatch.setJobGroup(jobGroup);
				jobBatch.setJob(job);
				newJobList.add(jobBatch);
			}
		}

		Boolean change = false;

		for (Job job : jobDualList.getSource()) {

			if (jobOriginalList.contains(job)) {
				JobBatch jobBatch = HandlerLookupEjb.getJobBatchManager().getJobBatch(jobGroup, job);
				List<JobParameter> jobParams = HandlerLookupEjb.getJobParameterManager().getParametersByJobBatch(jobBatch);
				HandlerLookupEjb.getJobParameterManager().delete(jobParams);
				HandlerLookupEjb.getJobBatchManager().delete(jobBatch);				
				change = true;
			}
		}

		if (!newJobList.isEmpty()) {
			HandlerLookupEjb.getJobBatchManager().persist(newJobList);
			change = true;
		}

		if (change) {
			return new ResultMessage(KeyMessages.INFO_JOB_GROUP_SUCCESS_ASSIGN_JOB, jobGroup.getName());
		}

		return new ResultMessage(KeyMessages.WARN_WITHOUT_CHANGES);

	}
	
	/**
	 * @param jobGroup
	 * @return
	 * @throws BaseException 
	 */
	public ResultMessage start(JobGroup jobGroup) throws BaseException{
		
		try {
			HandlerLookupEjb.getSchedulerJob().scheduleJobGroup(jobGroup);
			init();
		} catch (JobExecutionException e) {
			logger.error("Error restarting job group "+jobGroup.getName());
			throw e;
		}
		
		return new ResultMessage(KeyMessages.INFO_JOB_GROUP_SUCCESS_RESTART, jobGroup.getName());
		
	}
	
	/**
	 * @param jobGroup
	 * @return
	 * @throws JobExecutionException 
	 */
	public ResultMessage suspend(JobGroup jobGroup) throws BaseException{
		
		try {
			HandlerLookupEjb.getSchedulerJob().suspendJobGroup(jobGroup);
			init();
		} catch (JobExecutionException e) {
			logger.error("Error suspending job group "+jobGroup.getName());
			throw e;
		}
		
		return new ResultMessage(KeyMessages.INFO_JOB_GROUP_SUCCESS_SUSPEND, jobGroup.getName());
		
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
	public JobGroupList getJobGroupList() {
		return jobGroupList;
	}

	/**
	 * @param jobGroupList
	 */
	public void setJobGroupList(JobGroupList jobGroupList) {
		this.jobGroupList = jobGroupList;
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

	/**
	 * @return
	 */
	public JobGroup getJobGroup() {
		return jobGroup;
	}

	/**
	 * @param jobGroup
	 */
	public void setJobGroup(JobGroup jobGroup) {
		this.jobGroup = jobGroup;
	}

	/**
	 * @return
	 */
	public DualListModel<Job> getJobDualList() {
		return jobDualList;
	}

	/**
	 * @param jobDualList
	 */
	public void setJobDualList(DualListModel<Job> jobDualList) {
		this.jobDualList = jobDualList;
	}

	/**
	 * @return
	 */
	public Date getMinDate() {
		if(minDate == null){
			minDate = new Date();
		}
		return minDate;
	}

	/**
	 * @param minDate
	 */
	public void setMinDate(Date minDate) {
		this.minDate = minDate;
	}
}
