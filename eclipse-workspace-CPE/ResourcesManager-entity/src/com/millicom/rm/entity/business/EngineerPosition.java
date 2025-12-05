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
 * The persistent class for the RM_ENGINEER_POSITION database table.
 * 
 */
@Entity
@Table(name = "RM_ENGINEER_POSITION", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME" }))
public class EngineerPosition extends EntityBase implements Serializable {

	/**
	 * Serial version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "ENGINEER_POSITION_ID", sequenceName = "SEQ_ENGINEER_POSITION", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ENGINEER_POSITION_ID")
	private Long id;

	/**
	 * Name
	 */
	@Column(name = "NAME", nullable = false, length = 50)
	private String name;
	
	/**
	 * Name
	 */
	@Column(name = "MESSAGE",  length = 50)
	private String message;

	/**
	 * Default constructor
	 */
	public EngineerPosition() {
	}
	
	/**
	 * 
	 * @param id
	 */
	public EngineerPosition(Long id) {
		this.id = id;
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
	 * @param message the message to set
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
		return "EngineerPosition [id=" + id + ", name=" + name + "]";
	}

}