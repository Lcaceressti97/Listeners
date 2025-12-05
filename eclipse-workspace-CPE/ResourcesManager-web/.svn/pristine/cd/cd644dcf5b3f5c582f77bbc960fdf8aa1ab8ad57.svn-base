package com.millicom.rm.web.beans.audit.ws;

import java.io.Serializable;

import com.millicom.rm.entity.audit.WSAudit;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class WSAuditList extends ListDataModelEditable<WSAudit> implements Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
		
	/**
	 * 
	 */
	public WSAuditList() {
		super();
	}

	/**
	 * @param showData
	 * @param showNewRow
	 */
	public WSAuditList(Boolean showData, Boolean showNewRow) {
		super(showData, showNewRow);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.DataModel#loadData(java.util.Map,
	 * java.util.List, java.util.List, java.lang.Integer, java.lang.Integer)
	 */
	@Override
	protected IManagerPersistence<WSAudit> getManagerPersistence() {
		return HandlerLookupEjb.getWSAuditManager();
	}
}
