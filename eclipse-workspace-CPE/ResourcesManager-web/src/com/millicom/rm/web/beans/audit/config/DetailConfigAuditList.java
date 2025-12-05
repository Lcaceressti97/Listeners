package com.millicom.rm.web.beans.audit.config;

import java.io.Serializable;

import com.millicom.rm.entity.audit.DetailConfigAudit;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class DetailConfigAuditList extends ListDataModelEditable<DetailConfigAudit> implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<DetailConfigAudit> getManagerPersistence() {
		return HandlerLookupEjb.getDetailConfigAuditManager();
	}

}
