package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.millicom.rm.api.entity.EntityBase;

/**
 * The persistent class for the RM_HISTORY_TASK_STAUS_CHANGE database table.
 * 
 * @author stefanini
 */

@Entity
@Table(name = "RM_HISTORY_TASK_STAUS_CHANGE")
public class HistoricTaskStatusChange extends EntityBase implements
		Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The id
	 */
	@Id
	@SequenceGenerator(name = "HISTORY_TASK_STAUS_CHANGE_ID", sequenceName = "SEQ_HISTORY_TASK_STATUS_CHANGE", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "HISTORY_TASK_STAUS_CHANGE_ID")
	private Long id;

	/**
	 * The task
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "TASK_ID", nullable = false)
	private Task task;

	/**
	 * The oldStatus
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "OLD_STATUS_ID", nullable = false)
	private TaskStatus oldStatus;

	/**
	 * The changeDate
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "CHANGE_DATE", nullable = false)
	private Date changeDate;

	/**
	 * The assignment
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "ASSIGMENT_ID")
	private Assignment assignment;

	/**
	 * The newStatus
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "NEW_STATUS_ID", nullable = false)
	private TaskStatus newStatus;

	/**
	 * The oldDisplayStatus
	 */
	@Column(name = "OLD_DISPLAY_STATUS", length = 50)
	private String oldDisplayStatus;

	/**
	 * The newDisplayStatus
	 */
	@Column(name = "NEW_DISPLAY_STATUS", length = 50)
	private String newDisplayStatus;

	/**
	 * Default constructor
	 */
	public HistoricTaskStatusChange() {
		super();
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
	 * @return the oldStatus
	 */
	public TaskStatus getOldStatus() {
		return oldStatus;
	}

	/**
	 * @param oldStatus
	 *            the oldStatus to set
	 */
	public void setOldStatus(TaskStatus oldStatus) {
		this.oldStatus = oldStatus;
	}

	/**
	 * @return the changeDate
	 */
	public Date getChangeDate() {
		return changeDate;
	}

	/**
	 * @param changeDate
	 *            the changeDate to set
	 */
	public void setChangeDate(Date changeDate) {
		this.changeDate = changeDate;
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
	 * @return the newStatus
	 */
	public TaskStatus getNewStatus() {
		return newStatus;
	}

	/**
	 * @param newStatus
	 *            the newStatus to set
	 */
	public void setNewStatus(TaskStatus newStatus) {
		this.newStatus = newStatus;
	}

	/**
	 * @return the oldDisplayStatus
	 */
	public String getOldDisplayStatus() {
		return oldDisplayStatus;
	}

	/**
	 * @param oldDisplayStatus
	 *            the oldDisplayStatus to set
	 */
	public void setOldDisplayStatus(String oldDisplayStatus) {
		this.oldDisplayStatus = oldDisplayStatus;
	}

	/**
	 * @return the newDisplayStatus
	 */
	public String getNewDisplayStatus() {
		return newDisplayStatus;
	}

	/**
	 * @param newDisplayStatus
	 *            the newDisplayStatus to set
	 */
	public void setNewDisplayStatus(String newDisplayStatus) {
		this.newDisplayStatus = newDisplayStatus;
	}

	/**
	 * @param id
	 *            the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.api.entity.EntityBase#getId()
	 */
	@Override
	public Long getId() {
		return id;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "HistoricTaskStatusChange [id=" + id + ", task=" + task
				+ ", oldStatus=" + oldStatus + ", changeDate=" + changeDate
				+ ", assignment=" + assignment + ", newStatus=" + newStatus
				+ ", oldDisplayStatus=" + oldDisplayStatus
				+ ", newDisplayStatus=" + newDisplayStatus + "]";
	}
	
}
