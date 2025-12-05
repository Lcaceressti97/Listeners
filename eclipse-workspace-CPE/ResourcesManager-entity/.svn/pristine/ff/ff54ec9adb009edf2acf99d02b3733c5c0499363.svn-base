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
 * The persistent class for the RM_TASK_ENGINEER_LIST database table.
 * 
 */
@Entity
@Table(name = "RM_TASK_ENGINEER_LIST", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME" }))
public class TaskEngineerList extends EntityBase implements Serializable {

	/**
	 * Serialization number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "TASK_ENGINEER_LIST_ID", sequenceName = "SEQ_TASK_ENGINEER_LIST", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TASK_ENGINEER_LIST_ID")
	private Long id;

	/**
	 * Name
	 */
	@Column(name = "NAME", nullable = false, length = 50)
	private String name;

	/**
	 * Default constructor
	 */
	public TaskEngineerList() {
		super();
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

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "TaskEngineerList [id=" + id + ", name=" + name + "]";
	}

}