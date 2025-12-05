/*
 * Classname: AdminReportMaterialsImpl.java
 * @version 15/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.reportMaterials;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import com.millicom.rm.api.reflection.ReflectionUtil;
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
import com.millicom.rm.entity.business.Provisioning;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.entity.business.view.ViewMaterialTask;
import com.millicom.rm.entity.dto.ReportMaterialsDTO;
import com.millicom.rm.entity.dto.RestrictionsDto;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerProvisioningRemote;
import com.millicom.rm.interfaces.manager.business.IManagerViewMaterialTaskRemote;
import com.millicom.rm.web.beans.asyncReport.AdminAsyncReportImpl;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;


/**
 * The Class AdminReportMaterialsImpl.
 */
public class AdminReportMaterialsImpl implements BehaviorGlobal, BehaviorSearch, Serializable{


	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	
	/**
	 * The warehouse material.
	 */
	private WarehouseMaterial warehouseMaterial;
	
	/**
	 * The warehouse material target.
	 */
	private WarehouseMaterial warehouseMaterialTarget;

	/**
	 * The report materials filter.
	 */
	private ReportMaterialsDTO reportMaterialsFilter;
	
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
	 * The active index.
	 */
	private int activeIndex;
	
	/**
	 * The provider type.
	 */
	private EnumProviderType providerType;
	
	/**
	 * The user provider.
	 */
	private Provider userProvider;
	
	/**
	 * The records limit.
	 */
	private Long recordsLimit;
	
	/**
	 * The report materials list.
	 */
	private ViewMaterialTaskList reportMaterialsList;
	
	/**
	 * The material selected.
	 */
	private ViewMaterialTask materialSelected;
	
	/** Provisioning list for warehouse material selected in table. */
	private List<Provisioning> provisioningList;
		
	/**
	 * The logger.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(AdminReportMaterialsImpl.class);
	
	
	/**
	 * Builds the restrictions.
	 *
	 * @param reportMaterialsFilter
	 *            the report materials filter
	 * @return the restrictions dto
	 */
	private RestrictionsDto buildRestrictions(ReportMaterialsDTO reportMaterialsFilter){
		
		IManagerViewMaterialTaskRemote managerViewMaterial = (IManagerViewMaterialTaskRemote) HandlerLookupEjb
				.getManagerInstance(IManagerViewMaterialTaskRemote.EJB_NAME,
						IManagerViewMaterialTaskRemote.class);
		
		List<Long> searchEngineerSelectedList = getEngineerSelectedList();
		Provider searchProvider = (provider != null && provider.getId() != null) ? provider : userProvider;	
		List<TaskType> searchTaskTypeList = taskTypeDualList.getTarget();
		List<Long> taskTypeSelectedList = null;
		
		if (searchTaskTypeList != null && !searchTaskTypeList.isEmpty()) {
			taskTypeSelectedList = CollectionUtil.getIdsList(searchTaskTypeList);
		}
		
		return managerViewMaterial.buildRestrictions(searchProvider, reportMaterialsFilter, taskTypeSelectedList, searchEngineerSelectedList);
	}


	/**
	 * Gets the engineer selected list.
	 *
	 * @return the engineer selected list
	 */
	private List<Long> getEngineerSelectedList(){
		List<Long> engineerSelectedList = Collections.emptyList();
		
		if(engineerDualList.getTarget() != null && !engineerDualList.getTarget().isEmpty()){
			engineerSelectedList = CollectionUtil.getIdsList(engineerDualList.getTarget());
		}
		
		return engineerSelectedList;
	}
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		
		RestrictionsDto restDto = buildRestrictions(reportMaterialsFilter);
		
		
		reportMaterialsList = new ViewMaterialTaskList(Boolean.TRUE, Boolean.FALSE);
		reportMaterialsList.setRestrictions(restDto.getRestrictionList());
		reportMaterialsList.setQueryParams(restDto.getParams());
		
		if(LOGGER.isDebugEnabled()){			
			LOGGER.debug("Query DataModel\n"+reportMaterialsList.getQuery()+"\n"+ReflectionUtil.toStringObject(reportMaterialsList.getQueryParams()));
		}
		
		
		Boolean result = Boolean.FALSE;
		Boolean limitExceeds = Boolean.FALSE;
		
		if (NumberUtils.LONG_MINUS_ONE.compareTo(recordsLimit) != 0) {
			
			limitExceeds = reportMaterialsList.resultCountForQueryExceedsLimit(
					reportMaterialsList.getQueryParams(),
					reportMaterialsList.getRestrictions(),
					recordsLimit.intValue());
		}

