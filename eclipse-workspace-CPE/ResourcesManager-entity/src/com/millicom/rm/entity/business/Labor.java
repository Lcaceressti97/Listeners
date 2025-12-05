package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.entity.annotation.Bundle;

/**
 * Labor.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 05-sep-2016 9:13:54 2016
 */
@Entity
@Table(name = "RM_LABOR")
@Cacheable(false)
public class Labor extends EntityBase implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@Id
	@SequenceGenerator(name = "LABOR_ID", sequenceName = "SEQ_LABOR", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "LABOR_ID")
	private Long id;

	/** Attribute that determine woNumber. */
	@Column(name = "WO_NUMBER", length = 64)
	private String woNumber;

	/** Attribute that determine task. */
	@ManyToOne(targetEntity = Task.class)
	@JoinColumn(name = "TASK_ID")
	@Bundle(label = "bundle.labor.task", field = "task.callId-task.customer-task.taskType.name", complexRelation = true, columnOrder = "1,2,3")
	private Task task;

	/** Attribute that determine engineer. */
	@ManyToOne(targetEntity = Engineer.class)
	@JoinColumn(name = "ENGINEER_ID")
	private Engineer engineer;

	/** Attribute that determine provider. */
	@ManyToOne(targetEntity = Provider.class)
	@JoinColumn(name = "PROVIDER_ID")
	@Bundle(label = "bundle.labor.provider", field = "name", columnOrder="4")
	private Provider provider;

	/** Attribute that determine laborType. */
	@ManyToOne(targetEntity = LaborType.class)
	@JoinColumn(name = "LABOR_TYPE_ID")
	@Bundle(label = "bundle.labor.laborType", field = "laborType.code-laborType.description", complexRelation = true,columnOrder="5,6")
	private LaborType laborType;

	/** Attribute that determine quantity. */
	@Column(name = "QUANTITY")
	@Bundle(label = "bundle.labor.quantity",columnOrder="7")
	private Long quantity;

	/** Attribute that determine creationDate. */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "CREATION_DATE")
	private Date creationDate;
	
	/** Attribute that determine isNew. */
	@Transient
	private Boolean isNew;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.api.entity.EntityBase#getId()
	 */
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
	 * Gets the wo number.
	 *
	 * @return the wo number
	 */
	public String getWoNumber() {
		return woNumber;
	}

	/**
	 * Sets the wo number.
	 *
	 * @param woNumber
	 *            the new wo number
	 */
	public void setWoNumber(String woNumber) {
		this.woNumber = woNumber;
	}

	/**
	 * Gets the task.
	 *
	 * @return the task
	 */
	public Task getTask() {
		return task;
	}

	/**
	 * Sets the task.
	 *
	 * @param task
	 *            the new task
	 */
	public void setTask(Task task) {
		this.task = task;
	}

	/**
	 * Gets the labor type.
	 *
	 * @return the labor type
	 */
	public LaborType getLaborType() {
		return laborType;
	}

	/**
	 * Sets the labor type.
	 *
	 * @param laborType
	 *            the new labor type
	 */
	public void setLaborType(LaborType laborType) {
		this.laborType = laborType;
	}

	/**
	 * Gets the quantity.
	 *
	 * @return the quantity
	 */
	public Long getQuantity() {
		return quantity;
	}

	/**
	 * Sets the quantity.
	 *
	 * @param quantity
	 *            the new quantity
	 */
	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}

	/**
	 * Gets the creation date.
	 *
	 * @return the creation date
	 */
	public Date getCreationDate() {
		return creationDate;
	}

	/**
	 * Gets the engineer.
	 *
	 * @return the engineer
	 */
	public Engineer getEngineer() {
		return engineer;
	}

	/**
	 * Sets the engineer.
	 *
	 * @param engineer
	 *            the new engineer
	 */
	public void setEngineer(Engineer engineer) {
		this.engineer = engineer;
	}

	/**
	 * Gets the provider.
	 *
	 * @return the provider
	 */
	public Provider getProvider() {
		return provider;
	}

	/**
	 * Sets the provider.
	 *
	 * @param provider
	 *            the new provider
	 */
	public void setProvider(Provider provider) {
		this.provider = provider;
	}

	/**
	 * Sets the creation date.
	 *
	 * @param creationDate
	 *            the new creation date
	 */
	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}
	
	/**
	 * Gets the checks if is new.
	 *
	 * @return the checks if is new
	 */
	public Boolean getIsNew() {
		return isNew;
	}

	/**
	 * Sets the checks if is new.
	 *
	 * @param isNew the new checks if is new
	 */
	public void setIsNew(Boolean isNew) {
		this.isNew = isNew;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.api.entity.EntityBase#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.api.entity.EntityBase#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (obj == null || getClass() != obj.getClass())
			return false;
		Labor other = (Labor) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}
}
