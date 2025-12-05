package com.millicom.rm.entity.business;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;

/**
 * The persistent class for the RM_TASK_ENGINEER database table.
 * 
 * @author stefanini
 */
@Entity
@Table(name = "RM_TASK_ENGINEER",uniqueConstraints = @UniqueConstraint(columnNames = { "ENGINEER_ID","TASK_ID" }))
public class TaskEngineer extends EntityBase implements Serializable {

	/**
	 * Serial number version
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * id attribute
	 */
	@Id
	@SequenceGenerator(name = "TASK_ENGINEER_ID", sequenceName = "SEQ_TASK_ENGINEER", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TASK_ENGINEER_ID")
	private Long id;

	/**
	 * engineer attribute
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ENGINEER_ID", nullable=false)
	private Engineer engineer;

	/**
	 * task attribute
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "TASK_ID", nullable=false)
	private Task task;

	/**
	 * taskEngineerList attribute
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "RM_TASK_ENGINEER_LIST_ID", nullable = false)
	private TaskEngineerList taskEngineerList;

	/**
	 * Deafult constructor
	 */
	public TaskEngineer() {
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

	/**
	 * @return the task
	 */
	public Task getTask() {
		return task;
	}

	/**
	 * @param task
	 *            the task to set
	 */
	public void setTask(Task task) {
		this.task = task;
	}

	/**
	 * @return the taskEngineerList
	 */
	public TaskEngineerList getTaskEngineerList() {
		return taskEngineerList;
	}

	/**
	 * @param taskEngineerList
	 *            the taskEngineerList to set
	 */
	public void setTaskEngineerList(TaskEngineerList taskEngineerList) {
		this.taskEngineerList = taskEngineerList;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "TaskEngineer [id=" + id + ", engineer=" + engineer + ", task="
				+ task + ", taskEngineerList=" + taskEngineerList + "]";
	}

}