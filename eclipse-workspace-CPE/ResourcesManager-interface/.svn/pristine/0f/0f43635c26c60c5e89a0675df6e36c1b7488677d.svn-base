/*
 * Classname: IManagerViewMaterialTaskRemote.java
 * @version 15/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.interfaces.manager.business;

import java.util.List;
import java.util.Map;

import javax.ejb.Remote;

import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.view.ViewMaterialTask;
import com.millicom.rm.entity.dto.ReportMaterialsDTO;
import com.millicom.rm.entity.dto.RestrictionsDto;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * The Interface IManagerViewMaterialTaskRemote.
 */
@Remote
public interface IManagerViewMaterialTaskRemote extends
		IManagerPersistence<ViewMaterialTask> {

	/**
	 * The ejb name.
	 */
	public static String EJB_NAME = "managerViewMaterialTaskBean";

	/**
	 * Builds the restrictions.
	 *
	 * @param searchProvider
	 *            the search provider
	 * @param reportMaterialsFilter
	 *            the report materials filter
	 * @param taskTypeSelectedList
	 *            the task type selected list
	 * @param searchEngineerSelectedList
	 *            the search engineer selected list
	 * @return the restrictions dto
	 */
	public RestrictionsDto buildRestrictions(Provider searchProvider,
			ReportMaterialsDTO reportMaterialsFilter,
			List<Long> taskTypeSelectedList,
			List<Long> searchEngineerSelectedList);

	/**
	 * Gets the data for async report.
	 *
	 * @param restrictions
	 *            the restrictions
	 * @param params
	 *            the params
	 * @return the data for async report
	 */
	public List<ViewMaterialTask> getDataForAsyncReport(
			List<String> restrictions, Map<String, Object> params);

}
