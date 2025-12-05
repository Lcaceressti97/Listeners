package com.millicom.rm.web.beans.system.params;

import java.io.Serializable;

import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class SystemParameterList extends ListDataModelEditable<SystemParameter> implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<SystemParameter> getManagerPersistence() {
		return HandlerLookupEjb.getSystemParameterManager();
	}

}
