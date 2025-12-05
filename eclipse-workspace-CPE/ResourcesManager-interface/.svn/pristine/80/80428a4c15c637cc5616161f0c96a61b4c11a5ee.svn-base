/*
 * Classname: IManagerViewLaborTaskRemote.java
 * @version Mar 21, 2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.interfaces.manager.business;

import java.util.List;
import java.util.Map;

import javax.ejb.Remote;

import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.view.ViewLaborTask;
import com.millicom.rm.entity.dto.ReportLaborDTO;
import com.millicom.rm.entity.dto.RestrictionsDto;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * The Interface IManagerViewLaborTaskRemote.
 */
@Remote
public interface IManagerViewLaborTaskRemote extends IManagerPersistence<ViewLaborTask> {

	/** The ejb name. */
	String EJB_NAME = "managerViewLaborTaskBean";
	
	/**
	 * Builds the restrictions.
	 *
	 * @param allowedProviders the allowed providers
	 * @param reportLaborFilter the report labor filter
	 * @param taskTypeSelectedList the task type selected list
	 * @param searchEngineerSelectedList the search engineer selected list
	 * @return the restrictions dto
	 */
	public RestrictionsDto buildRestrictions(List<Provider> allowedProviders,
			ReportLaborDTO reportLaborFilter,
			List<Long> taskTypeSelectedList,
			List<Long> searchEngineerSelectedList);

	/**
	 * Gets the data for async report.
	 *
	 * @param restrictions the restrictions
	 * @param params the params
	 * @return the data for async report
	 */
	public List<ViewLaborTask> getDataForAsyncReport(
			List<String> restrictions, Map<String, Object> params);
	
}
