package com.millicom.rm.entity.async;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;

/**
 * 
 * @author gquinones
 */
@Entity
@Table(name = "RM_JOB", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME" }))
public class Job extends EntityBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "JOB_ID")
	@SequenceGenerator(name="JOB_ID", sequenceName="SEQ_JOB", initialValue=1, allocationSize=1)
	private Long id;
	
	/**
	 * 
	 */
	@Column(name = "NAME", length = 50, nullable=false)
	private String name;
	
	/**
	 * 
	 */
	@OneToOne(fetch = FetchType.EAGER,cascade=CascadeType.REFRESH)
	@JoinColumn(name = "JOB_CLASS_ID", nullable = true)
	private JobClass jobClass;
	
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
	public String getName() {
		return name;
	}

	/**
	 * @param name
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return
	 */
	public JobClass getJobClass() {
		return jobClass;
	}

	/**
	 * @param jobClass
	 */
	public void setJobClass(JobClass jobClass) {
		this.jobClass = jobClass;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "Job [id=" + id + ", name=" + name + "]";
	}
}