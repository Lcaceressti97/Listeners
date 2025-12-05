package com.millicom.rm.web.beans.security.role;


import java.io.Serializable;

import com.millicom.rm.entity.security.Role;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * @author gquinones
 *
 */
public class RoleList extends ListDataModelEditable<Role> implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<Role> getManagerPersistence() {
		return HandlerLookupEjb.getRoleManager();
	}
}
