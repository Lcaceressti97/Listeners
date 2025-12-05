package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.millicom.rm.api.entity.EntityBase;



/**
 * The persistent class for the RM_OGM_ERROR database table.
 * 
 */
@Entity
@Table(name="RM_OGM_ERROR")
public class OgmError extends EntityBase implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name="OGM_ERROR_ID",sequenceName="SEQ_OGM_ERROR",allocationSize=1,initialValue=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="OGM_ERROR_ID")
	private Long id;
	
	/**
	 * Id
	 */
	@Column(name = "OUT_GOING_MESSAGE",length = 40)
	private String outgoingMessage;
	
	/**
	 * Id
	 */
	@Column(name = "ERROR",length = 200)
	private String error;
	
	/**
	 * Id
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "ERROR_DATE")
	private Date errorDate;
	
	/**
	 * Id
	 */
	@Column(name="ID_TASK")
	private Long taskId;
	
	/**
	 * Id
	 */
	@Column(name="ID_ASSIGNMENT")
	private Long assignmentId;
	
	/**
	 * Id
	 */
	@Column(name = "REQUEST",length = 4000)
	private String request;
	
	/**
	 * @return the outgoingMessage
	 */
	public String getOutgoingMessage() {
		return outgoingMessage;
	}

	/**
	 * @param outgoingMessage the outgoingMessage to set
	 */
	public void setOutgoingMessage(String outgoingMessage) {
		this.outgoingMessage = outgoingMessage;
	}

	/**
	 * @return the error
	 */
	public String getError() {
		return error;
	}

	/**
	 * @param error the error to set
	 */
	public void setError(String error) {
		this.error = error;
	}

	/**
	 * @return the errorDate
	 */
	public Date getErrorDate() {
		return errorDate;
	}

	/**
	 * @param errorDate the errorDate to set
	 */
	public void setErrorDate(Date errorDate) {
		this.errorDate = errorDate;
	}

	/**
	 * @return the taskId
	 */
	public Long getTaskId() {
		return taskId;
	}

	/**
	 * @param taskId the taskId to set
	 */
	public void setTaskId(Long taskId) {
		this.taskId = taskId;
	}

	/**
	 * @return the assignmentId
	 */
	public Long getAssignmentId() {
		return assignmentId;
	}

	/**
	 * @param assignmentId the assignmentId to set
	 */
	public void setAssignmentId(Long assignmentId) {
		this.assignmentId = assignmentId;
	}

	/**
	 * @return the request
	 */
	public String getRequest() {
		return request;
	}

	/**
	 * @param request the request to set
	 */
	public void setRequest(String request) {
		this.request = request;
	}
	
	/**
	 * @return the id
	 */
	@Override
	public Long getId() {
		return id;
	}


	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * 
	 */
	public OgmError() {
		super();		
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "OgmError [id=" + id + ", outgoingMessage=" + outgoingMessage
				+ ", error=" + error + ", errorDate=" + errorDate + ", taskId="
				+ taskId + ", assignmentId=" + assignmentId + ", request="
				+ request + "]";
	}	

}
