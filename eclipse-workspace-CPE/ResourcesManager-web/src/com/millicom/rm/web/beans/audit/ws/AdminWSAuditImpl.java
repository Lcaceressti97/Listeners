package com.millicom.rm.web.beans.audit.ws;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.dto.WSAuditDTO;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.entity.audit.WSAudit;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSearch;

/**
 * 
 * @author gquinones
 *
 */
public class AdminWSAuditImpl implements BehaviorGlobal, BehaviorSearch, Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The wsAuditList
	 */
	private WSAuditList wsAuditList;
	
	/**
	 * The type
	 */
	private WSAudit wsAudit;

	/**
	 * The wsAuditTarget
	 */
	private WSAuditDTO wsAuditFilter;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		wsAuditList = new WSAuditList(Boolean.TRUE, Boolean.FALSE);
		wsAuditList.setRestrictions(new ArrayList<String>());
		wsAuditList.setQueryParams(new HashMap<String, Object>());

		if (wsAuditFilter.getWebService() != null && !StringUtils.EMPTY.equals(wsAuditFilter.getWebService())) {
			wsAuditList.getRestrictions().add("wsAudit.webService = :WEB_SERVICE");
			wsAuditList.getQueryParams().put("WEB_SERVICE", wsAuditFilter.getWebService());
		}
		
		if (wsAuditFilter.getResponseType() != null && !StringUtils.EMPTY.equals(wsAuditFilter.getResponseType())) {
			wsAuditList.getRestrictions().add("wsAudit.responseType = :RESPONSE_TYPE");
			wsAuditList.getQueryParams().put("RESPONSE_TYPE", wsAuditFilter.getResponseType());
		}
		
		if (wsAuditFilter.getRequestDateStart() != null && wsAuditFilter.getRequestDateEnd() != null) {
			wsAuditList.getRestrictions().add("wsAudit.requestDate BETWEEN :START_DATE AND :END_DATE");
			wsAuditList.getQueryParams().put("START_DATE", wsAuditFilter.getRequestDateStart());
			wsAuditList.getQueryParams().put("END_DATE", wsAuditFilter.getRequestDateEnd());
		
		} else if (wsAuditFilter.getRequestDateStart() != null && wsAuditFilter.getRequestDateEnd() == null) {
			wsAuditList.getRestrictions().add("wsAudit.requestDate >= :START_DATE");
			wsAuditList.getQueryParams().put("START_DATE", wsAuditFilter.getRequestDateStart());			
		
		} else if (wsAuditFilter.getRequestDateStart() == null && wsAuditFilter.getRequestDateEnd() != null) {
			wsAuditList.getRestrictions().add("wsAudit.requestDate <= :END_DATE");			
			wsAuditList.getQueryParams().put("END_DATE", wsAuditFilter.getRequestDateEnd());
		}
			
		return !wsAuditList.isEmptyResultList();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		wsAudit = new WSAudit();
		wsAuditFilter = new WSAuditDTO();
		wsAudit.setStatus(EnumStatus.ACTIVE);
		wsAuditList = new WSAuditList(Boolean.TRUE, Boolean.FALSE);
		wsAuditList.populateQueryParams(wsAudit);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init();
	}

	/**
	 * @return the wsAuditList
	 */
	public WSAuditList getWSAuditList() {
		return wsAuditList;
	}

	/**
	 * @param wsAuditList
	 *            the wsAuditList to set
	 */
	public void setWSAuditList(WSAuditList wsAuditList) {
		this.wsAuditList = wsAuditList;
	}
	
	/**
	 * 
	 * @return
	 */
	public void viewDetail(WSAudit wsAudit) {
		this.wsAudit = wsAudit;
	}	

	/**
	 * @return
	 */
	public WSAuditList getWsAuditList() {
		return wsAuditList;
	}

	/**
	 * @param wsAuditList
	 */
	public void setWsAuditList(WSAuditList wsAuditList) {
		this.wsAuditList = wsAuditList;
	}

	/**
	 * @return
	 */
	public WSAudit getWsAudit() {
		return wsAudit;
	}

	/**
	 * @param wsAudit
	 */
	public void setWsAudit(WSAudit wsAudit) {
		this.wsAudit = wsAudit;
	}

	/**
	 * @return
	 */
	public WSAuditDTO getWsAuditFilter() {
		return wsAuditFilter;
	}

	/**
	 * @param wsAuditFilter
	 */
	public void setWsAuditFilter(WSAuditDTO wsAuditFilter) {
		this.wsAuditFilter = wsAuditFilter;
	}
}
