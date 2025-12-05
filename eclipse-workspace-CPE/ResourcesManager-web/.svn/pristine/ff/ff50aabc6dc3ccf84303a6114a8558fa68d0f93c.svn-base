/*
 * Classname: AdminLaborReportImpl.java
 * @version 24/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.laborReport;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.math.NumberUtils;
import org.primefaces.model.DualListModel;

import com.millicom.rm.api.enums.EnumAsyncReportType;
import com.millicom.rm.api.enums.EnumProviderType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.util.CollectionUtil;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.entity.business.Labor;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.entity.business.view.ViewLaborTask;
import com.millicom.rm.entity.dto.ReportLaborDTO;
import com.millicom.rm.entity.dto.RestrictionsDto;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerViewLaborTaskRemote;
import com.millicom.rm.web.beans.asyncReport.AdminAsyncReportImpl;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

/**
 * AdminViewInventoryImpl.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 19-ago-2016 17:52:30 2016
 */
public class AdminLaborReportImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, Serializable {

	/**
	 * The Constant ORDERED_NAME_FIELD.
	 */
	private static final String ORDERED_NAME_FIELD = "name";

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine logger. */
	private static RMLogger LOGGER = RMLoggerFactory.getLogger(AdminLaborReportImpl.class);


	/** Attribute that determine laborType. */
	private LaborType laborType;


	/** Attribute that determine technicianList. */
	private List<Engineer> technicianList;

	/** Attribute that determine technicianSelected. */
	private Engineer technicianSelected;

	/** Attribute that determine providerList. */
	private List<Provider> providerList;

	/** Attribute that determine providerSelected. */
	private Provider providerSelected;

	/** Attribute that determine taskTypeCategoryList. */
	private List<TaskTypeCategory> taskTypeCategoryList;

	/** The engineerDualList. */
	private DualListModel<Engineer> engineerDualList;

	/** The TaskDualList. */
	private DualListModel<TaskType> taskTypeDualList;

	/** The areaParameter. */
	private SystemParameter areaParameter;

	/** Attribute that determine regionList. */
	private List<Region> regionList;

	/** Attribute that determine districtList. */
	private List<District> districtList;

	/** The listValidations attribute. */
	private List<DetailError> listValidations;

	/** Attribute that determine recordsLimit. */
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
	 * The labor report list.
	 */
	private ViewLaborTaskList laborReportList;
	
