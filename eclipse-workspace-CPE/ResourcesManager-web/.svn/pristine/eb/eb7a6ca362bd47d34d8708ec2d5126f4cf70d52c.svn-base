package com.millicom.rm.web.beans.audit.ws;

import java.io.Serializable;

import com.millicom.rm.entity.audit.WSAuditMaster;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class WSAuditMasterList extends ListDataModelEditable<WSAuditMaster> implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<WSAuditMaster> getManagerPersistence() {
		return HandlerLookupEjb.getWSAuditMasterManager();
	}

}
