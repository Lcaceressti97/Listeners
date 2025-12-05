package com.millicom.rm.entity.audit;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.millicom.rm.api.entity.EntityBase;

/**
 * @author gquinones
 *
 */
@Entity
@Table(name = "RM_WS_AUDIT")
@NamedQueries(value = {
		@NamedQuery(name = WSAudit.WS_ERROR_TO_NOTIFY, query = "SELECT w FROM WSAudit w WHERE w.notified = :NOTIFIED and UPPER(w.responseType) != UPPER(:RESPONSE_TYPE_OK) and w.webService IN :WEB_SERVICES ORDER BY w.requestDate")})
public class WSAudit extends EntityBase implements Serializable {

	public static final String WS_ERROR_TO_NOTIFY = "WS_ERROR_TO_NOTIFY";

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Id
	private Long id;

	/**
	 * 
	 */
	@Column(name = "WEB_SERVICE", length = 100)
	private String webService;

	/**
	 * 
	 */
	@Column(name = "REQUEST_DATE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date requestDate;

	/**
	 * 
	 */
	@Column(name = "OBSERVATIONS", length = 500)
	private String observations;

	/**
	 * 
	 */
	@Lob
	@Column(name = "REQUEST")
	private String request;

	/**
	 * 
	 */
	@Lob
	@Column(name = "RESPONSE")
	private String response;

	/**
	 * 
	 */
	@Column(name = "RESPONSE_TYPE", length = 20)
	private String responseType;

	/**
	 * 
	 */
	@Column(name = "SUMMARY_ERROR", length = 300)
	private String summaryError;

	/**
	 * The notified.
	 */
	@Column(name = "NOTIFIED")
	private Boolean notified = Boolean.FALSE;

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
	 * @param id
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return
	 */
	public String getWebService() {
		return webService;
	}

	/**
	 * @param webService
	 */
	public void setWebService(String webService) {
		this.webService = webService;
	}

	/**
	 * @return
	 */
	public Date getRequestDate() {
		return requestDate;
	}

	/**
	 * @param requestDate
	 */
	public void setRequestDate(Date requestDate) {
		this.requestDate = requestDate;
	}

	/**
	 * @return
	 */
	public String getObservations() {
		return observations;
	}

	/**
	 * @param observations
	 */
	public void setObservations(String observations) {
		this.observations = observations;
	}

	/**
	 * @return
	 */
	public String getRequest() {
		return request;
	}

	/**
	 * @param request
	 */
	public void setRequest(String request) {
		this.request = request;
	}

	/**
	 * @return
	 */
	public String getResponse() {
		return response;
	}

	/**
	 * @param response
	 */
	public void setResponse(String response) {
		this.response = response;
	}

	/**
	 * @return
	 */
	public String getResponseType() {
		return responseType;
	}

	/**
	 * @param responseType
	 */
	public void setResponseType(String responseType) {
		this.responseType = responseType;
	}

	/**
	 * @return
	 */
	public String getSummaryError() {
		return summaryError;
	}

	/**
	 * @param summaryError
	 */
	public void setSummaryError(String summaryError) {
		this.summaryError = summaryError;
	}

	/**
	 * Gets the notified.
	 *
	 * @return the notified
	 */
	public Boolean getNotified() {
		return notified;
	}

	/**
	 * Sets the notified.
	 *
	 * @param notified
	 *            the new notified
	 */
	public void setNotified(Boolean notified) {
		this.notified = notified;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "WSAudit [id=" + id + ", webService=" + webService + ", requestDate=" + requestDate + ", responseType="
				+ responseType + ", notified=" + notified + "]";
	}

}
