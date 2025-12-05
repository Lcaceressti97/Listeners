package com.millicom.rm.entity.audit;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.millicom.rm.api.entity.EntityBase;

/**
 * The Class WSAuditMaster.
 */
@Entity
@Table(name = "RM_WS_AUDIT_MASTER")
@NamedQueries(value = {
		@NamedQuery(name = WSAuditMaster.NAMED_QUERY_WEB_SERVICE_TO_NOTIFY, query = "SELECT w.webService FROM WSAuditMaster w WHERE w.isAuditable = :IS_AUDITABLE and w.notifyError = :NOTIFY_ERROR and w.status = :STATUS")})
public class WSAuditMaster extends EntityBase implements Serializable {

	public static final String NAMED_QUERY_WEB_SERVICE_TO_NOTIFY = "WEB_SERVICE_TO_NOTIFY";

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The id.
	 */
	@Id
	private Long id;

	/**
	 * The web service.
	 */
	@Column(name = "WEB_SERVICE", length = 100)
	private String webService;

	/**
	 * The is auditable.
	 */
	@Column(name = "IS_AUDITABLE", columnDefinition = "NUMBER(1,0)")
	private Boolean isAuditable;

	/**
	 * The detail.
	 */
	@Column(name = "DETAIL", length = 200)
	private String detail;

	/**
	 * The notify error.
	 */
	@Column(name = "NOTIFY_ERROR")
	private Boolean notifyError;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.entity.EntityBase#getId()
	 */
	@Override
	public Long getId() {
		return id;
	}

	/**
	 * Sets the id.
	 *
	 * @param id
	 *            the new id
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Gets the web service.
	 *
	 * @return the web service
	 */
	public String getWebService() {
		return webService;
	}

	/**
	 * Sets the web service.
	 *
	 * @param webService
	 *            the new web service
	 */
	public void setWebService(String webService) {
		this.webService = webService;
	}

	/**
	 * Gets the checks if is auditable.
	 *
	 * @return the checks if is auditable
	 */
	public Boolean getIsAuditable() {
		return isAuditable;
	}

	/**
	 * Sets the checks if is auditable.
	 *
	 * @param isAuditable
	 *            the new checks if is auditable
	 */
	public void setIsAuditable(Boolean isAuditable) {
		this.isAuditable = isAuditable;
	}

	/**
	 * Gets the detail.
	 *
	 * @return the detail
	 */
	public String getDetail() {
		return detail;
	}

	/**
	 * Sets the detail.
	 *
	 * @param detail
	 *            the new detail
	 */
	public void setDetail(String detail) {
		this.detail = detail;
	}

	/**
	 * Gets the notify error.
	 *
	 * @return the notify error
	 */
	public Boolean getNotifyError() {
		return notifyError;
	}

	/**
	 * Sets the notify error.
	 *
	 * @param notifyError
	 *            the new notify error
	 */
	public void setNotifyError(Boolean notifyError) {
		this.notifyError = notifyError;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "WSAuditMaster [id=" + id + ", webService=" + webService + ", isAuditable=" + isAuditable + "]";
	}

}
