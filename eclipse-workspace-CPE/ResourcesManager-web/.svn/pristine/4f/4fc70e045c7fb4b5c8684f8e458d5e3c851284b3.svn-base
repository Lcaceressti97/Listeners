package com.millicom.rm.web.beans.audit.log;

import java.io.Serializable;

import com.millicom.rm.entity.audit.LogAudit;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class LogAuditList extends ListDataModelEditable<LogAudit> implements Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
		
	/**
	 * 
	 */
	public LogAuditList() {
		super();
	}

	/**
	 * @param showData
	 * @param showNewRow
	 */
	public LogAuditList(Boolean showData, Boolean showNewRow) {
		super(showData, showNewRow);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.DataModel#loadData(java.util.Map,
	 * java.util.List, java.util.List, java.lang.Integer, java.lang.Integer)
	 */
	@Override
	protected IManagerPersistence<LogAudit> getManagerPersistence() {
		return HandlerLookupEjb.getLogAuditManager();
	}
}