	/**
	 * The report labor filter.
	 */
	private ReportLaborDTO reportLaborFilter;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void init() throws BaseException {
		providerSelected = new Provider();
		providerList = new ArrayList<Provider>();
		
		providerType = (EnumProviderType) FacesUtil.getSessionVariable(SessionVariable.USER_PROVIDER_TYPE);
		userProvider = ((User) FacesUtil.getSessionVariable(SessionVariable.USER_LOGGED)).getProvider();
		
		// Load providers for supervisor in case
		switch(providerType){
			case NONE:
				providerList = HandlerLookupEjb.getProviderManager().getOrderedActiveCompleteList(ORDERED_NAME_FIELD);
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

		initLaborReportFields();

		technicianList = new ArrayList<Engineer>();

		regionList = new ArrayList<Region>();
		areaParameter = HandlerLookupEjb.getSystemParameterManager().getSystemParameter(EnumSystemParameterName.CODE_AREA);

		if (areaParameter != null) {
			Area area = new Area();
			area.setId(Long.parseLong(areaParameter.getValue()));
			regionList = HandlerLookupEjb.getRegionManager().getRegionByParentArea(area);
		}

		taskTypeCategoryList = new ArrayList<TaskTypeCategory>();
		taskTypeCategoryList = HandlerLookupEjb.getTaskTypeCategoryManager().getOrderedActiveCompleteList(ORDERED_NAME_FIELD);

		listValidations = new ArrayList<DetailError>();
		engineerDualList = new DualListModel<Engineer>(new ArrayList<Engineer>(), new ArrayList<Engineer>());
		taskTypeDualList = new DualListModel<TaskType>(new ArrayList<TaskType>(), new ArrayList<TaskType>());
		
		initReportLaborDto();

		// Getting records limit from system parameters
		recordsLimit = HandlerLookupEjb.getSystemParameterManager().getSystemParameterLongValue(
				EnumSystemParameterName.ASYNC_REPORTS_RECORDS_LIMIT, 
				NumberUtils.LONG_MINUS_ONE
		);
	}

	private void initReportLaborDto() {
		reportLaborFilter = new ReportLaborDTO();
		reportLaborFilter.setLabor(new Labor());
		reportLaborFilter.getLabor().setTask(new Task());
		reportLaborFilter.getLabor().setLaborType(new LaborType());
	}
	
	/**
	 * Builds the restrictions.
	 *
	 * @param reportLaborFilter
	 *            the report labor filter
	 * @return the restrictions dto
	 */
	private RestrictionsDto buildRestrictions(ReportLaborDTO reportLaborFilter){
		
		IManagerViewLaborTaskRemote managerViewLabor = (IManagerViewLaborTaskRemote) HandlerLookupEjb
				.getManagerInstance(IManagerViewLaborTaskRemote.EJB_NAME,
						IManagerViewLaborTaskRemote.class);
		
		List<Long> searchEngineerSelectedList = getEngineerSelectedList();
		List<Provider> allowProviders = new ArrayList<Provider>();
		
		if(providerSelected != null && providerSelected.getId() != null)
			allowProviders.add(providerSelected);
		else
			CollectionUtil.addAllIfNotNull(allowProviders, providerList);
		
		List<TaskType> searchTaskTypeList = taskTypeDualList.getTarget();
		List<Long> taskTypeSelectedList = null;
		
		if (searchTaskTypeList != null && !searchTaskTypeList.isEmpty()) {
			taskTypeSelectedList = getTaskTypeSearchList(searchTaskTypeList);
		}
		
		return managerViewLabor.buildRestrictions(allowProviders, reportLaborFilter, taskTypeSelectedList, searchEngineerSelectedList);
	}
	
	/**
	 * Clean filter.
	 */
	public void cleanFilter(){
		try {
			initReportLaborDto();
			providerSelected = new Provider();
			taskTypeDualList = new DualListModel<TaskType>(new ArrayList<TaskType>(),new ArrayList<TaskType>());
			engineerDualList = new DualListModel<Engineer>(new ArrayList<Engineer>(),new ArrayList<Engineer>());
			laborReportList = new ViewLaborTaskList(Boolean.FALSE,Boolean.FALSE);
		} catch (Exception e) {
			LOGGER.error("Error cleaning the filter",e);
		}
	}
	
	/**
	 * Gets the task type search list.
	 *
	 * @param searchTaskTypeList
	 *            the search task type list
	 * @return the task type search list
	 */
	private List<Long> getTaskTypeSearchList(List<TaskType> searchTaskTypeList) {
		List<Long> taskTypeSelectedList = new ArrayList<Long>();
		for (TaskType taskType : searchTaskTypeList) {
			taskTypeSelectedList.add(taskType.getId());
		}
		return taskTypeSelectedList;
	}

	/**
	 * Gets the engineer selected list.
	 *
	 * @return the engineer selected list
	 */
	private List<Long> getEngineerSelectedList(){
		List<Long> engineerSelectedList = new ArrayList<Long>();
		
		if(engineerDualList.getTarget() != null && !engineerDualList.getTarget().isEmpty()){
			
			for (Engineer engineer : engineerDualList.getTarget()) {
				engineerSelectedList.add(engineer.getId());				
			}
		}
		
		return engineerSelectedList;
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

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		RestrictionsDto restDto = buildRestrictions(reportLaborFilter);
		
		laborReportList = new ViewLaborTaskList(Boolean.TRUE, Boolean.FALSE);
		laborReportList.setRestrictions(restDto.getRestrictionList());
		laborReportList.setQueryParams(restDto.getParams());
		
		LOGGER.debug(
				"Query DataModel\n"
				+ laborReportList.getQuery()
				+ "\n"
				+ ReflectionUtil.toStringObject(laborReportList.getQueryParams())
		);
		
		Boolean result = Boolean.FALSE;
		Boolean limitExceeds = Boolean.FALSE;
		
		if (NumberUtils.LONG_MINUS_ONE.compareTo(recordsLimit) != 0) {
			
			limitExceeds = laborReportList.resultCountForQueryExceedsLimit(
					laborReportList.getQueryParams(),
					laborReportList.getRestrictions(),
					recordsLimit.intValue()
			);
		}

		//Validate if the total records are greater than the limit allowed 
		if (limitExceeds) {
			result = Boolean.FALSE;
			
			AdminAsyncReportImpl adminAsyncReportImpl = new AdminAsyncReportImpl();
			User user = (User) FacesUtil.getSessionVariable(SessionVariable.USER_LOGGED);
			
			Map<String, Object> asyncQueryParams = new HashMap<String, Object>();
			asyncQueryParams.put(Constants.ASYNC_VIEW_LIST_RESTRICTIONS, laborReportList.getRestrictions());
			asyncQueryParams.put(Constants.ASYNC_VIEW_MAP_PARAMS, laborReportList.getQueryParams());
			
			adminAsyncReportImpl.sendMessageToQueue(asyncQueryParams, ViewLaborTask.class,
					EnumAsyncReportType.LABOR, user);
			
			laborReportList = new ViewLaborTaskList(Boolean.FALSE,Boolean.FALSE);
		} else {
			result = !laborReportList.isEmptyResultList();
			
			if(!result){
				laborReportList = new ViewLaborTaskList(Boolean.FALSE,Boolean.FALSE);
			}
		}
		
		return result;
	}
	
	/**
	 * Inits the ware house material.
	 */
	private void initLaborReportFields() {
		laborType = new LaborType();
		laborReportList = new ViewLaborTaskList(Boolean.FALSE, Boolean.FALSE);
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		laborType = new LaborType();
		providerSelected = null;
		engineerDualList = new DualListModel<Engineer>(new ArrayList<Engineer>(), new ArrayList<Engineer>());
		taskTypeDualList = new DualListModel<TaskType>(new ArrayList<TaskType>(), new ArrayList<TaskType>());
		laborReportList = new ViewLaborTaskList(Boolean.FALSE, Boolean.FALSE);
		
		if (laborReportList.getResultList() != null) {
			laborReportList.getResultList().clear();
		}
		
		initReportLaborDto();
		
		listValidations = new ArrayList<DetailError>();
	}

	/**
	 * On region change.
	 */
	public void onRegionChange() {
		try {
			Region region = reportLaborFilter.getLabor().getTask().getRegion();
			
			if (region != null) {
				districtList = HandlerLookupEjb.getDistrictManager().getDistrictByRegion(region);
			} else {
				districtList = new ArrayList<District>();
			}

		} catch (BasePersistenceException e) {
			LOGGER.error("Error getting the districts of the region", e);
		}
	}

	/**
	 * On category change.
	 */
	public void onCategoryChange() {
		try {
			if (reportLaborFilter.getLabor().getTask().getTaskTypeCategory() != null) {
				List<TaskType> taskTypeList = HandlerLookupEjb.getTaskTypeManager().getTaskTypeByCategory(
						reportLaborFilter.getLabor().getTask().getTaskTypeCategory());

				taskTypeDualList.setSource(taskTypeList);

			} else {
				taskTypeDualList = new DualListModel<TaskType>(new ArrayList<TaskType>(),
						new ArrayList<TaskType>());
			}

		} catch (BasePersistenceException e) {
			LOGGER.error("Error getting the TaskType by its category", e);
		} catch (Exception e) {
			LOGGER.error("Error getting the TaskType by its category", e);
		}
	}

	/**
	 * On provider change.
	 */
	public void onProviderChange() {
		try {
			if (providerSelected != null) {
				List<Engineer> engineerList = HandlerLookupEjb.getEngineerManager().getEngineersByProvider(
						providerSelected);

				engineerDualList = new DualListModel<Engineer>(engineerList, new ArrayList<Engineer>());
			} else {
				engineerDualList = new DualListModel<Engineer>(new ArrayList<Engineer>(),
						new ArrayList<Engineer>());
			}

		} catch (BasePersistenceException e) {
			LOGGER.error("Error getting the Engineer by its provider", e);
		} catch (Exception e) {
			LOGGER.error("Error getting the Engineer by its provider", e);
		}

	}

	/**
	 * Gets the labor report list.
	 *
	 * @return the labor report list
	 */
	public ViewLaborTaskList getLaborReportList() {
		return laborReportList;
	}

	/**
	 * Sets the labor report list.
	 *
	 * @param laborReportList
	 *            the new labor report list
	 */
	public void setLaborReportList(ViewLaborTaskList laborReportList) {
		this.laborReportList = laborReportList;
	}

	/**
	 * Gets the technician list.
	 *
	 * @return the technician list
	 */
	public List<Engineer> getTechnicianList() {
		return technicianList;
	}

	/**
	 * Sets the technician list.
	 *
	 * @param technicianList
	 *            the new technician list
	 */
	public void setTechnicianList(List<Engineer> technicianList) {
		this.technicianList = technicianList;
	}

	/**
	 * Gets the technician selected.
	 *
	 * @return the technician selected
	 */
	public Engineer getTechnicianSelected() {
		return technicianSelected;
	}

	/**
	 * Sets the technician selected.
	 *
	 * @param technicianSelected
	 *            the new technician selected
	 */
	public void setTechnicianSelected(Engineer technicianSelected) {
		this.technicianSelected = technicianSelected;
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
	 * Gets the provider selected.
	 *
	 * @return the provider selected
	 */
	public Provider getProviderSelected() {
		return providerSelected;
	}

	/**
	 * Sets the provider selected.
	 *
	 * @param providerSelected
	 *            the new provider selected
	 */
	public void setProviderSelected(Provider providerSelected) {
		this.providerSelected = providerSelected;
	}

	/**
	 * Gets the list validations.
	 *
	 * @return the list validations
	 */
	public List<DetailError> getListValidations() {
		return listValidations;
	}

	/**
	 * Sets the list validations.
	 *
	 * @param listValidations
	 *            the new list validations
	 */
	public void setListValidations(List<DetailError> listValidations) {
		this.listValidations = listValidations;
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
	 * Gets the labor type.
	 *
	 * @return the labor type
	 */
	public LaborType getLaborType() {
		return laborType;
	}

	/**
	 * Sets the labor type.
	 *
	 * @param laborType
	 *            the new labor type
	 */
	public void setLaborType(LaborType laborType) {
		this.laborType = laborType;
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
	 * Gets the report labor filter.
	 *
	 * @return the report labor filter
	 */
	public ReportLaborDTO getReportLaborFilter() {
		return reportLaborFilter;
	}

	/**
	 * Sets the report labor filter.
	 *
	 * @param reportLaborFilter
	 *            the new report labor filter
	 */
	public void setReportLaborFilter(ReportLaborDTO reportLaborFilter) {
		this.reportLaborFilter = reportLaborFilter;
	}
	
}
