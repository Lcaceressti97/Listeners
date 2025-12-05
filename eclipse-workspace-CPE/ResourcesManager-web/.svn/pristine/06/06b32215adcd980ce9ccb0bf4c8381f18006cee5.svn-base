package com.millicom.rm.web.beans.security.user;


import java.io.Serializable;

import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * @author gquinones
 *
 */
public class UserList extends ListDataModelEditable<User> implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<User> getManagerPersistence() {
		return HandlerLookupEjb.getUserManager();
	}
}
