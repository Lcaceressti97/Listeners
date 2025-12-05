package com.millicom.rm.web.beans.audit.log;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.entity.audit.LogAudit;
import com.millicom.rm.entity.dto.LogAuditDTO;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSearch;

/**
 * 
 * @author gquinones
 *
 */
public class AdminLogAuditImpl implements BehaviorGlobal, BehaviorSearch, Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logAuditList
	 */
	private LogAuditList logAuditList;
	
	/**
	 * The type
	 */
	private LogAudit logAudit;

	/**
	 * The logAuditTarget
	 */
	private LogAuditDTO logAuditFilter;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		logAuditList = new LogAuditList(Boolean.TRUE, Boolean.FALSE);
		logAuditList.setRestrictions(new ArrayList<String>());
		logAuditList.setQueryParams(new HashMap<String, Object>());

		if (logAuditFilter.getUserExecutor() != null && !StringUtils.EMPTY.equals(logAuditFilter.getUserExecutor())) {
			logAuditList.getRestrictions().add("logAudit.userExecutor = :USER_EXECUTOR");
			logAuditList.getQueryParams().put("USER_EXECUTOR", logAuditFilter.getUserExecutor());
		}
		
		if (logAuditFilter.getTypeAction() != null) {
			logAuditList.getRestrictions().add("logAudit.typeAction = :TYPE_ACTION");
			logAuditList.getQueryParams().put("TYPE_ACTION", logAuditFilter.getTypeAction());		
		}
		
		if (logAuditFilter.getEntity() != null) {
			logAuditList.getRestrictions().add("logAudit.entity.id = :ENTITY");
			logAuditList.getQueryParams().put("ENTITY", logAuditFilter.getEntity().getId());		
		}
		
		if (logAuditFilter.getDateEventStart() != null && logAuditFilter.getDateEventEnd() != null) {
			logAuditList.getRestrictions().add("logAudit.dateEvent BETWEEN :START_DATE AND :END_DATE");
			logAuditList.getQueryParams().put("START_DATE", logAuditFilter.getDateEventStart());
			logAuditList.getQueryParams().put("END_DATE", logAuditFilter.getDateEventEnd());
		
		} else if (logAuditFilter.getDateEventStart() != null && logAuditFilter.getDateEventEnd() == null) {
			logAuditList.getRestrictions().add("logAudit.dateEvent >= :START_DATE");
			logAuditList.getQueryParams().put("START_DATE", logAuditFilter.getDateEventStart());			
		
		} else if (logAuditFilter.getDateEventStart() == null && logAuditFilter.getDateEventEnd() != null) {
			logAuditList.getRestrictions().add("logAudit.dateEvent <= :END_DATE");			
			logAuditList.getQueryParams().put("END_DATE", logAuditFilter.getDateEventEnd());
		}
			
		return !logAuditList.isEmptyResultList();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		logAudit = new LogAudit();
		logAuditFilter = new LogAuditDTO();
		logAudit.setStatus(EnumStatus.ACTIVE);
		logAuditList = new LogAuditList(Boolean.TRUE, Boolean.FALSE);
		logAuditList.populateQueryParams(logAudit);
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
	 * 
	 * @return
	 */
	public void viewDetail(LogAudit logAudit) {
		this.logAudit = logAudit;
	}	

	/**
	 * @return
	 */
	public LogAuditList getLogAuditList() {
		return logAuditList;
	}

	/**
	 * @param logAuditList
	 */
	public void setLogAuditList(LogAuditList logAuditList) {
		this.logAuditList = logAuditList;
	}

	/**
	 * @return
	 */
	public LogAudit getLogAudit() {
		return logAudit;
	}

	/**
	 * @param logAudit
	 */
	public void setLogAudit(LogAudit logAudit) {
		this.logAudit = logAudit;
	}

	/**
	 * @return
	 */
	public LogAuditDTO getLogAuditFilter() {
		return logAuditFilter;
	}

	/**
	 * @param logAuditFilter
	 */
	public void setLogAuditFilter(LogAuditDTO logAuditFilter) {
		this.logAuditFilter = logAuditFilter;
	}
}
