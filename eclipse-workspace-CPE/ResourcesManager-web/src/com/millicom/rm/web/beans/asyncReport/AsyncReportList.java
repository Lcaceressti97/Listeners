package com.millicom.rm.web.beans.asyncReport;

import java.io.Serializable;

import com.millicom.rm.entity.async.AsynchronousReport;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * AsyncReportList.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 05-jun-2016 15:15:46 2016
 */
public class AsyncReportList extends ListDataModelEditable<AsynchronousReport> implements Serializable {

	/** The serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Instantiates a new async report list.
	 */
	public AsyncReportList() {
		super();
	}

	/**
	 * Instantiates a new async report list.
	 *
	 * @param showData
	 *            the show data
	 * @param showNewRow
	 *            the show new row
	 */
	public AsyncReportList(Boolean showData, Boolean showNewRow) {
		super(showData, showNewRow);
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<AsynchronousReport> getManagerPersistence() {
		return HandlerLookupEjb.getAsyncRepotManager();
	}
}
