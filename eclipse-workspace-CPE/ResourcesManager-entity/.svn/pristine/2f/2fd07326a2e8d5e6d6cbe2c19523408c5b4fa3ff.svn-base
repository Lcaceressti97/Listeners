package com.millicom.rm.entity.business;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.entity.ISyncEntity;

/**
 * The persistent class for the RM_NON_AVAILABILITY_TYPE database table.
 * 
 */
@Entity
@Table(name = "RM_NON_AVAILABILITY_TYPE", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME" }))
public class NonAvailabilityType extends EntityBase implements ISyncEntity,Serializable {

	/**
	 * Serial version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "NON_AVAILABILITY_TYPE_ID", sequenceName = "SEQ_NON_AVAILABILITY_TYPE", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "NON_AVAILABILITY_TYPE_ID")
	private Long id;

	/**
	 * Key from Click
	 */
	@Column(name = "KEY", nullable = true)
	private Long key;

	/**
	 * Modifiable
	 */
	@Column(name = "MODIFIABLE")
	private String modifiable;

	/**
	 * Name
	 */
	@Column(name = "NAME", nullable = false, length = 64)
	private String name;

	/**
	 * Revision
	 */
	@Column(name = "REVISION")
	private Integer revision;

	/**
	 * Default constructor
	 */
	public NonAvailabilityType() {
	}

	/**
	 * @return the id
	 */
	@Override
	public Long getId() {
		return id;
	}

	/**
	 * @param id
	 *            the id to set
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
	 * @param key
	 *            the key to set
	 */
	public void setKey(Long key) {
		this.key = key;
	}

	/**
	 * @return the modifiable
	 */
	public String getModifiable() {
		return modifiable;
	}

	/**
	 * @param modifiable
	 *            the modifiable to set
	 */
	public void setModifiable(String modifiable) {
		this.modifiable = modifiable;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name
	 *            the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the revision
	 */
	public Integer getRevision() {
		return revision;
	}

	/**
	 * @param revision
	 *            the revision to set
	 */
	public void setRevision(Integer revision) {
		this.revision = revision;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "NonAvailabilityType [id=" + id + ", modifiable=" + modifiable
				+ ", name=" + name + ", revision=" + revision + ", status="
				+ status + "]";
	}
}