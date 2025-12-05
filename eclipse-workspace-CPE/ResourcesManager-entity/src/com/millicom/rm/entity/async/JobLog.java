package com.millicom.rm.entity.async;

import java.util.Date;

import javax.persistence.CascadeType;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumExecutionStatusJob;

/**
 * 
 * @author gquinones
 */
@Entity
@Table(name = "RM_JOB_LOG")
public class JobLog extends EntityBase implements java.io.Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "JOB_LOG_ID")
	@SequenceGenerator(name="JOB_LOG_ID", sequenceName="SEQ_JOB_LOG", initialValue=1, allocationSize=1)
	private Long id;
	
	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER, cascade=CascadeType.REFRESH)
	@JoinColumn(name = "JOB_ID", nullable = false)
	private Job job;
	
	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER, cascade=CascadeType.REFRESH)
	@JoinColumn(name = "JOB_GROUP_ID", nullable = true)
	private JobGroup jobGroup;
	
	/**
	 * 
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="DATE_START_EXECUTION")
	private Date dateStartExecution;
	
	/**
	 * 
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="DATE_END_EXECUTION")
	private Date dateEndExecution;
	
	/**
	 * 
	 */
	@Column(name = "DETAIL", length = 4000, nullable=false)
	private String detail;
	
	/**
	 * 
	 */
	@Column(name = "EXECUTION_STATUS_JOB", length=20)
	@Enumerated(EnumType.STRING)
	private EnumExecutionStatusJob executionStatusJob;

	/**
	 * @return
	 */
	public Job getJob() {
		return job;
	}

	/**
	 * @param job
	 */
	public void setJob(Job job) {
		this.job = job;
	}

	/**
	 * @return
	 */
	public JobGroup getJobGroup() {
		return jobGroup;
	}

	/**
	 * @param jobGroup
	 */
	public void setJobGroup(JobGroup jobGroup) {
		this.jobGroup = jobGroup;
	}

	/**
	 * @return
	 */
	public Date getDateStartExecution() {
		return dateStartExecution;
	}

	/**
	 * @param dateStartExecution
	 */
	public void setDateStartExecution(Date dateStartExecution) {
		this.dateStartExecution = dateStartExecution;
	}

	/**
	 * @return
	 */
	public Date getDateEndExecution() {
		return dateEndExecution;
	}

	/**
	 * @param dateEndExecution
	 */
	public void setDateEndExecution(Date dateEndExecution) {
		this.dateEndExecution = dateEndExecution;
	}

	/**
	 * @return
	 */
	public String getDetail() {
		return detail;
	}

	/**
	 * @param detail
	 */
	public void setDetail(String detail) {
		this.detail = detail;
	}

	/**
	 * @return
	 */
	public EnumExecutionStatusJob getExecutionStatusJob() {
		return executionStatusJob;
	}

	/**
	 * @param executionStatusJob
	 */
	public void setExecutionStatusJob(EnumExecutionStatusJob executionStatusJob) {
		this.executionStatusJob = executionStatusJob;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.entity.EntityBase#getId()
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
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.api.entity.EntityBase#clone()
	 */
	public JobLog clone(){
		JobLog clone = new JobLog();
		clone.setJob(this.job);
		clone.setJobGroup(this.jobGroup);
		clone.setDateStartExecution(this.dateStartExecution);
		clone.setDateEndExecution(this.dateEndExecution);
		clone.setDetail(this.detail);
		clone.setExecutionStatusJob(this.executionStatusJob);
		
		return clone;
	}
	

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "JobLog [id=" + id + "]";
	}
	
}