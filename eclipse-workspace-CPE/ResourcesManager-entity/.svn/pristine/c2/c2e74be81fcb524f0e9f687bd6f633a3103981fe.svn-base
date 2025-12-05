package com.millicom.rm.entity.security;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.millicom.rm.api.entity.EntityBase;

/**
 * 
 * @author stefanini
 *
 */
@Entity
@Table(name="RM_LOGIN_MODE")
public class LoginMode extends EntityBase implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Primary Key Entity
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "LOGIN_MODE_ID")
	@SequenceGenerator(name = "LOGIN_MODE_ID", sequenceName = "SEQ_LOGIN_MODE", initialValue = 1, allocationSize = 1)
	private Long id;
	
	/**
	 * Name login mode
	 */
	@Column(name = "NAME", length = 80, nullable = false)
	private String name;
	
	/**
	 * Description parameter
	 */
	@Column(name = "IMPL_CLASS", length = 250, nullable = false)
	private String impl;
	
	/**
	 * Description login mode
	 */
	@Column(name = "DESCRIPTION", length = 250, nullable = true)
	private String description;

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
	public String getImpl() {
		return impl;
	}

	/**
	 * @param impl
	 */
	public void setImpl(String impl) {
		this.impl = impl;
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
}
