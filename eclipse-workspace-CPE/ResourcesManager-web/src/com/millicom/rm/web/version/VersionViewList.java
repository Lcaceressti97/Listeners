/**
 * 
 */
package com.millicom.rm.web.version;

import com.millicom.rm.entity.business.Version;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * @author Administrador
 *
 */
public class VersionViewList extends ListDataModelEditable<Version> {

	public VersionViewList() {
		super();
		super.setShowNewRow(false);
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected IManagerPersistence<Version> getManagerPersistence() {
		// TODO Auto-generated method stub
		return HandlerLookupEjb.getVersionManagerPersistenceBean();
	}

}
