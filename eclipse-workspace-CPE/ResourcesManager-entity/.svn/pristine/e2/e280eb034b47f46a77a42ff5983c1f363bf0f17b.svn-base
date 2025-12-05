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
 * The persistent class for the RM_AREA database table.
 * 
 * @author stefanini
 */
@Entity
@Table(name = "RM_AREA", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME" }))
public class Area extends EntityBase implements ISyncEntity,Serializable {

	/**
	 * Serialization version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Primary Key Entity
	 */
	@Id
	@SequenceGenerator(name = "AREA_ID", sequenceName = "SEQ_AREA", initialValue = 1, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "AREA_ID")
	private Long id;

	/**
	 * Key from Click
	 */
	@Column(name = "KEY", nullable = true)
	private Long key;

	/**
	 * Area's name
	 */
	@Column(name = "NAME", length = 64, nullable = false)
	private String name;

	/**
	 * 
	 */
	@Column(name = "REVISION")
	private Integer revision;

	/**
	 * Default constructor
	 */
	public Area() {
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
		return "Area [id=" + id + ", name=" + name + ", revision=" + revision
				+ ", status=" + status + "]";
	}

}