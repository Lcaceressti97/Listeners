/*
 * Classname: ViewMaterialTaskList.java
 * @version 15/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.reportMaterials;

import java.util.HashMap;

import com.millicom.rm.entity.business.view.ViewMaterialTask;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.manager.business.IManagerViewMaterialTaskRemote;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * The Class ViewMaterialTaskList.
 */
public class ViewMaterialTaskList extends
		ListDataModelEditable<ViewMaterialTask> {

	/**
	 * Instantiates a new view material task list.
	 */
	public ViewMaterialTaskList() {
		super();
	}

	/**
	 * Instantiates a new view material task list.
	 *
	 * @param showData
	 *            the show data
	 * @param showNewRow
	 *            the show new row
	 * @param pageSize
	 *            the page size
	 */
	public ViewMaterialTaskList(Boolean showData, Boolean showNewRow,
			Integer pageSize) {
		super(showData, showNewRow, pageSize);
	}

	/**
	 * Instantiates a new view material task list.
	 *
	 * @param showData
	 *            the show data
	 * @param showNewRow
	 *            the show new row
	 */
	public ViewMaterialTaskList(Boolean showData, Boolean showNewRow) {
		super(showData, showNewRow);
	}

	/**
	 * Instantiates a new view material task list.
	 *
	 * @param showNewRow
	 *            the show new row
	 * @param pageSize
	 *            the page size
	 */
	public ViewMaterialTaskList(Boolean showNewRow, Integer pageSize) {
		super(showNewRow, pageSize);
	}

	/**
	 * Instantiates a new view material task list.
	 *
	 * @param parameters
	 *            the parameters
	 * @param showData
	 *            the show data
	 * @param showNewRow
	 *            the show new row
	 * @param pageSize
	 *            the page size
	 */
	public ViewMaterialTaskList(HashMap<String, Object> parameters,
			Boolean showData, Boolean showNewRow, Integer pageSize) {
		super(parameters, showData, showNewRow, pageSize);
	}

	/**
	 * Instantiates a new view material task list.
	 *
	 * @param parameters
	 *            the parameters
	 * @param showData
	 *            the show data
	 * @param showNewRow
	 *            the show new row
	 */
	public ViewMaterialTaskList(HashMap<String, Object> parameters,
			Boolean showData, Boolean showNewRow) {
		super(parameters, showData, showNewRow);
	}

	/**
	 * Instantiates a new view material task list.
	 *
	 * @param parameters
	 *            the parameters
	 */
	public ViewMaterialTaskList(HashMap<String, Object> parameters) {
		super(parameters);
	}

	/**
	 * Instantiates a new view material task list.
	 *
	 * @param pageSize
	 *            the page size
	 */
	public ViewMaterialTaskList(Integer pageSize) {
		super(pageSize);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<ViewMaterialTask> getManagerPersistence() {

		IManagerViewMaterialTaskRemote managerViewMaterial = (IManagerViewMaterialTaskRemote) HandlerLookupEjb
				.getManagerInstance(IManagerViewMaterialTaskRemote.EJB_NAME,
						IManagerViewMaterialTaskRemote.class);

		return managerViewMaterial;
	}

}
