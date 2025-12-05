/*
 * Classname: SequenceGenerator.java
 * @version 2/05/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.entity.util;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Version;

import com.millicom.rm.api.audit.IAudit;
import com.millicom.rm.entity.enums.EnumSequence;

/**
 * The Class SequenceGenerator.
 */
@Entity
@Table(name="RM_SEQUENCE_GENERATOR")
public class SequenceGenerator implements Serializable, IAudit {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 8727236868145666542L;
	
	/**
	 * The name.
	 */
	@Id
	@Column(name="NAME")
	@Enumerated(EnumType.STRING)
	private EnumSequence name;
	
	/**
	 * The current val.
	 */
	@Column(name="CURRENT_VAL")
	private Long currentVal;
	
	/**
	 * The reserved.
	 */
	@Version
	private Long version;

	public EnumSequence getName() {
		return name;
	}

	public Long getCurrentVal() {
		return currentVal;
	}

	public void setName(EnumSequence name) {
		this.name = name;
	}

	public void setCurrentVal(Long currentVal) {
		this.currentVal = currentVal;
	}

	@Override
	public String toString() {
		return "SequenceGenerator [name=" + name + ", currentVal=" + currentVal
				+ "]";
	}
	
	

}
