package com.millicom.rm.web.beans.business.calendar;

import java.io.Serializable;

import com.millicom.rm.entity.business.Calendar;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author mcepeda
 *
 */
public class CalendarList extends ListDataModelEditable<Calendar> implements Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<Calendar> getManagerPersistence() {
		return HandlerLookupEjb.getCalendarManager();
	}

}
