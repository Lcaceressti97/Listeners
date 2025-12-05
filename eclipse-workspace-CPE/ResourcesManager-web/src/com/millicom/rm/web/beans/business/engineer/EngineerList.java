package com.millicom.rm.web.beans.business.engineer;

import java.io.Serializable;

import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class EngineerList extends ListDataModelEditable<Engineer> implements
		Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<Engineer> getManagerPersistence() {
		return HandlerLookupEjb.getEngineerManager();
	}
}
