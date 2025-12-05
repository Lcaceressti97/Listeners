package com.millicom.rm.api.audit;

import java.io.Serializable;
import java.util.Date;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumActionPersistence;

/**
 * Class to store the audit information
 * 
 * @author gquinones
 *
 */
public class DetailAudit implements Serializable {
	

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The userExecutor
	 */
	private String userExecutor;
	
	/**
	 * The sourceHost
	 */
	private String sourceHost;
	
	/**
	 * The sourceCaseUse
	 */
	private String sourceCaseUse;
	
	/**
	 * The typeAction
	 */
	private EnumActionPersistence typeAction;
	
	/**
	 * The dateEvent
	 */
	private Date dateEvent;
	
	/**
	 * The hourEvent
	 */
	private Date hourEvent;
	
	/**
	 * The entity
	 */
	private EntityBase entity;
	
	/**
	 * Default constructor
	 */
	public DetailAudit(){}
	
	/**
	 * @param userExecutor
	 * @param sourceHost
	 * @param sourceCaseUse
	 * @param typeAction
	 * @param fechaEvento
	 * @param entity
	 */
	public DetailAudit(String userExecutor,
			String sourceHost, String sourceCaseUse,
			EnumActionPersistence typeAction, Date fechaEvento,
			EntityBase entity) {
		this.userExecutor = userExecutor;
		this.sourceHost = sourceHost;
		this.sourceCaseUse = sourceCaseUse;
		this.typeAction = typeAction;
		this.dateEvent = fechaEvento;
		this.entity = entity;
	}
	
	
	/**
	 * @param userExecutor
	 * @param sourceHost
	 * @param sourceCaseUse
	 * @param typeAction
	 * @param fechaEvento
	 * @param hourEvent
	 * @param entity
	 */
	public DetailAudit(String userExecutor,
			String sourceHost, String sourceCaseUse,
			EnumActionPersistence typeAction, Date fechaEvento,
			Date hourEvent, EntityBase entity) {
		this.userExecutor = userExecutor;
		this.sourceHost = sourceHost;
		this.sourceCaseUse = sourceCaseUse;
		this.typeAction = typeAction;
		this.dateEvent = fechaEvento;
		this.hourEvent = hourEvent;
		this.entity = entity;
	}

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
	public String getSourceHost() {
		return sourceHost;
	}

	/**
	 * @param sourceHost
	 */
	public void setSourceHost(String sourceHost) {
		this.sourceHost = sourceHost;
	}

	/**
	 * @return
	 */
	public String getSourceCaseUse() {
		return sourceCaseUse;
	}

	/**
	 * @param sourceCaseUse
	 */
	public void setSourceCaseUse(String sourceCaseUse) {
		this.sourceCaseUse = sourceCaseUse;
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
	public Date getDateEvent() {
		return dateEvent;
	}

	/**
	 * @param dateEvent
	 */
	public void setDateEvent(Date dateEvent) {
		this.dateEvent = dateEvent;
	}

	/**
	 * @return
	 */
	public Date getHourEvent() {
		return hourEvent;
	}

	/**
	 * @param hourEvent
	 */
	public void setHourEvent(Date hourEvent) {
		this.hourEvent = hourEvent;
	}

	/**
	 * @return
	 */
	public EntityBase getEntity() {
		return entity;
	}

	/**
	 * @param entity
	 */
	public void setEntity(EntityBase entity) {
		this.entity = entity;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "DetailAudit [userExecutor=" + userExecutor + ", sourceHost="
				+ sourceHost + ", sourceCaseUse=" + sourceCaseUse
				+ ", typeAction=" + typeAction + ", dateEvent=" + dateEvent
				+ ", hourEvent=" + hourEvent + ", entity=" + entity + "]";
	}
}
