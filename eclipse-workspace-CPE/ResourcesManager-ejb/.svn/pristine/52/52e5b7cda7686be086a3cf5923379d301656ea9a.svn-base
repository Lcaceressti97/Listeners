/*
 * Classname: ManagerViewMaterialTaskBean.java
 * @version 15/03/2017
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

import org.apache.commons.lang.BooleanUtils;
import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.enums.EnumMaterialStatus;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerReportPersistence;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.entity.business.view.ViewMaterialTask;
import com.millicom.rm.entity.dto.ReportMaterialsDTO;
import com.millicom.rm.entity.dto.RestrictionsDto;
import com.millicom.rm.interfaces.manager.business.IManagerViewMaterialTaskRemote;

/**
 * The Class ManagerViewMaterialTaskBean.
 */
@Stateless(mappedName = "managerViewMaterialTaskBean")
public class ManagerViewMaterialTaskBean extends
	ManagerReportPersistence<ViewMaterialTask> implements IManagerViewMaterialTaskRemote {
	
	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1370755066547551194L;

	/**
	 * The logger.
	 */
	private static RMLogger LOGGER = RMLoggerFactory
			.getLogger(ManagerViewMaterialTaskBean.class);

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
	 * @see com.millicom.rm.interfaces.manager.business.IManagerViewMaterialTaskRemote#buildRestrictions(com.millicom.rm.entity.business.Provider, com.millicom.rm.entity.dto.ReportMaterialsDTO, java.util.List, java.util.List, java.util.HashMap)
	 */
	public RestrictionsDto buildRestrictions(Provider searchProvider,
			ReportMaterialsDTO reportMaterialsFilter,
			List<Long> taskTypeSelectedList,
			List<Long> searchEngineerSelectedList) {
		
		LOGGER.debug("Start buildRestrictions");
		
		Map<String, Object> params = new HashMap<String, Object>();
		List<String> restricciones = new ArrayList<String>();

		String searchMaterialCode = reportMaterialsFilter
				.getWarehouseMaterial().getCode();

		if (StringUtils.isNotEmpty(searchMaterialCode)) {
			restricciones
					.add("LOWER(viewmaterialtask.materialCode) LIKE LOWER(:CODE_VALUE)");
			params.put("CODE_VALUE",
					normalizeStringForSearch(searchMaterialCode));
		}

		String searchOtNumber = reportMaterialsFilter.getWarehouseMaterial()
				.getCallId();

		if (StringUtils.isNotEmpty(searchOtNumber)) {
			restricciones
					.add("LOWER(viewmaterialtask.otNumber) LIKE LOWER(:CALL_ID)");
			params.put("CALL_ID", normalizeStringForSearch(searchOtNumber));
		}

		String searchOtCustomer = reportMaterialsFilter.getWarehouseMaterial()
				.getTask().getCustomer();

		if (StringUtils.isNotEmpty(searchOtCustomer)) {
			restricciones
					.add("LOWER(viewmaterialtask.otCustomerName) LIKE LOWER(:CUSTOMER_VALUE)");
			params.put("CUSTOMER_VALUE",
					normalizeStringForSearch(searchOtCustomer));
		}

		String searchOtCustomerCode = reportMaterialsFilter
				.getWarehouseMaterial().getTask().getMcCustomerCode();

		if (StringUtils.isNotEmpty(searchOtCustomerCode)) {
			restricciones
					.add("LOWER(viewmaterialtask.otCustomerCode) LIKE LOWER(:MC_CUSTOMER_CODE)");
			params.put("MC_CUSTOMER_CODE",
					normalizeStringForSearch(searchOtCustomerCode));
		}
		
			
		String searchSerial = reportMaterialsFilter
				.getWarehouseMaterial().getSerial();

		if (StringUtils.isNotEmpty(searchSerial)) {
			restricciones
					.add("LOWER(viewmaterialtask.materialSerial) LIKE LOWER(:MATERIAL_SERIAL)");
			params.put("MATERIAL_SERIAL",
					normalizeStringForSearch(searchSerial));
		}

		EnumMaterialStatus searchMaterialStatus = reportMaterialsFilter
				.getWarehouseMaterial().getMaterialStatus();

		if (searchMaterialStatus != null) {
			restricciones
					.add("viewmaterialtask.materialStatus = :MATERIAL_STATUS");
			params.put("MATERIAL_STATUS", searchMaterialStatus);
		}

		if (searchEngineerSelectedList != null
				&& !searchEngineerSelectedList.isEmpty()) {

			restricciones
					.add("viewmaterialtask.materialRmEngineerId IN :ENGINEERS_ID");
			params.put("ENGINEERS_ID", searchEngineerSelectedList);

		} else if(searchProvider != null) {

			if (BooleanUtils.isTrue(searchProvider.getSupervisor())) {

				restricciones
						.add("viewmaterialtask.materialSupervisorId = :SUPERVISOR_ID");
				params.put("SUPERVISOR_ID", searchProvider.getId());

			} else {
				restricciones
						.add("viewmaterialtask.materialProviderId = :PROVIDER_ID");
				params.put("PROVIDER_ID", searchProvider.getId());
			}

		}

		Region searchRegion = reportMaterialsFilter.getWarehouseMaterial()
				.getTask().getRegion();

		if (searchRegion != null && searchRegion.getId() != null) {
			restricciones.add("viewmaterialtask.otRegionId = :REGION_VALUE");
			params.put("REGION_VALUE", searchRegion.getId());
		}

		District searchDistrict = reportMaterialsFilter.getWarehouseMaterial()
				.getTask().getDistrict();

		if (searchDistrict != null && searchDistrict.getId() != null) {
			restricciones
					.add("viewmaterialtask.otDistrictId = :DISTRICT_VALUE");
			params.put("DISTRICT_VALUE", searchDistrict.getId());
		}

		TaskTypeCategory searchTaskTypeCategory = reportMaterialsFilter
				.getWarehouseMaterial().getTask().getTaskTypeCategory();

		if (searchTaskTypeCategory != null
				&& searchTaskTypeCategory.getId() != null) {

			restricciones
					.add("viewmaterialtask.otTypeCategoryId = :CATEGORY ");
			params.put("CATEGORY", searchTaskTypeCategory.getId());
		}

		if (taskTypeSelectedList != null && !taskTypeSelectedList.isEmpty()) {
			restricciones.add("viewmaterialtask.otTypeId IN :TYPES_ID");
			params.put("TYPES_ID", taskTypeSelectedList);

		}

		Date searchOpenDateStart = reportMaterialsFilter.getOpenDateStart();
		Date searchOpenDateEnd = reportMaterialsFilter.getOpenDateEnd();

		if (searchOpenDateStart != null || searchOpenDateEnd != null) {

			Date newSearchOpenDateStart = defaultIfNullMinDate(
					searchOpenDateStart, searchOpenDateEnd);
			Date newSearchOpenDateEnd = defaultIfNullMaxDate(searchOpenDateEnd,
					searchOpenDateStart);

			restricciones
					.add("viewmaterialtask.otOpenDate BETWEEN :OPEN_START_DATE and :OPEN_END_DATE ");
			params.put("OPEN_START_DATE", newSearchOpenDateStart);
			params.put("OPEN_END_DATE", newSearchOpenDateEnd);
		}

		Date searchClosingDateStart = reportMaterialsFilter
				.getClosingDateStart();
		Date searchClosingDateFinish = reportMaterialsFilter
				.getClosingDateFinish();

		if (searchClosingDateStart != null || searchClosingDateFinish != null) {
			Date newSearchClosingDateStart = defaultIfNullMinDate(
					searchClosingDateStart, searchClosingDateFinish);
			Date newSearchClosingDateFinish = defaultIfNullMaxDate(
					searchClosingDateFinish, searchClosingDateStart);

			restricciones
					.add("viewmaterialtask.otFinishDate BETWEEN :CLOSING_START_DATE and :CLOSING_END_DATE ");
			params.put("CLOSING_START_DATE", newSearchClosingDateStart);
			params.put("CLOSING_END_DATE", newSearchClosingDateFinish);
		}

		Date searchAssigmentDateStart = reportMaterialsFilter
				.getAssigmentDateStart();
		Date searchAssigmentDateFinish = reportMaterialsFilter
				.getAssigmentDateFinish();

		if (searchAssigmentDateStart != null
				|| searchAssigmentDateFinish != null) {

			Date newSearchAssigmentDateStart = defaultIfNullMinDate(
					searchAssigmentDateStart, searchAssigmentDateFinish);
			Date newSearchAssigmentDateFinish = defaultIfNullMaxDate(
					searchAssigmentDateFinish, searchAssigmentDateStart);

			restricciones
					.add("viewmaterialtask.otStartAssignment BETWEEN :ASSIGMENT_START_DATE and :ASSIGMENT_END_DATE ");
			params.put("ASSIGMENT_START_DATE", newSearchAssigmentDateStart);
			params.put("ASSIGMENT_END_DATE", newSearchAssigmentDateFinish);
		}

		restricciones.add("viewmaterialtask.status = :STATUS");
		params.put("STATUS", EnumStatus.ACTIVE);

		return new RestrictionsDto(restricciones, params);
	}
	
}
