package com.millicom.rm.entity.async;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;

/**
 * 
 * @author gquinones
 */
@Entity
@Table(name = "RM_JOB_BATCH", uniqueConstraints = @UniqueConstraint(columnNames = { "JOB_GROUP_ID", "JOB_ID" }))
public class JobBatch extends EntityBase implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "JOB_BATCH_ID")
	@SequenceGenerator(name="JOB_BATCH_ID", sequenceName="SEQ_JOB_BATCH", initialValue=1, allocationSize=1)
	private Long id;
	
	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER, cascade=CascadeType.REFRESH, optional=false)
	@JoinColumn(name = "JOB_GROUP_ID", nullable = false)
	private JobGroup jobGroup;
	
	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER, cascade=CascadeType.REFRESH, optional=false)
	@JoinColumn(name = "JOB_ID", nullable = false)
	private Job job;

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
	public Job getJob() {
		return job;
	}

	/**
	 * @param job
	 */
	public void setJob(Job job) {
		this.job = job;
	}

	@Override
	public String toString() {
		return "JobBath [id=" + id + "]";
	}
}