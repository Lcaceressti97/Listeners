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

/**
 * The persistent class for the RM_CONTRACT_TYPE database table.
 * 
 * @author stefanini
 */
@Entity
@Table(name = "RM_MC_CONTRACT_TYPE", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME" }))
public class MCContractType extends EntityBase implements Serializable {

	/**
	 * Serialization version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "MC_CONTRACT_TYPE_ID", sequenceName = "SEQ_MC_CONTRACT_TYPE")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "MC_CONTRACT_TYPE_ID")
	private Long id;

	/**
	 * name
	 */
	@Column(name = "NAME", nullable = false, length = 64)
	private String name;

	/**
	 * message
	 */
	@Column(name = "MESSAGE", nullable = false, length = 64)
	private String message;

	/**
	 * Default constructor
	 */
	public MCContractType() {
		super();
	}
	
	/**
	 * @param name
	 */
	public MCContractType(String name) {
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
	 * @param id
	 *            the id to set
	 */
	public void setId(Long id) {
		this.id = id;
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
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * @param message
	 *            the message to set
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "MCContractType [id=" + id + ", name=" + name + "]";
	}

}
