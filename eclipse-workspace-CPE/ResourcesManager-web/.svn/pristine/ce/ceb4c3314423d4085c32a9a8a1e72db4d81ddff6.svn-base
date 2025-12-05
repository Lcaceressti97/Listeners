package com.millicom.rm.web.beans.business.provider;

import java.io.Serializable;

import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author mcepeda
 *
 */
public class ProviderList extends ListDataModelEditable<Provider> implements
		Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<Provider> getManagerPersistence() {
		return HandlerLookupEjb.getProviderManager();
	}
}
