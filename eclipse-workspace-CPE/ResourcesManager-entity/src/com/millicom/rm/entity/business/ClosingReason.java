package com.millicom.rm.entity.business;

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

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.entity.ISyncEntity;

/**
 * The persistent class for the RM_CLOSING_REASON database table.
 * @author stefanini
 *
 */
@Entity
@Table(name="RM_CLOSING_REASON")
public class ClosingReason extends EntityBase implements ISyncEntity,Serializable{

	/**
	 * Serialization version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name="CLOSING_REASON_ID", sequenceName="SEQ_CLOSING_REASON",initialValue=1, allocationSize=1 )
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="CLOSING_REASON_ID")
	private Long id;
	
	/**
	 * Key from Click
	 */
	@Column(name="KEY",nullable=true)
	private Long key;

	/**
	 * Description
	 */
	@Column(name="DESCRIPTION",length=100)
	private String description;

	/**
	 * Name
	 */
	@Column(name = "NAME", length = 64, nullable = false)
	private String name;

	/**
	 * ParentTaskType
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "PARENT_TASK_TYPE", nullable = true)
	private TaskType parentTaskType;

	/**
	 * Revision
	 */
	@Column(name="REVISION")
	private Integer revision;
	
	/**
	 * Type
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "CLOSING_REASON_TYPE", nullable = false)
	private ClosingReasonType type;

	/**
	 * 
	 */
	public ClosingReason() {
		super();
	}
	
	/**
	 * 
	 */
	public ClosingReason(String name) {
		super();
		this.name = name;		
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
	 * @return the key
	 */
	@Override
	public Long getKey() {
		return key;
	}

	/**
	 * @param key the key to set
	 */
	public void setKey(Long key) {
		this.key = key;
	}


	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}


	/**
	 * @param description the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}


	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}


	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}


	/**
	 * @return the parentTaskType
	 */
	public TaskType getParentTaskType() {
		return parentTaskType;
	}


	/**
	 * @param parentTaskType the parentTaskType to set
	 */
	public void setParentTaskType(TaskType parentTaskType) {
		this.parentTaskType = parentTaskType;
	}


	/**
	 * @return the revision
	 */
	public Integer getRevision() {
		return revision;
	}


	/**
	 * @param revision the revision to set
	 */
	public void setRevision(Integer revision) {
		this.revision = revision;
	}
	
	/**
	 * @return the type
	 */
	public ClosingReasonType getType() {
		return type;
	}

	/**
	 * @param type the type to set
	 */
	public void setType(ClosingReasonType type) {
		this.type = type;
	}
	

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "ClosingReason [id=" + id + ", key=" + key + ", description="
				+ description + ", name=" + name + ", parentTaskType="
				+ parentTaskType + ", revision=" + revision + ", type=" + type
				+ "]";
	}	
}
