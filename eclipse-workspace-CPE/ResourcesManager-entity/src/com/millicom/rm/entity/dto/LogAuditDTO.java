package com.millicom.rm.entity.dto;

import java.io.Serializable;
import java.util.Date;

import com.millicom.rm.api.enums.EnumActionPersistence;
import com.millicom.rm.entity.audit.ClassConfigAudit;

public class LogAuditDTO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private String userExecutor;
	
	/**
	 * 
	 */
	private EnumActionPersistence typeAction;
	
	/**
	 * 
	 */
	private Date dateEventStart;
	
	/**
	 * 
	 */
	private Date dateEventEnd;
	
	/**
	 * 
	 */
	private ClassConfigAudit entity;
	


	/**
	 * @return
	 */
	public String getUserExecutor() {
		return userExecutor;
	}

	/**
	 * @param userExecutor
	 */
	public void setUserExecutor(String userExecutor) {
		this.userExecutor = userExecutor;
	}

	/**
	 * @return
	 */
	public EnumActionPersistence getTypeAction() {
		return typeAction;
	}

	/**
	 * @param typeAction
	 */
	public void setTypeAction(EnumActionPersistence typeAction) {
		this.typeAction = typeAction;
	}

	/**
	 * @return
	 */
	public Date getDateEventStart() {
		return dateEventStart;
	}

	/**
	 * @param dateEventStart
	 */
	public void setDateEventStart(Date dateEventStart) {
		this.dateEventStart = dateEventStart;
	}

	/**
	 * @return
	 */
	public Date getDateEventEnd() {
		return dateEventEnd;
	}

	/**
	 * @param dateEventEnd
	 */
	public void setDateEventEnd(Date dateEventEnd) {
		this.dateEventEnd = dateEventEnd;
	}

	/**
	 * @return
	 */
	public ClassConfigAudit getEntity() {
		return entity;
	}

	/**
	 * @param entity
	 */
	public void setEntity(ClassConfigAudit entity) {
		this.entity = entity;
	}
	
}
