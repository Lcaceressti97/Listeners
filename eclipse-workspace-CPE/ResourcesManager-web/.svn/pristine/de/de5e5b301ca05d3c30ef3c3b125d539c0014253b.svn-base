package com.millicom.rm.web.beans.audit.config;


import java.io.Serializable;

import com.millicom.rm.entity.audit.ConfigurationAudit;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * @author gquinones
 *
 */
public class ConfigurationAuditList extends ListDataModelEditable<ConfigurationAudit> implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<ConfigurationAudit> getManagerPersistence() {
		return HandlerLookupEjb.getConfigAuditManager();
	}
}
