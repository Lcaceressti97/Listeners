package com.millicom.rm.web.beans.async.jobbatch;

import java.io.Serializable;
import java.util.List;

import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.async.JobBatch;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorDelete;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSearch;

/**
 * @author gquinones
 *
 */

public class AdminJobBatchImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete, Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(AdminJobBatchImpl.class);

	/**
	 * 
	 */
	private JobBatchList jobBatchList;

	/**
	 * 
	 */
	private JobBatch jobBatch;
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		jobBatch = new JobBatch();
		jobBatch.setStatus(EnumStatus.ACTIVE);
		jobBatchList = new JobBatchList();		
		jobBatchList.populateQueryParams(jobBatch);		
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		jobBatchList.initExclusiveInsertion();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {		
		jobBatch = (JobBatch)jobBatchList.getObjNewRow().clone();		
		jobBatch.setStatus(EnumStatus.ACTIVE);
		jobBatchList = new JobBatchList();		
		jobBatchList.populateQueryParams(jobBatch);
		return !jobBatchList.isEmptyResultList();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		
		List<JobBatch> listSelectedJobBatchs = jobBatchList.getSelectedRows();
		
		ResultMessage resultMessage = new ResultMessage();
		
		if(listSelectedJobBatchs ==null || listSelectedJobBatchs.isEmpty()){
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}
			
		for(JobBatch selected: listSelectedJobBatchs){
			
			String jobBatchName= selected.getJobGroup().getName() +" - "+ selected.getJob().getName();
			
			if(EnumStatus.INACTIVE.equals(selected.getStatus())){				
				resultMessage.addResultMessage(KeyMessages.ERROR_JOB_BATCH_INACTIVE, jobBatchName);
			}
		
			try {
				HandlerLookupEjb.getJobBatchManager().markAsDisabled(selected);
			} catch (EntityWithRelationshipException e) {						
				logger.debug("The jobBatch can not be deleted, has information related", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_JOB_BATCH_INFO_ASSOCIATED, jobBatchName);
			}
			
			init();
			
			resultMessage.addResultMessage(KeyMessages.INFO_JOB_BATCH_SUCCESS_DELETE, jobBatchName);
		}
		
		return resultMessage;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#preConfirmationDelete()
	 */
	@Override
	public String preConfirmationDelete() {
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		List<JobBatch> listSelectedJobBatchs = jobBatchList.getSelectedRows();
		
		if(listSelectedJobBatchs != null && !listSelectedJobBatchs.isEmpty()){
			
			for(JobBatch jobBatch : listSelectedJobBatchs){			
				String jobBatchName= jobBatch.getJobGroup().getName() +" - "+ jobBatch.getJob().getName();
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_JOB_BATCH, jobBatchName);
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		
		return messageConfirmation.toString();
	}

	/**
	 * @return
	 */
	public JobBatchList getJobBatchList() {
		return jobBatchList;
	}

	/**
	 * @param jobBatchList
	 */
	public void setJobBatchList(JobBatchList jobBatchList) {
		this.jobBatchList = jobBatchList;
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
		init();		
	}
}
