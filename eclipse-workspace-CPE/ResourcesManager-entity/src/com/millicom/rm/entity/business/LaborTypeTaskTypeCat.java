package com.millicom.rm.entity.business;

import java.io.Serializable;

import javax.persistence.Column;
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

@Entity
@Table(name = "RM_LABOR_TYPE_TASK_TYPE_CAT", uniqueConstraints = @UniqueConstraint(columnNames = {
		"LABOR_TYPE_ID", "TASK_TYPE_CAT_ID" }))
public class LaborTypeTaskTypeCat extends EntityBase implements Serializable {

	/**
	 * Serial version number
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "LABOR_TYPE_TASK_TYPE_CAT_ID", sequenceName = "SEQ_LABOR_TYPE_TASK_TYPE_CAT",
		allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "LABOR_TYPE_TASK_TYPE_CAT_ID")
	private Long id;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "LABOR_TYPE_ID",nullable=false)
	private LaborType laborType;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "TASK_TYPE_CAT_ID",nullable=false)
	private TaskTypeCategory taskTypeCategory;
	
	@Column(name="EXTERNAL_REF_ID")
	private String externalRefID;
	
	/**
	 * Key from Click
	 */
	@Column(name = "KEY", nullable = true)
	private Long key;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LaborType getLaborType() {
		return laborType;
	}

	public void setLaborType(LaborType laborType) {
		this.laborType = laborType;
	}

	public TaskTypeCategory getTaskTypeCategory() {
		return taskTypeCategory;
	}

	public void setTaskTypeCategory(TaskTypeCategory taskTypeCategory) {
		this.taskTypeCategory = taskTypeCategory;
	}
	
	public String getExternalRefID() {
		return externalRefID;
	}
	
	public void setExternalRefID(String externalRefID) {
		this.externalRefID = externalRefID;
	}
	
	public Long getKey() {
		return key;
	}

	public void setKey(Long key) {
		this.key = key;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "LaborTypeTaskTypeCat [id=" + id + ", laborType=" + laborType
				+ ", taskTypeCategory=" + taskTypeCategory + "]";
	}
	
}
