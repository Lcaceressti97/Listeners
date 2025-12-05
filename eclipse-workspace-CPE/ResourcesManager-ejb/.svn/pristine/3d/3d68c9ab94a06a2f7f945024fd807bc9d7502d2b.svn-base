/*
 * Classname: ManagerTaskBean.java
 * @version 3/04/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.ejb.manager.business;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.PersistenceContext;
import javax.sql.DataSource;

import org.apache.commons.lang.BooleanUtils;

import com.millicom.rm.api.enums.EnumProviderType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerReportPersistence;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.entity.business.TaskStatus;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.entity.dto.RestrictionsDto;
import com.millicom.rm.entity.dto.TaskDTO;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerTaskRemote;


/**
 * Session Bean implementation class ManagerTaskBean.
 *
 * @author stefanini
 */
@Stateless(mappedName = "managerTaskBean")
public class ManagerTaskBean extends ManagerReportPersistence<Task> implements IManagerTaskRemote {

	/**
	 * The Constant CLOSING_TASK_STATUS.
	 */
	private static final List<String> CLOSING_TASK_STATUS = Arrays.asList("Finalizada", "Cancelado", "Incompleto");

	/** The serialVersionUID attribute. */
	private static final long serialVersionUID = 1L;

	/** The em attribute. */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/** Attribute that determine ds. */
	@Resource(name = "RM_DS")
	private DataSource ds;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerTaskBean.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.api.persistence.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerTaskRemote#buildRestrictions(com.millicom.rm.entity.dto.TaskDTO, java.util.List, com.millicom.rm.entity.business.Provider, com.millicom.rm.api.enums.EnumProviderType, com.millicom.rm.entity.business.Provider, java.util.List)
	 */
	public RestrictionsDto buildRestrictions(TaskDTO taskFilter,
			List<Long> searchEngineerSelectedList, Provider provider,
			EnumProviderType providerType, Provider userProvider,
			List<Long> typeIds) {

		Map<String, Object> params = new HashMap<String, Object>();
		List<String> restrictionsList = new ArrayList<String>();

		String customSealValue = taskFilter.getTask().getCustomSeal();
		
		if (customSealValue != null) {
			restrictionsList.add("LOWER(task.customSeal) LIKE LOWER(:CUSTOM_SEAL)");
			params.put("CUSTOM_SEAL", normalizeStringForSearch(customSealValue));
		}

		String mcCustomerCode = taskFilter.getTask().getMcCustomerCode();
		if (mcCustomerCode != null) {
			restrictionsList.add("LOWER(task.mcCustomerCode) LIKE LOWER(:MC_CUSTOMER_CODE)");
			params.put("MC_CUSTOMER_CODE", normalizeStringForSearch(mcCustomerCode));		
		}

		String callId = taskFilter.getTask().getCallId();
		if (callId != null) {
			restrictionsList.add("LOWER(task.callId) LIKE LOWER(:CALL_ID_VALUE)");
			params.put("CALL_ID_VALUE", normalizeStringForSearch(callId));	
		}

		String city = taskFilter.getTask().getCity();
		
		if (city != null) {
			restrictionsList.add("LOWER(task.city) LIKE LOWER(:CITY_VALUE)");
			params.put("CITY_VALUE", normalizeStringForSearch(city));
		}

		String customer = taskFilter.getTask().getCustomer();
		
		if (customer != null) {
			restrictionsList.add("LOWER(task.customer) LIKE LOWER(:CUSTOMER_VALUE)");
			params.put("CUSTOMER_VALUE", normalizeStringForSearch(customer));	
		}	

		if(searchEngineerSelectedList != null && !searchEngineerSelectedList.isEmpty()){
			restrictionsList.add("task.lastAssignmentEngineerId IN :ENGINEERS_ID");
			params.put("ENGINEERS_ID", searchEngineerSelectedList);	

		} else if(provider != null && provider.getId() != null) {
			
			restrictionsList.add("task.lastAssignmentEngineerId IN (SELECT e.id FROM Engineer e WHERE e.provider.id = :PROVIDER)");
			params.put("PROVIDER", provider.getId());	

		} else if(userProvider != null) {
			
			if(BooleanUtils.isTrue(userProvider.getSupervisor())){
				try {
					List<Provider> providers = HandlerLookupEjb.getProviderManager().getProvidersBySupervisor(userProvider);
					
					if(providers != null && !providers.isEmpty()){						
						List<Long> providersId = new ArrayList<Long>();
						
						for (Provider provider2 : providers) {
							providersId.add(provider2.getId());
						}
						
						
						restrictionsList.add("task.lastAssignmentEngineerId IN (SELECT e.id FROM Engineer e WHERE e.provider.id IN :PROVIDERS)");
						params.put("PROVIDERS", providersId);
					}
					
				} catch (BasePersistenceException e) {
					logger.warn("Error on search providers supervisor", e);
				}	
			} else {
				restrictionsList.add("task.lastAssignmentEngineerId IN (SELECT e.id FROM Engineer e WHERE e.provider.id = :PROVIDER)");
				params.put("PROVIDER", userProvider.getId());	
			}

		}

		Region region = taskFilter.getTask().getRegion();
		
		if (region != null && region.getId() != null) {
			restrictionsList.add("task.region.id = :REGION_VALUE");
			params.put("REGION_VALUE", region.getId());
		}

		District district = taskFilter.getTask().getDistrict();
		
		if (district != null && district.getId() != null) {
			restrictionsList.add("task.district.id = :DISTRICT_VALUE");
			params.put("DISTRICT_VALUE", district.getId());
		}


		TaskStatus taskStatus = taskFilter.getTask().getTaskStatus();
		
		if (taskStatus != null && taskStatus.getId() != null) {
			restrictionsList.add("task.taskStatus.id = :TASK_STATUS_VALUE");
			params.put("TASK_STATUS_VALUE", taskStatus.getId());
		}

		TaskType taskType = taskFilter.getTask().getTaskType();
		
		if (taskType != null && taskType.getId() != null) {
			restrictionsList.add("task.taskType.id = :TASK_TYPE_VALUE");
			params.put("TASK_TYPE_VALUE", taskType.getId());
		}

		if(typeIds != null && !typeIds.isEmpty()){
			restrictionsList.add("task.taskTypeCategory.id IN :TYPES_ID");
			params.put("TYPES_ID", typeIds);

		}

		TaskTypeCategory taskTypeCategory = taskFilter.getTask().getTaskTypeCategory();
		
		if (taskTypeCategory != null && taskTypeCategory.getId() != null) {
			restrictionsList.add("task.taskTypeCategory.id = :TASK_CATEGORY_VALUE");
			params.put("TASK_CATEGORY_VALUE", taskTypeCategory.getId());
		}
		
		
		Date searchOpenDateStart = taskFilter.getOpenDateStart();
		Date searchOpenDateEnd = taskFilter.getOpenDateEnd();

		if (searchOpenDateStart != null || searchOpenDateEnd != null) {

			Date newSearchOpenDateStart = defaultIfNullMinDate(
					searchOpenDateStart, searchOpenDateEnd);
			Date newSearchOpenDateEnd = defaultIfNullMaxDate(searchOpenDateEnd,
					searchOpenDateStart);

			restrictionsList.add("task.openDate BETWEEN :OPEN_START_DATE and :OPEN_END_DATE ");
			params.put("OPEN_START_DATE", newSearchOpenDateStart);
			params.put("OPEN_END_DATE", newSearchOpenDateEnd);
		}

		Date searchClosingDateStart = taskFilter
				.getClosingDateStart();
		Date searchClosingDateFinish = taskFilter
				.getClosingDateFinish();

		if (searchClosingDateStart != null || searchClosingDateFinish != null) {
			Date newSearchClosingDateStart = defaultIfNullMinDate(
					searchClosingDateStart, searchClosingDateFinish);
			Date newSearchClosingDateFinish = defaultIfNullMaxDate(
					searchClosingDateFinish, searchClosingDateStart);

			restrictionsList.add("task.lastStatusUpdate BETWEEN :CLOSING_START_DATE and :CLOSING_END_DATE ");
			restrictionsList.add("task.displayStatus IN :CLOSING_TASK_STATUS ");
			
			params.put("CLOSING_START_DATE", newSearchClosingDateStart);
			params.put("CLOSING_END_DATE", newSearchClosingDateFinish);
			params.put("CLOSING_TASK_STATUS", CLOSING_TASK_STATUS);
		}
		
		restrictionsList.add("task.status = :STATUS");
		params.put("STATUS", EnumStatus.ACTIVE);

		return new RestrictionsDto(restrictionsList, params);
	}
	

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.manager.business.IManagerTaskRemote#
	 * getTaskByCallId(java.lang.String)
	 */
	public Task getTaskByCallId(String callId) {
		Task task = new Task();
		try {
			task = (Task) em
					.createQuery(
							"SELECT task FROM Task task WHERE task.callId = :CALL_ID "
									+ "AND task.status = :STATUS ").setParameter("STATUS", EnumStatus.ACTIVE)
					.setParameter("CALL_ID", callId).getSingleResult();
		} catch (NoResultException e) {
			logger.error("Error getting task by call id", e);
		} catch (NonUniqueResultException e) {
			logger.error("Error getting task by call id", e);
		}
		return task;
	}

}
