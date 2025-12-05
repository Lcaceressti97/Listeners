package com.millicom.rm.web.beans.security.menu;


import java.io.Serializable;

import com.millicom.rm.entity.security.Menu;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * @author gquinones
 *
 */
public class MenuList extends ListDataModelEditable<Menu> implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<Menu> getManagerPersistence() {
		return HandlerLookupEjb.getMenuManager();
	}
}
