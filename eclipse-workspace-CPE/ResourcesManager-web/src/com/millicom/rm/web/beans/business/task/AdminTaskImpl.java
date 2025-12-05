/*
 * Classname: AdminTaskImpl.java
 * @version 3/04/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.task;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.primefaces.model.DualListModel;

import com.millicom.rm.api.enums.EnumAsyncReportType;
import com.millicom.rm.api.enums.EnumProviderType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.logger.RMTimeLogger;
import com.millicom.rm.api.logger.TimerLogLatch;
import com.millicom.rm.api.util.CollectionUtil;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.Assignment;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.entity.business.HistoricAssignment;
import com.millicom.rm.entity.business.HistoricTaskStatusChange;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.entity.dto.RestrictionsDto;
import com.millicom.rm.entity.dto.TaskDTO;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.beans.asyncReport.AdminAsyncReportImpl;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

/**
 * The Class AdminTaskImpl.
 */
public class AdminTaskImpl implements BehaviorGlobal, BehaviorSearch, Serializable {

	private static final String TIME_LOG_SEARCH = "call search task report";

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The task list.
	 */
	private TaskList taskList;
	
	/**
	 * The task.
	 */
	private Task task;

	/**
	 * The task target.
	 */
	private Task taskTarget;

	/**
	 * The task filter.
	 */
	private TaskDTO taskFilter;
	
	/**
	 * The region list.
	 */
	private List<Region> regionList;
	
	/**
	 * The district list.
	 */
	private List<District> districtList;
	
	/**
	 * The area parameter.
	 */
	private SystemParameter areaParameter;
	
	/**
	 * The task status historic list.
	 */
	private List<HistoricTaskStatusChange> taskStatusHistoricList;
	
	/**
	 * The assigment historic list.
	 */
	private List<HistoricAssignment> assigmentHistoricList;
	
	/**
	 * The provider.
	 */
	private Provider provider;
	
	/**
	 * The engineer.
	 */
	private Engineer engineer;
	
	/**
	 * The assigned to.
	 */
	private Assignment assignedTo;
	
	/**
	 * The assigned engineer provider.
	 */
	private Engineer assignedEngineerProvider;
	
	/**
	 * The engineer list.
	 */
	private List<Engineer> engineerList;
	
	/**
	 * The engineer dual list.
	 */
	private DualListModel<Engineer> engineerDualList;
	
	/**
	 * The task type dual list.
	 */
	private DualListModel<TaskType> taskTypeDualList;
	
	/**
	 * The task type category list.
	 */
	private List<TaskTypeCategory> taskTypeCategoryList;
	
	/**
	 * The provider list.
	 */
	private List<Provider> providerList;
	
	/**
	 * The last status change.
	 */
	private Date lastStatusChange;
	
	/**
	 * The active index.
	 */
	private int activeIndex;
	
	/**
	 * The records limit.
	 */
	private Long recordsLimit;
	
	/**
	 * The provider type.
	 */
	private EnumProviderType providerType;
	
	/**
	 * The user provider.
	 */
	private Provider userProvider;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(AdminTaskImpl.class);
	
