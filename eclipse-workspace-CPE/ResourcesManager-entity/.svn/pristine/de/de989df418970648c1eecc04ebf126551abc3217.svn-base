package com.millicom.rm.entity.async;

import java.io.File;
import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumAsyncReportStatus;
import com.millicom.rm.api.enums.EnumAsyncReportType;
import com.millicom.rm.api.enums.EnumAttachmentType;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.entity.annotation.Bundle;
import com.millicom.rm.entity.security.User;

/**
 * AsynchronousReport.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 16-jun-2016 15:32:57 2016
 */
@Entity
@Table(name="RM_ASYNC_REPORT")
public class AsynchronousReport extends EntityBase implements Serializable {


	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
	/** Attribute that determine id. */
	@Id
	@SequenceGenerator(name="ASYNC_REPORT_ID", sequenceName="SEQ_ASYNC_REPORT", initialValue=1, allocationSize=1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ASYNC_REPORT_ID")
	@Bundle(label="bundle.asyncReport.id")
	private Long id;

	/** Attribute that determine reportStatus. */
	@Column(name = "REPORT_STATUS", length = 10, nullable = false)
	@Enumerated(EnumType.STRING)
	@Bundle(label="bundle.asyncReport.reportStatus")
	private EnumAsyncReportStatus reportStatus;
	
	/** Attribute that determine type. */
	@Column(name = "TYPE", length = 10, nullable = false)
	@Enumerated(EnumType.STRING)
	@Bundle(label="bundle.asyncReport.type")
	private EnumAsyncReportType type;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "USER_ID")
	private User user;

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.entity.EntityBase#getId()
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Sets the id.
	 *
	 * @param id the new id
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Gets the report status.
	 *
	 * @return the report status
	 */
	public EnumAsyncReportStatus getReportStatus() {
		return reportStatus;
	}

	/**
	 * Sets the report status.
	 *
	 * @param reportStatus the new report status
	 */
	public void setReportStatus(EnumAsyncReportStatus reportStatus) {
		this.reportStatus = reportStatus;
	}

	/**
	 * Gets the type.
	 *
	 * @return the type
	 */
	public EnumAsyncReportType getType() {
		return type;
	}

	/**
	 * Sets the type.
	 *
	 * @param type the new type
	 */
	public void setType(EnumAsyncReportType type) {
		this.type = type;
	}
	
	/**
	 * Gets user creates report
	 * 
	 * @return user
	 */
	public User getUser() {
		return user;
	}
	
	/**
	 * Sets user creates report
	 * 
	 * @param user
	 */
	public void setUser(User user) {
		this.user = user;
	}
	
	/**
	 * Validate file exist. This method is used to disable the download file
	 * link in the asynchronous if the file does not exist
	 * 
	 * @return the boolean
	 */
	public Boolean getValidateFileExist(){
		Boolean exist = Boolean.FALSE;
		if(this.id != null){
			String filePath = Constants.ASYNC_REPORT_SUFFIX + id + "."
					+ EnumAttachmentType.XLSX.getExtension();
			File file = new File(filePath);
			exist = file.exists();
		}
		return exist;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "AsynchronousReport [id=" + id + ", reportStatus=" + reportStatus + ", type=" + type + "]";
	}
}
