package com.millicom.rm.web.beans.business.laborReport;

import java.util.HashMap;

import com.millicom.rm.entity.business.view.ViewLaborTask;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.manager.business.IManagerViewLaborTaskRemote;
import com.millicom.rm.web.common.ListDataModelEditable;

public class ViewLaborTaskList extends ListDataModelEditable<ViewLaborTask> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Instantiates a new view labor task list.
	 */
	public ViewLaborTaskList() {
		super();
	}

	/**
	 * Instantiates a new view labor task list.
	 *
	 * @param showData
	 *            the show data
	 * @param showNewRow
	 *            the show new row
	 * @param pageSize
	 *            the page size
	 */
	public ViewLaborTaskList(Boolean showData, Boolean showNewRow,
			Integer pageSize) {
		super(showData, showNewRow, pageSize);
	}

	/**
	 * Instantiates a new view labor task list.
	 *
	 * @param showData
	 *            the show data
	 * @param showNewRow
	 *            the show new row
	 */
	public ViewLaborTaskList(Boolean showData, Boolean showNewRow) {
		super(showData, showNewRow);
	}

	/**
	 * Instantiates a new view labor task list.
	 *
	 * @param showNewRow
	 *            the show new row
	 * @param pageSize
	 *            the page size
	 */
	public ViewLaborTaskList(Boolean showNewRow, Integer pageSize) {
		super(showNewRow, pageSize);
	}

	/**
	 * Instantiates a new view labor task list.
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
	public ViewLaborTaskList(HashMap<String, Object> parameters,
			Boolean showData, Boolean showNewRow, Integer pageSize) {
		super(parameters, showData, showNewRow, pageSize);
	}

	/**
	 * Instantiates a new view labor task list.
	 *
	 * @param parameters
	 *            the parameters
	 * @param showData
	 *            the show data
	 * @param showNewRow
	 *            the show new row
	 */
	public ViewLaborTaskList(HashMap<String, Object> parameters,
			Boolean showData, Boolean showNewRow) {
		super(parameters, showData, showNewRow);
	}

	/**
	 * Instantiates a new view labor task list.
	 *
	 * @param parameters
	 *            the parameters
	 */
	public ViewLaborTaskList(HashMap<String, Object> parameters) {
		super(parameters);
	}

	/**
	 * Instantiates a new view labor task list.
	 *
	 * @param pageSize
	 *            the page size
	 */
	public ViewLaborTaskList(Integer pageSize) {
		super(pageSize);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<ViewLaborTask> getManagerPersistence() {

		IManagerViewLaborTaskRemote managerBean = (IManagerViewLaborTaskRemote) HandlerLookupEjb
				.getManagerInstance(IManagerViewLaborTaskRemote.EJB_NAME,
						IManagerViewLaborTaskRemote.class);

		return managerBean;
	}

}
