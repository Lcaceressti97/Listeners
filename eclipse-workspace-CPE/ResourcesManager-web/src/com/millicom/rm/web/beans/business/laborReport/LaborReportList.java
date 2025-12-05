package com.millicom.rm.web.beans.business.laborReport;

import com.millicom.rm.entity.business.Labor;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * LaborReportList.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 05-sep-2016 19:21:27 2016
 */
public class LaborReportList extends ListDataModelEditable<Labor> {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Instantiates a new labor report list.
	 */
	public LaborReportList() {
		super();
	}

	/**
	 * Instantiates a new labor report list.
	 *
	 * @param showData the show data
	 * @param showNewRow the show new row
	 */
	public LaborReportList(Boolean showData, Boolean showNewRow) {
		super(showData, showNewRow);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<Labor> getManagerPersistence() {
		return HandlerLookupEjb.getLaborManager();
	}

}
