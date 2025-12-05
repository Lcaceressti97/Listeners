/*
 * Classname: ManagerViewLaborTaskBean.java
 * @version Mar 21, 2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.ejb.manager.business;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.CollectionUtil;
import com.millicom.rm.ejb.manager.ManagerReportPersistence;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.entity.business.view.ViewLaborTask;
import com.millicom.rm.entity.dto.ReportLaborDTO;
import com.millicom.rm.entity.dto.RestrictionsDto;
import com.millicom.rm.interfaces.manager.business.IManagerViewLaborTaskRemote;

@Stateless(mappedName = "managerViewLaborTaskBean")
public class ManagerViewLaborTaskBean extends 
	ManagerReportPersistence<ViewLaborTask> implements IManagerViewLaborTaskRemote {

	/**
	 * 
	 */
	private static final long serialVersionUID = 621913977813205338L;
	
	private static final String TABLE_ALIAS = "viewlabortask";
	
	/**
	 * The logger.
	 */
	private static RMLogger LOGGER = RMLoggerFactory
			.getLogger(ManagerViewLaborTaskBean.class);

	/**
	 * The em.
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerViewLaborTaskRemote#buildRestrictions(com.millicom.rm.entity.business.Provider, com.millicom.rm.entity.dto.ReportLaborDTO, java.util.List, java.util.List)
	 */
	public RestrictionsDto buildRestrictions(List<Provider> allowedProviders, ReportLaborDTO reportLaborFilter,
			List<Long> taskTypeSelectedList, List<Long> searchEngineerSelectedList) {
		
		LOGGER.debug("Start buildRestrictions");
		
		Map<String, Object> params = new HashMap<String, Object>();
		List<String> restrictions = new ArrayList<String>();
		
		if(reportLaborFilter.getLabor().getLaborType() != null){
			String searchLaborCode = reportLaborFilter.getLabor().getLaborType().getCode();
			
			if (StringUtils.isNotEmpty(searchLaborCode)) {
				restrictions.add("LOWER(" + TABLE_ALIAS + ".laborCode) LIKE LOWER(:CODE_VALUE)");
				params.put("CODE_VALUE", normalizeStringForSearch(searchLaborCode));
			}
		}

		String searchOtNumber = reportLaborFilter.getLabor().getWoNumber();

		if (StringUtils.isNotEmpty(searchOtNumber)) {
			restrictions.add("LOWER(" + TABLE_ALIAS + ".otNumber) LIKE LOWER(:CALL_ID)");
			params.put("CALL_ID", normalizeStringForSearch(searchOtNumber));
		}

		if(reportLaborFilter.getLabor().getTask() != null){
			String searchOtCustomer = reportLaborFilter.getLabor().getTask().getCustomer();
			
			if (StringUtils.isNotEmpty(searchOtCustomer)) {
				restrictions.add("LOWER(" + TABLE_ALIAS + ".otCustomerName) LIKE LOWER(:CUSTOMER_VALUE)");
				params.put("CUSTOMER_VALUE", normalizeStringForSearch(searchOtCustomer));
			}
			
			String searchOtCustomerCode = reportLaborFilter.getLabor().getTask().getMcCustomerCode();
			
			if (StringUtils.isNotEmpty(searchOtCustomerCode)) {
				restrictions.add("LOWER(" + TABLE_ALIAS + ".otCustomerCode) LIKE LOWER(:MC_CUSTOMER_CODE)");
				params.put("MC_CUSTOMER_CODE", normalizeStringForSearch(searchOtCustomerCode));
			}
			
			Region searchRegion = reportLaborFilter.getLabor().getTask().getRegion();
			
			if (searchRegion != null && searchRegion.getId() != null) {
				restrictions.add("" + TABLE_ALIAS + ".otRegionId = :REGION_VALUE");
				params.put("REGION_VALUE", searchRegion.getId());
			}
			
			District searchDistrict = reportLaborFilter.getLabor().getTask().getDistrict();
			
			if (searchDistrict != null && searchDistrict.getId() != null) {
				restrictions.add("" + TABLE_ALIAS + ".otDistrictId = :DISTRICT_VALUE");
				params.put("DISTRICT_VALUE", searchDistrict.getId());
			}
			
			TaskTypeCategory searchTaskTypeCategory = reportLaborFilter.getLabor().getTask().getTaskTypeCategory();
			
			if (searchTaskTypeCategory != null && searchTaskTypeCategory.getId() != null) {
				restrictions.add("" + TABLE_ALIAS + ".otTypeCategoryId = :CATEGORY ");
				params.put("CATEGORY", searchTaskTypeCategory.getId());
			}
		}
		
		if (searchEngineerSelectedList != null && !searchEngineerSelectedList.isEmpty()) {
			restrictions.add("" + TABLE_ALIAS + ".engineerId IN :ENGINEERS_ID");
			params.put("ENGINEERS_ID", searchEngineerSelectedList);

		} else if(allowedProviders != null) {
			restrictions.add("" + TABLE_ALIAS + ".providerId IN :PROVIDERS");
			params.put("PROVIDERS", CollectionUtil.getIdsList(allowedProviders));
		}

		if (taskTypeSelectedList != null && !taskTypeSelectedList.isEmpty()) {
			restrictions.add("" + TABLE_ALIAS + ".taskTypeId IN :TYPES_ID");
			params.put("TYPES_ID", taskTypeSelectedList);
		}

		Date searchOpenDateStart = reportLaborFilter.getOpenDateStart();
		Date searchOpenDateEnd = reportLaborFilter.getOpenDateEnd();

		if (searchOpenDateStart != null || searchOpenDateEnd != null) {

			Date newSearchOpenDateStart = defaultIfNullMinDate(searchOpenDateStart, searchOpenDateEnd);
			Date newSearchOpenDateEnd = defaultIfNullMaxDate(searchOpenDateEnd, searchOpenDateStart);

			restrictions.add("" + TABLE_ALIAS + ".openDate BETWEEN :OPEN_START_DATE and :OPEN_END_DATE ");
			params.put("OPEN_START_DATE", newSearchOpenDateStart);
			params.put("OPEN_END_DATE", newSearchOpenDateEnd);
		}

		Date searchClosingDateStart = reportLaborFilter.getClosingDateStart();
		Date searchClosingDateFinish = reportLaborFilter.getClosingDateFinish();

		if (searchClosingDateStart != null || searchClosingDateFinish != null) {
			Date newSearchClosingDateStart = defaultIfNullMinDate(searchClosingDateStart, searchClosingDateFinish);
			Date newSearchClosingDateFinish = defaultIfNullMaxDate(searchClosingDateFinish, searchClosingDateStart);

			restrictions.add("" + TABLE_ALIAS + ".finishDate BETWEEN :CLOSING_START_DATE and :CLOSING_END_DATE ");
			params.put("CLOSING_START_DATE", newSearchClosingDateStart);
			params.put("CLOSING_END_DATE", newSearchClosingDateFinish);
		}

		Date searchAssigmentDateStart = reportLaborFilter.getCreationLaborDateStart();
		Date searchAssigmentDateFinish = reportLaborFilter.getCreationLaborDateFinish();

		if (searchAssigmentDateStart != null || searchAssigmentDateFinish != null) {
			Date newSearchAssigmentDateStart = defaultIfNullMinDate(searchAssigmentDateStart, searchAssigmentDateFinish);
			Date newSearchAssigmentDateFinish = defaultIfNullMaxDate(searchAssigmentDateFinish, searchAssigmentDateStart);

			restrictions.add("" + TABLE_ALIAS + ".creationLaborDate BETWEEN :ASSIGMENT_START_DATE and :ASSIGMENT_END_DATE ");
			params.put("ASSIGMENT_START_DATE", newSearchAssigmentDateStart);
			params.put("ASSIGMENT_END_DATE", newSearchAssigmentDateFinish);
		}

		restrictions.add("" + TABLE_ALIAS + ".status = :STATUS");
		params.put("STATUS", EnumStatus.ACTIVE);

		return new RestrictionsDto(restrictions, params);
	}
	
}
