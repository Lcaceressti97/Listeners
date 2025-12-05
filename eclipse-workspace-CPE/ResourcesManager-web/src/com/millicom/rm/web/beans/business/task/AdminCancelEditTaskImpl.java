package com.millicom.rm.web.beans.business.task;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.faces.application.FacesMessage;

import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.entity.business.Node;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.entity.dto.ProcessTaskExDTO;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.util.FacesMessages;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

public class AdminCancelEditTaskImpl implements BehaviorGlobal, BehaviorSearch, Serializable {
	
	private static final String LIKE_PERCENT = "%";

	private static final String TASK_STATUS_OPEN = "Abierto";

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(AdminCancelEditTaskImpl.class);

	/**
	 * The task list.
	 */
	private TaskList taskList;
	
	/**
	 * The tasks
	 */
	private Task taskFilter, taskTarget;
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		taskTarget = taskFilter = new Task();
		taskList = new TaskList(false, false);
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		if(validateRequiredField()){
			taskFilter.setStatus(EnumStatus.ACTIVE);
			taskFilter.setTaskStatus(HandlerLookupEjb.getTaskStatusManager().getTaskStatusByName(TASK_STATUS_OPEN));
			taskList = new TaskList(true, false);
			
			taskList.populateQueryParams(taskFilter);


			if(taskList.getRestrictions() == null){
				taskList.setRestrictions(new ArrayList<String>());
			}
			
			taskList.getRestrictions().add(" task.callId like :ALLOW_PREFIX_TASK_EDIT ");
			
			
			final String taskCountryCode = HandlerLookupEjb.getSystemParameterManager()
					.getSystemParameterStringValue(EnumSystemParameterName.TASK_COUNTRY_CODE, StringUtils.EMPTY);

			final String sourceId = HandlerLookupEjb.getSystemParameterManager()
					.getSystemParameterStringValue(EnumSystemParameterName.SOURCE_ID, StringUtils.EMPTY);
			
			final Object validPrefix = taskCountryCode+sourceId+LIKE_PERCENT;
			
			if(taskList.getQueryParams() == null){
				taskList.setQueryParams(new HashMap<String, Object>());
			}
			
			taskList.getQueryParams().put("ALLOW_PREFIX_TASK_EDIT", validPrefix);
			
			final boolean isEmptyList = taskList.isEmptyResultList();
			
			logger.debug("JPQL es "+taskList.getQuery());
			
			if(isEmptyList){
				FacesMessages.printMessageBundle(null, KeyMessages.INFO_SEARCH_TASK_NO_RESULTS,
						FacesMessage.SEVERITY_INFO);
			}
			
			return !isEmptyList;
		} else {
			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.ERROR_REQUIRED_FIELD_SEARCH_TASK);
			de.setErrorType(EnumErrorType.CUSTOM);
			
			throw new ValidationException(de);
		}
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {}
	
	/**
	 * Redirect task selected to edit task page
	 * 
	 * @return
	 */
	public String editTask() {
		FacesUtil.setVariableSesion(SessionVariable.TASK_TO_EDIT, taskTarget);
		
		return "/pages/business/order/formOrderWork.xhtml";
	}
	
	
	/**
	 * Invoke EJB ProcessTaskEx for cancel the task selected
	 * 
	 * @throws BasePersistenceException 
	 * @throws ValidationException 
	 * @throws SynchronizationException 
	 * 
	 */
	public void cancelTask() throws BaseException {
		final ProcessTaskExDTO dto = new ProcessTaskExDTO();
		final List<Node> nodo = HandlerLookupEjb.getNodeManager().getNode(
				taskTarget.getRegion().getName(),
				taskTarget.getDistrict().getName(),
				taskTarget.getCity()
		);
		
		if(nodo.size() > 1){
			logger.warn("Se ha encontrado más de un nodo para la tarea: " + taskTarget);
			logger.warn("Para la cancelación se ha seleccionado el nodo: " + nodo.get(0));
		}
		
		dto.setCallId(taskTarget.getCallId());
		dto.setNumber(taskTarget.getNumber().longValue());
		dto.setNodo(nodo.get(0));
		dto.setRegion(taskTarget.getRegion());
		dto.setDistrict(taskTarget.getDistrict());
		dto.setmCBillingAccountInfo(taskTarget.getMcBillingAccountInfo());
		dto.setCity(taskTarget.getCity());
		dto.setCancellationReason(taskTarget.getCancellationReason());
		
		try{
			HandlerLookupEjb.getSyncProcessTaskEx().cancelTask(dto);
		} catch(SynchronizationException se){
			logger.error("Error in cancel task", se);
			throw new BaseException(se.getMessage(), se);
		}
	}
	
	/**
	 * Search form must have at least one field with info before search
	 */
	private boolean validateRequiredField() {
		if(
			StringUtils.isEmpty(taskFilter.getCallId())
			& StringUtils.isEmpty(taskFilter.getExternalRefId())
			& StringUtils.isEmpty(taskFilter.getCustomer())
			& StringUtils.isEmpty(taskFilter.getMcCustomerCode())
		)
			return false;
		
		return true;
	}

	/**
	 * @return the taskList
	 */
	public TaskList getTaskList() {
		return taskList;
	}

	/**
	 * @param taskList the taskList to set
	 */
	public void setTaskList(TaskList taskList) {
		this.taskList = taskList;
	}

	/**
	 * @return the taskFilter
	 */
	public Task getTaskFilter() {
		return taskFilter;
	}

	/**
	 * @param taskFilter the taskFilter to set
	 */
	public void setTaskFilter(Task taskFilter) {
		this.taskFilter = taskFilter;
	}

	/**
	 * @return the taskTarget
	 */
	public Task getTaskTarget() {
		return taskTarget;
	}

	/**
	 * @param taskTarget the taskTarget to set
	 */
	public void setTaskTarget(Task taskTarget) {
		this.taskTarget = taskTarget;
	}

}