	/**
	 * The time logger.
	 */
	private static RMTimeLogger TIME_LOGGER = RMLoggerFactory
			.getTimeLogger(AdminTaskImpl.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(TIME_LOG_SEARCH);
		
		try {
			List<Engineer> searchEngineerSelected = engineerDualList.getTarget();
			List<Long> searchEngineerSelectedList = new ArrayList<Long>();
			
			for (Engineer engineer : searchEngineerSelected) {
				searchEngineerSelectedList.add(engineer.getId());
			}
			
			List<Long> typeIds = new ArrayList<Long>();
			for(TaskType tt : taskTypeDualList.getTarget()){
			
				typeIds.add(tt.getId());
			}
			
			final RestrictionsDto dto = HandlerLookupEjb.getTaskManager().buildRestrictions(taskFilter, 
					searchEngineerSelectedList, provider, providerType, userProvider, typeIds);
			
			taskList = new TaskList();
			taskList.setRestrictions(dto.getRestrictionList());
			taskList.setQueryParams(dto.getParams());
			
			
			Boolean result = Boolean.FALSE;
			Boolean limitExceeds = Boolean.FALSE;
			
			if(logger.isDebugEnabled()){
				logger.debug("QUERY\n"+taskList.getManagerPersistence().buildQuery(taskList.getRestrictions(), 
					taskList.getSortFields()));
			}
			
			if (NumberUtils.LONG_MINUS_ONE.compareTo(recordsLimit) != 0) {
				
				limitExceeds = taskList.resultCountForQueryExceedsLimit(
						taskList.getQueryParams(),
						taskList.getRestrictions(),
						recordsLimit.intValue()
				);
			}
			
			if (limitExceeds) {
				result = Boolean.FALSE;
				AdminAsyncReportImpl adminAsyncReportImpl = new AdminAsyncReportImpl();
				User user = (User) FacesUtil.getSessionVariable(SessionVariable.USER_LOGGED);
				
				Map<String, Object> asyncQueryParams = new HashMap<String, Object>();
				asyncQueryParams.put(Constants.ASYNC_VIEW_LIST_RESTRICTIONS, taskList.getRestrictions());
				asyncQueryParams.put(Constants.ASYNC_VIEW_MAP_PARAMS, taskList.getQueryParams());
				
				adminAsyncReportImpl.sendMessageToQueue(asyncQueryParams, Task.class,
						EnumAsyncReportType.TASK, user);
				
				taskList = new TaskList(Boolean.FALSE,Boolean.FALSE);
			} else {
				
				Map<String, Object> queryParams = null;
				List<String> restrictions = null;
				
				if (taskList.getQueryParams() != null) {
					queryParams = taskList.getQueryParams();
				}

				if(taskList.getRestrictions() != null){
					restrictions = taskList.getRestrictions();
				}
				
				taskList = new TaskList(Boolean.TRUE,Boolean.FALSE);
				taskList.setQueryParams(queryParams);
				taskList.setRestrictions(restrictions);
				
				//Verifica que al menos exista un registro en la tabla para mostrar
				result = taskList.resultCountForQueryExceedsLimit(
						taskList.getQueryParams(),
						taskList.getRestrictions(),
						NumberUtils.INTEGER_ZERO
				);
				
			}
			return result;
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void init() throws BaseException {
		provider = new Provider();
		providerList = new ArrayList<Provider>();
		
		providerType = (EnumProviderType) FacesUtil.getSessionVariable(SessionVariable.USER_PROVIDER_TYPE);
		userProvider = ((User) FacesUtil.getSessionVariable(SessionVariable.USER_LOGGED)).getProvider();
		
		// Load providers for supervisor in case
		switch(providerType){
			case NONE:
				providerList = HandlerLookupEjb.getProviderManager().getActiveCompleteList();
				break;
			case SUPERVISOR_GLOBAL:
			case SUPERVISOR:
				CollectionUtil.addAllIfNotNull(
						providerList,
						(List<Provider>) FacesUtil.getSessionVariable(SessionVariable.USER_PROVIDERS)
				);
			case PROVIDER:
				providerList.add(userProvider);
				break;
		}
		
		engineer = new Engineer();
		task = new Task();
		taskTarget = new Task();
		taskFilter = new TaskDTO();
		taskFilter.setTask(new Task());
		task.setStatus(EnumStatus.ACTIVE);
		taskList = new TaskList(Boolean.FALSE,Boolean.FALSE);
		taskList.populateQueryParams(task);
		areaParameter =  HandlerLookupEjb.getSystemParameterManager().getSystemParameter(EnumSystemParameterName.CODE_AREA);
		Area area = new Area();
		area.setId(Long.parseLong(areaParameter.getValue()));
		regionList = HandlerLookupEjb.getRegionManager().getRegionByParentArea(area);
		taskTypeCategoryList = HandlerLookupEjb.getTaskTypeCategoryManager().getActiveCompleteList();
		engineerDualList = new DualListModel<Engineer>(new ArrayList<Engineer>(), new ArrayList<Engineer>());		
		taskTypeDualList = new DualListModel<TaskType>(new ArrayList<TaskType>(), new ArrayList<TaskType>());
		activeIndex = NumberUtils.INTEGER_ZERO;

		// Getting records limit from system parameters
		this.recordsLimit = HandlerLookupEjb.getSystemParameterManager()
				.getSystemParameterLongValue(
						EnumSystemParameterName.ASYNC_REPORTS_RECORDS_LIMIT,
						NumberUtils.LONG_MINUS_ONE);

	}
	
	/**
	 * On region change.
	 */
	public void onRegionChange() {
		try {
			if(taskFilter.getTask().getRegion() != null){
				districtList = HandlerLookupEjb.getDistrictManager().getDistrictByRegion(taskFilter.getTask().getRegion());
			}else{
				districtList = new ArrayList<District>();
			}			

		} catch (BasePersistenceException e) {
			logger.error("Error getting the districts of the region", e);
		}
	}
	
	
	/**
	 * On category change.
	 */
	public void onCategoryChange(){
		try {
			if(taskFilter.getTask().getTaskTypeCategory() != null){
				List<TaskType> taskTypeList = HandlerLookupEjb
						.getTaskTypeManager().getTaskTypeByCategory(taskFilter.getTask().getTaskTypeCategory());
				
				if(taskTypeList != null && !taskTypeList.isEmpty()){
					for(int i = 0; i < taskTypeList.size() ; i++){
						if(taskTypeDualList.getTarget().contains(taskTypeList.get(i))){
						
							taskTypeList.remove(i);
						}
					}					
				}
				else{
					taskTypeList = new ArrayList<TaskType>();
				}
				
				taskTypeDualList.setSource(taskTypeList);

			}else{
				
				List<TaskType> taskTypeList = HandlerLookupEjb
						.getTaskTypeManager().getActiveCompleteList();
				if(taskTypeList != null && !taskTypeList.isEmpty()){
					for(int i = 0; i < taskTypeList.size() ; i++){
						if(taskTypeDualList.getTarget().contains(taskTypeList.get(i))){

							taskTypeList.remove(i);
						}
					}					
				}else{
					taskTypeList = new ArrayList<TaskType>();
				}
				
				taskTypeDualList.setSource(taskTypeList);

			}	
			
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the TaskType by its category",e);
		} catch (Exception e) {
			logger.error("Error getting the TaskType by its category",e);
		}
		
	}
	
	
	/**
	 * On provider change.
	 */
	public void onProviderChange(){
		try {
			if(provider != null){
				List<Engineer> engineerList = HandlerLookupEjb
						.getEngineerManager().getEngineersByProvider(provider);
				
				engineerDualList = new DualListModel<Engineer>(
						engineerList, new ArrayList<Engineer>());
			}else{
				engineerDualList = new DualListModel<Engineer>(
						new ArrayList<Engineer>(), new ArrayList<Engineer>());
			}	
			
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the Engineer by its provider",e);
		} catch (Exception e) {
			logger.error("Error getting the Engineer by its provider",e);
		}
		
	}
	
	/**
	 * Clean filter.
	 */
	public void cleanFilter(){
		
		try {
			task = new Task();
			task.setStatus(EnumStatus.ACTIVE);
			taskFilter = new TaskDTO();
			taskFilter.setTask(new Task());
			provider = new Provider();		
			taskTypeDualList = new DualListModel<TaskType>(new ArrayList<TaskType>(),new ArrayList<TaskType>());
			engineerDualList = new DualListModel<Engineer>(new ArrayList<Engineer>(),new ArrayList<Engineer>());
			taskList = new TaskList(Boolean.FALSE,Boolean.FALSE);
		} catch (Exception e) {
			logger.error("Error cleaning the filter",e);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
	}

	/**
	 * Gets the taskList.
	 *
	 * @return the taskList
	 */
	public TaskList getTaskList() {
		return taskList;
	}

	/**
	 * Sets the taskList.
	 *
	 * @param taskList
	 *            the new taskList
	 */
	public void setTaskList(TaskList taskList) {
		this.taskList = taskList;
	}

	/**
	 * Gets the type.
	 *
	 * @return the type
	 */
	public Task getTask() {
		return task;
	}

	/**
	 * Sets the type.
	 *
	 * @param task
	 *            the new type
	 */
	public void setTask(Task task) {
		this.task = task;
	}

	/**
	 * Gets the taskTarget.
	 *
	 * @return the taskTarget
	 */
	public Task getTaskTarget() {
		return taskTarget;
	}

	/**
	 * Sets the taskTarget.
	 *
	 * @param taskTarget
	 *            the new taskTarget
	 */
	public void setTaskTarget(Task taskTarget) {
		this.taskTarget = taskTarget;
	}

	/**
	 * View detail.
	 *
	 * @return the string
	 */
	public String viewDetail() {
		if(taskTarget != null && taskTarget.getId() != null){
			try {
				assignedTo = HandlerLookupEjb.getAssignmentManager().getAssignmentByTask(taskTarget);				
				
				
				if(assignedTo!= null && assignedTo.getAssignmentEngineers() != null && !assignedTo.getAssignmentEngineers().isEmpty()){
					assignedEngineerProvider = HandlerLookupEjb.getEngineerManager().getEngineerByName(assignedTo.getAssignmentEngineers());
				}
				
				
				taskStatusHistoricList = HandlerLookupEjb.getHistoricTaskStatusChangeManager().getHistoricByTask(taskTarget);
				
				if(taskStatusHistoricList != null && !taskStatusHistoricList.isEmpty()){
					lastStatusChange = taskStatusHistoricList.get(taskStatusHistoricList.size()-1).getChangeDate();
				}
				
				assigmentHistoricList = HandlerLookupEjb.getHistoricAssignmentManager().getHistoricByTask(taskTarget);
			} catch (BasePersistenceException e) {
				logger.error("Error getting the historic of the task", e);
			}
			
			return "taskForm.xhtml";
		}
		return StringUtils.EMPTY;	
	}	

	/**
	 * Gets the taskTarget.
	 *
	 * @return the taskTarget
	 */
	public TaskDTO getTaskFilter() {
		return taskFilter;
	}

	/**
	 * Sets the taskTarget.
	 *
	 * @param taskFilter
	 *            the new taskTarget
	 */
	public void setTaskFilter(TaskDTO taskFilter) {
		this.taskFilter = taskFilter;
	}

	/**
	 * Gets the districtList.
	 *
	 * @return the districtList
	 */
	public List<District> getDistrictList() {
		return districtList;
	}

	/**
	 * Sets the districtList.
	 *
	 * @param districtList
	 *            the new districtList
	 */
	public void setDistrictList(List<District> districtList) {
		this.districtList = districtList;
	}

	/**
	 * Gets the taskStatusHistoricList.
	 *
	 * @return the taskStatusHistoricList
	 */
	public List<HistoricTaskStatusChange> getTaskStatusHistoricList() {
		return taskStatusHistoricList;
	}

	/**
	 * Sets the taskStatusHistoricList.
	 *
	 * @param taskStatusHistoricList
	 *            the new taskStatusHistoricList
	 */
	public void setTaskStatusHistoricList(
			List<HistoricTaskStatusChange> taskStatusHistoricList) {
		this.taskStatusHistoricList = taskStatusHistoricList;
	}

	/**
	 * Gets the provider.
	 *
	 * @return the provider
	 */
	public Provider getProvider() {
		return provider;
	}

	/**
	 * Sets the provider.
	 *
	 * @param provider
	 *            the new provider
	 */
	public void setProvider(Provider provider) {
		this.provider = provider;
	}

	/**
	 * Gets the engineer.
	 *
	 * @return the engineer
	 */
	public Engineer getEngineer() {
		return engineer;
	}

	/**
	 * Sets the engineer.
	 *
	 * @param engineer
	 *            the new engineer
	 */
	public void setEngineer(Engineer engineer) {
		this.engineer = engineer;
	}

	/**
	 * Gets the assignedTo.
	 *
	 * @return the assignedTo
	 */
	public Assignment getAssignedTo() {
		return assignedTo;
	}

	/**
	 * Sets the assignedTo.
	 *
	 * @param assignedTo
	 *            the new assignedTo
	 */
	public void setAssignedTo(Assignment assignedTo) {
		this.assignedTo = assignedTo;
	}

	/**
	 * Gets the assignedProvider.
	 *
	 * @return the assignedProvider
	 */
	public Engineer getAssignedEngineerProvider() {
		return assignedEngineerProvider;
	}

	/**
	 * Sets the assignedProvider.
	 *
	 * @param assignedEngineerProvider
	 *            the new assignedProvider
	 */
	public void setAssignedEngineerProvider(Engineer assignedEngineerProvider) {
		this.assignedEngineerProvider = assignedEngineerProvider;
	}

	/**
	 * Gets the regionList.
	 *
	 * @return the regionList
	 */
	public List<Region> getRegionList() {
		return regionList;
	}

	/**
	 * Sets the regionList.
	 *
	 * @param regionList
	 *            the new regionList
	 */
	public void setRegionList(List<Region> regionList) {
		this.regionList = regionList;
	}

	/**
	 * Gets the engineerList.
	 *
	 * @return the engineerList
	 */
	public List<Engineer> getEngineerList() {
		return engineerList;
	}

	/**
	 * Sets the engineerList.
	 *
	 * @param engineerList
	 *            the new engineerList
	 */
	public void setEngineerList(List<Engineer> engineerList) {
		this.engineerList = engineerList;
	}

	/**
	 * Gets the engineerDualList.
	 *
	 * @return the engineerDualList
	 */
	public DualListModel<Engineer> getEngineerDualList() {
		return engineerDualList;
	}

	/**
	 * Sets the engineerDualList.
	 *
	 * @param engineerDualList
	 *            the new engineerDualList
	 */
	public void setEngineerDualList(DualListModel<Engineer> engineerDualList) {
		this.engineerDualList = engineerDualList;
	}	

	/**
	 * Gets the TaskDualList.
	 *
	 * @return the TaskDualList
	 */
	public DualListModel<TaskType> getTaskTypeDualList() {
		return taskTypeDualList;
	}

	/**
	 * Sets the TaskDualList.
	 *
	 * @param taskTypeDualList
	 *            the new TaskDualList
	 */
	public void setTaskTypeDualList(DualListModel<TaskType> taskTypeDualList) {
		this.taskTypeDualList = taskTypeDualList;
	}

	/**
	 * Gets the task type category list.
	 *
	 * @return the task type category list
	 */
	public List<TaskTypeCategory> getTaskTypeCategoryList() {
		return taskTypeCategoryList;
	}

	/**
	 * Sets the task type category list.
	 *
	 * @param taskTypeCategoryList
	 *            the new task type category list
	 */
	public void setTaskTypeCategoryList(List<TaskTypeCategory> taskTypeCategoryList) {
		this.taskTypeCategoryList = taskTypeCategoryList;
	}

	/**
	 * Gets the taskStatusHistoricList.
	 *
	 * @return the taskStatusHistoricList
	 */
	public List<HistoricAssignment> getAssigmentHistoricList() {
		return assigmentHistoricList;
	}

	/**
	 * Sets the taskStatusHistoricList.
	 *
	 * @param assigmentHistoricList
	 *            the new taskStatusHistoricList
	 */
	public void setAssigmentHistoricList(
			List<HistoricAssignment> assigmentHistoricList) {
		this.assigmentHistoricList = assigmentHistoricList;
	}

	/**
	 * Gets the last status change.
	 *
	 * @return the last status change
	 */
	public Date getLastStatusChange() {
		return lastStatusChange;
	}

	/**
	 * Sets the last status change.
	 *
	 * @param lastStatusChange
	 *            the new last status change
	 */
	public void setLastStatusChange(Date lastStatusChange) {
		this.lastStatusChange = lastStatusChange;
	}

	/**
	 * Gets the provider list.
	 *
	 * @return the provider list
	 */	
	public List<Provider> getProviderList() {
		return providerList;
	}

	/**
	 * Sets the provider list.
	 *
	 * @param providerList
	 *            the new provider list
	 */
	public void setProviderList(List<Provider> providerList) {
		this.providerList = providerList;
	}

	/**
	 * Gets the active index.
	 *
	 * @return the active index
	 */
	public int getActiveIndex() {
		return activeIndex;
	}

	/**
	 * Sets the active index.
	 *
	 * @param activeIndex
	 *            the new active index
	 */
	public void setActiveIndex(int activeIndex) {
		this.activeIndex = activeIndex;
	}	
}
