package com.millicom.rm.entity.business;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;

/**
 * The persistent class for the RM_ASSIGNMENT_ENGINEER database table.
 * 
 * @author stefanini
 * 
 */
@Entity
@Table(name = "RM_ASSIGNMENT_ENGINEER", uniqueConstraints = @UniqueConstraint(columnNames = {
		"ASSIGNMENT_ID", "ENGINEER_ID" }))
public class AssignmentEngineer extends EntityBase implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * id attribute
	 */
	@Id
	@SequenceGenerator(name = "ASSIGNMENT_ENGINEER_ID", sequenceName = "SEQ_ASSIGNMENT_ENGINEER", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ASSIGNMENT_ENGINEER_ID")
	private Long id;

	/**
	 * assignment attribute
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ASSIGNMENT_ID",nullable=false)
	private Assignment assignment;

	/**
	 * engineer attribute
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ENGINEER_ID",nullable=false)
	private Engineer engineer;

	/**
	 * 
	 */
	public AssignmentEngineer() {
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
	 * @return the assignment
	 */
	public Assignment getAssignment() {
		return assignment;
	}

	/**
	 * @param assignment
	 *            the assignment to set
	 */
	public void setAssignment(Assignment assignment) {
		this.assignment = assignment;
	}

	/**
	 * @return the engineer
	 */
	public Engineer getEngineer() {
		return engineer;
	}

	/**
	 * @param engineer
	 *            the engineer to set
	 */
	public void setEngineer(Engineer engineer) {
		this.engineer = engineer;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "RmAssignmentEngineer [id=" + id + ", assignment=" + assignment
				+ ", engineer=" + engineer + "]";
	}

}