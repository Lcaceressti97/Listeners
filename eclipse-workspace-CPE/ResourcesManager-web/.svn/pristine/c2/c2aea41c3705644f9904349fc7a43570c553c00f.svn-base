package com.millicom.rm.web.beans.business.labortype;

import java.io.Serializable;

import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class LaborTypeList extends ListDataModelEditable<LaborType> implements
		Serializable {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<LaborType> getManagerPersistence() {
		return HandlerLookupEjb.getLaborTypeManager();
	}
	
}
