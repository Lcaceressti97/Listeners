package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumTaskErrorStatus;

/**
 * @author gquinones
 *
 */
@Entity
@Table(name="RM_TASK_ERROR")
public class TaskError extends EntityBase implements Serializable{
	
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
	@Column(name = "TASK_NUMBER")
	private Integer taskNumber;
	
	/**
	 * 
	 */
	@Column(name = "DETAIL_ERROR", length = 200)
	private String detailError;
	
	/**
	 * 
	 */
	@Column(name = "STATUS_ERROR", length = 50)
	@Enumerated(EnumType.STRING)
	private EnumTaskErrorStatus statusError;
	
	/**
	 * 
	 */
	@Column(name = "ERROR_DATE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date errorDate;
	
	/**
	 * 
	 */
	@Column(name = "CALL_ID", length = 64)
	private String callId;
	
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

	/* (non-Javadoc)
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
	public Integer getTaskNumber() {
		return taskNumber;
	}

	/**
	 * @param taskNumber
	 */
	public void setTaskNumber(Integer taskNumber) {
		this.taskNumber = taskNumber;
	}

	/**
	 * @return
	 */
	public String getDetailError() {
		return detailError;
	}

	/**
	 * @param detailError
	 */
	public void setDetailError(String detailError) {
		this.detailError = detailError;
	}

	/**
	 * @return
	 */
	public EnumTaskErrorStatus getStatusError() {
		return statusError;
	}

	/**
	 * @param statusError
	 */
	public void setStatusError(EnumTaskErrorStatus statusError) {
		this.statusError = statusError;
	}

	/**
	 * @return
	 */
	public Date getErrorDate() {
		return errorDate;
	}

	/**
	 * @param errorDate
	 */
	public void setErrorDate(Date errorDate) {
		this.errorDate = errorDate;
	}

	/**
	 * @return
	 */
	public String getCallId() {
		return callId;
	}

	/**
	 * @param callId
	 */
	public void setCallId(String callId) {
		this.callId = callId;
	}

	@Override
	public String toString() {
		return "TaskError [id=" + id + ", number=" + taskNumber + "]";
	}
}

	