		//Validate if the total records are greater than the limit allowed 
		if (limitExceeds) {
			
			result = Boolean.FALSE;
			
			AdminAsyncReportImpl adminAsyncReportImpl = new AdminAsyncReportImpl();
			User user = (User) FacesUtil.getSessionVariable(SessionVariable.USER_LOGGED);
			
			Map<String, Object> asyncQueryParams = new HashMap<String, Object>();
			asyncQueryParams.put(Constants.ASYNC_VIEW_LIST_RESTRICTIONS, reportMaterialsList.getRestrictions());
			asyncQueryParams.put(Constants.ASYNC_VIEW_MAP_PARAMS, reportMaterialsList.getQueryParams());
			
			adminAsyncReportImpl.sendMessageToQueue(asyncQueryParams, ViewMaterialTask.class,
					EnumAsyncReportType.MATERIAL, user);
			
			reportMaterialsList = new ViewMaterialTaskList(Boolean.FALSE,Boolean.FALSE);
			
		} else {
			
			result = !reportMaterialsList.isEmptyResultList();
			
			if(!result){
				reportMaterialsList = new ViewMaterialTaskList(Boolean.FALSE,Boolean.FALSE);
			}
		}
		return result;		
	}

	/* (non-Javadoc)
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
				providerList = HandlerLookupEjb.getProviderManager().getOrderedActiveCompleteList("name");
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
		
		warehouseMaterial = new WarehouseMaterial();
		warehouseMaterial.setTask(new Task());
		warehouseMaterial.setStatus(EnumStatus.ACTIVE);
		warehouseMaterialTarget = new WarehouseMaterial();
		warehouseMaterialTarget.setTask(new Task());
		
		reportMaterialsFilter = new ReportMaterialsDTO();
		reportMaterialsFilter.setWarehouseMaterial(new WarehouseMaterial());
		reportMaterialsFilter.getWarehouseMaterial().setTask(new Task());
		
		
		reportMaterialsList = new ViewMaterialTaskList(Boolean.FALSE, Boolean.FALSE);
		
		areaParameter =  HandlerLookupEjb.getSystemParameterManager().getSystemParameter(EnumSystemParameterName.CODE_AREA);
		Area area = new Area();
		area.setId(Long.parseLong(areaParameter.getValue()));
		
		regionList = HandlerLookupEjb.getRegionManager().getRegionByParentArea(area);
		taskTypeCategoryList = HandlerLookupEjb.getTaskTypeCategoryManager().getOrderedActiveCompleteList("name");
		engineerDualList = new DualListModel<Engineer>(new ArrayList<Engineer>(), new ArrayList<Engineer>());		
		taskTypeDualList = new DualListModel<TaskType>(new ArrayList<TaskType>(), new ArrayList<TaskType>());
		activeIndex = NumberUtils.INTEGER_ZERO;
		
		recordsLimit = HandlerLookupEjb.getSystemParameterManager().getSystemParameterLongValue(EnumSystemParameterName.ASYNC_REPORTS_RECORDS_LIMIT, 
				NumberUtils.LONG_MINUS_ONE);
		
	}
	
	

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {}
	
	/**
	 * Clean filter.
	 */
	public void cleanFilter(){
		try {
			warehouseMaterial = new WarehouseMaterial();
			warehouseMaterial.setStatus(EnumStatus.ACTIVE);
			warehouseMaterial.setTask(new Task());
			reportMaterialsFilter = new ReportMaterialsDTO();
			reportMaterialsFilter.setWarehouseMaterial(new WarehouseMaterial());
			reportMaterialsFilter.getWarehouseMaterial().setTask(new Task());
			provider = new Provider();
			taskTypeDualList = new DualListModel<TaskType>(new ArrayList<TaskType>(),new ArrayList<TaskType>());
			engineerDualList = new DualListModel<Engineer>(new ArrayList<Engineer>(),new ArrayList<Engineer>());
			reportMaterialsList = new ViewMaterialTaskList(Boolean.FALSE,Boolean.FALSE);
		} catch (Exception e) {
			LOGGER.error("Error cleaning the filter",e);
		}
	}
	
	
	/**
	 * On region change.
	 */
	public void onRegionChange() {
		try {
			if(reportMaterialsFilter.getWarehouseMaterial().getTask().getRegion() != null){
				districtList = HandlerLookupEjb.getDistrictManager().getDistrictByRegion(reportMaterialsFilter.getWarehouseMaterial().getTask().getRegion());
			}else{
				districtList = new ArrayList<District>();
			}			

		} catch (BasePersistenceException e) {
			LOGGER.error("Error getting the districts of the region", e);
		}
	}
	
	
	/**
	 * On category change.
	 */
	public void onCategoryChange(){
		try {
			if(reportMaterialsFilter.getWarehouseMaterial().getTask().getTaskTypeCategory() != null){
				List<TaskType> taskTypeList = HandlerLookupEjb
						.getTaskTypeManager().getTaskTypeByCategory(reportMaterialsFilter.getWarehouseMaterial().getTask().getTaskTypeCategory());
				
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
			LOGGER.error("Error getting the TaskType by its category",e);
		} catch (Exception e) {
			LOGGER.error("Error getting the TaskType by its category",e);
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
			LOGGER.error("Error getting the Engineer by its provider",e);
		} catch (Exception e) {
			LOGGER.error("Error getting the Engineer by its provider",e);
		}
		
	}
	
	/**
	 * Gets the provisioning list.
	 *
	 * @return the provisioning list
	 */
	public List<Provisioning> getProvisioningList(){
		return provisioningList;
	}
	
	/**
	 * Inits the provisioning list.
	 */
	public void initProvisioningList(){
		IManagerProvisioningRemote managerProvisioning = (IManagerProvisioningRemote) HandlerLookupEjb.getManagerInstance("managerProvisioningBean", IManagerProvisioningRemote.class);
		
		try {
			provisioningList = managerProvisioning.getProvisioningListByWarehouseMaterial(this.materialSelected.getId());
		} catch (BasePersistenceException e) {
			LOGGER.error("Error getting provisioining list " + e.getMessage(), e);
		}
	}

	/**
	 * Gets the repor materialsk filter.
	 *
	 * @return the repor materialsk filter
	 */
	public ReportMaterialsDTO getReporMaterialskFilter() {
		return reportMaterialsFilter;
	}

	/**
	 * Sets the repor materialsk filter.
	 *
	 * @param reporMaterialskFilter
	 *            the new repor materialsk filter
	 */
	public void setReporMaterialskFilter(ReportMaterialsDTO reporMaterialskFilter) {
		this.reportMaterialsFilter = reporMaterialskFilter;
	}

	/**
	 * Gets the region list.
	 *
	 * @return the region list
	 */
	public List<Region> getRegionList() {
		return regionList;
	}

	/**
	 * Sets the region list.
	 *
	 * @param regionList
	 *            the new region list
	 */
	public void setRegionList(List<Region> regionList) {
		this.regionList = regionList;
	}

	/**
	 * Gets the district list.
	 *
	 * @return the district list
	 */
	public List<District> getDistrictList() {
		return districtList;
	}

	/**
	 * Sets the district list.
	 *
	 * @param districtList
	 *            the new district list
	 */
	public void setDistrictList(List<District> districtList) {
		this.districtList = districtList;
	}

	/**
	 * Gets the area parameter.
	 *
	 * @return the area parameter
	 */
	public SystemParameter getAreaParameter() {
		return areaParameter;
	}

	/**
	 * Sets the area parameter.
	 *
	 * @param areaParameter
	 *            the new area parameter
	 */
	public void setAreaParameter(SystemParameter areaParameter) {
		this.areaParameter = areaParameter;
	}

	/**
	 * Gets the task status historic list.
	 *
	 * @return the task status historic list
	 */
	public List<HistoricTaskStatusChange> getTaskStatusHistoricList() {
		return taskStatusHistoricList;
	}

	/**
	 * Sets the task status historic list.
	 *
	 * @param taskStatusHistoricList
	 *            the new task status historic list
	 */
	public void setTaskStatusHistoricList(List<HistoricTaskStatusChange> taskStatusHistoricList) {
		this.taskStatusHistoricList = taskStatusHistoricList;
	}

	/**
	 * Gets the assigment historic list.
	 *
	 * @return the assigment historic list
	 */
	public List<HistoricAssignment> getAssigmentHistoricList() {
		return assigmentHistoricList;
	}

	/**
	 * Sets the assigment historic list.
	 *
	 * @param assigmentHistoricList
	 *            the new assigment historic list
	 */
	public void setAssigmentHistoricList(List<HistoricAssignment> assigmentHistoricList) {
		this.assigmentHistoricList = assigmentHistoricList;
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
	 * Gets the assigned to.
	 *
	 * @return the assigned to
	 */
	public Assignment getAssignedTo() {
		return assignedTo;
	}

	/**
	 * Sets the assigned to.
	 *
	 * @param assignedTo
	 *            the new assigned to
	 */
	public void setAssignedTo(Assignment assignedTo) {
		this.assignedTo = assignedTo;
	}

	/**
	 * Gets the assigned engineer provider.
	 *
	 * @return the assigned engineer provider
	 */
	public Engineer getAssignedEngineerProvider() {
		return assignedEngineerProvider;
	}

	/**
	 * Sets the assigned engineer provider.
	 *
	 * @param assignedEngineerProvider
	 *            the new assigned engineer provider
	 */
	public void setAssignedEngineerProvider(Engineer assignedEngineerProvider) {
		this.assignedEngineerProvider = assignedEngineerProvider;
	}

	/**
	 * Gets the engineer list.
	 *
	 * @return the engineer list
	 */
	public List<Engineer> getEngineerList() {
		return engineerList;
	}

	/**
	 * Sets the engineer list.
	 *
	 * @param engineerList
	 *            the new engineer list
	 */
	public void setEngineerList(List<Engineer> engineerList) {
		this.engineerList = engineerList;
	}

	/**
	 * Gets the engineer dual list.
	 *
	 * @return the engineer dual list
	 */
	public DualListModel<Engineer> getEngineerDualList() {
		return engineerDualList;
	}

	/**
	 * Sets the engineer dual list.
	 *
	 * @param engineerDualList
	 *            the new engineer dual list
	 */
	public void setEngineerDualList(DualListModel<Engineer> engineerDualList) {
		this.engineerDualList = engineerDualList;
	}

	/**
	 * Gets the task type dual list.
	 *
	 * @return the task type dual list
	 */
	public DualListModel<TaskType> getTaskTypeDualList() {
		return taskTypeDualList;
	}

	/**
	 * Sets the task type dual list.
	 *
	 * @param taskTypeDualList
	 *            the new task type dual list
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
	 * Gets the report materials list.
	 *
	 * @return the report materials list
	 */
	public ViewMaterialTaskList getReportMaterialsList() {
		return reportMaterialsList;
	}

	/**
	 * Sets the report materials list.
	 *
	 * @param reportMaterialsList
	 *            the new report materials list
	 */
	public void setReportMaterialsList(ViewMaterialTaskList reportMaterialsList) {
		this.reportMaterialsList = reportMaterialsList;
	}

	/**
	 * Gets the warehouse material.
	 *
	 * @return the warehouse material
	 */
	public WarehouseMaterial getWarehouseMaterial() {
		return warehouseMaterial;
	}

	/**
	 * Sets the warehouse material.
	 *
	 * @param warehouseMaterial
	 *            the new warehouse material
	 */
	public void setWarehouseMaterial(WarehouseMaterial warehouseMaterial) {
		this.warehouseMaterial = warehouseMaterial;
	}

	/**
	 * Gets the warehouse materialk target.
	 *
	 * @return the warehouse materialk target
	 */
	public WarehouseMaterial getWarehouseMaterialkTarget() {
		return warehouseMaterialTarget;
	}

	/**
	 * Sets the warehouse materialk target.
	 *
	 * @param warehouseMaterialkTarget
	 *            the new warehouse materialk target
	 */
	public void setWarehouseMaterialkTarget(WarehouseMaterial warehouseMaterialkTarget) {
		this.warehouseMaterialTarget = warehouseMaterialkTarget;
	}

	/**
	 * Gets the report materials filter.
	 *
	 * @return the report materials filter
	 */
	public ReportMaterialsDTO getReportMaterialsFilter() {
		return reportMaterialsFilter;
	}

	/**
	 * Sets the report materials filter.
	 *
	 * @param reportMaterialsFilter
	 *            the new report materials filter
	 */
	public void setReportMaterialsFilter(ReportMaterialsDTO reportMaterialsFilter) {
		this.reportMaterialsFilter = reportMaterialsFilter;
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

	/**
	 * Gets the records limit.
	 *
	 * @return the records limit
	 */
	public Long getRecordsLimit() {
		return recordsLimit;
	}

	/**
	 * Sets the records limit.
	 *
	 * @param recordsLimit
	 *            the new records limit
	 */
	public void setRecordsLimit(Long recordsLimit) {
		this.recordsLimit = recordsLimit;
	}

	/**
	 * Gets the material selected.
	 *
	 * @return the materialSelected
	 */
	public ViewMaterialTask getMaterialSelected() {
		return materialSelected;
	}

	/**
	 * Sets the material selected.
	 *
	 * @param materialSelected the materialSelected to set
	 */
	public void setMaterialSelected(ViewMaterialTask materialSelected) {
		this.materialSelected = materialSelected;
	}
	
}
