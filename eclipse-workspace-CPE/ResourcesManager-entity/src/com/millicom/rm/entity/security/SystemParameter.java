package com.millicom.rm.entity.security;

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

/**
 * Entity to store the system parameters
 * 
 * @author gquinones
 */
@Entity
@Table(name = "RM_SYSTEM_PARAMETER", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME" }))
public class SystemParameter extends EntityBase implements Serializable {

	/**
	 * Serialization version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Primary Key Entity
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SYSTEM_PARAMETER_ID")
	@SequenceGenerator(name = "SYSTEM_PARAMETER_ID", sequenceName = "SEQ_SYSTEM_PARAMETER", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * Name parameter
	 */
	@Column(name = "NAME", length = 80, nullable = false)
	private String name;

	/**
	 * Value parameter
	 */
	@Column(name = "VALUE", length = 250, nullable = false)
	private String value;

	/**
	 * Description parameter
	 */
	@Column(name = "DESCRIPTION", length = 250, nullable = true)
	private String description;

	/**
	 * Default constructor
	 */
	public SystemParameter() {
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
	public String getValue() {
		return value;
	}

	/**
	 * @param value
	 */
	public void setValue(String value) {
		this.value = value;
	}

	/**
	 * @return
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.stefanini.core.api.entity.EntityBase#getId()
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

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.stefanini.core.api.entity.EntityBase#toString()
	 */
	@Override
	public String toString() {
		return "SystemParameter [id=" + id + "]";
	}
}