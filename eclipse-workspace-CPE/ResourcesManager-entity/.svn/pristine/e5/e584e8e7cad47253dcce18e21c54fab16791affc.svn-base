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
 * The persistent class for the RM_HISTORY_ASSIGNMENT database table.
 * 
 * @author stefanini
 */

@Entity
@Table(name = "RM_HISTORY_ASSIGNMENT")
public class HistoricAssignment extends EntityBase implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The id
	 */
	@Id
	@SequenceGenerator(name = "HISTORY_ASSIGNMENT_ID", sequenceName = "SEQ_HISTORY_ASSIGNMENT", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "HISTORY_ASSIGNMENT_ID")
	private Long id;
	
	/**
	 * Assignment engineers
	 */
	@Column(name = "ASSIGNMENT_ENGINEERS", length = 128)
	private String assignmentEngineers;
	
	/**
	 * Start
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "START_DATE")
	private Date start;
	
	/**
	 * Finish
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "FINISH_DATE")
	private Date finish;
	
	/**
	 * Task
	 */
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "TASK_ID", nullable = false)
	private Task task;
	
	/**
	 * The changeDate
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "CHANGE_DATE", nullable = false)
	private Date changeDate;
	

	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return the assignmentEngineers
	 */
	public String getAssignmentEngineers() {
		return assignmentEngineers;
	}

	/**
	 * @param assignmentEngineers the assignmentEngineers to set
	 */
	public void setAssignmentEngineers(String assignmentEngineers) {
		this.assignmentEngineers = assignmentEngineers;
	}

	/**
	 * @return the start
	 */
	public Date getStart() {
		return start;
	}

	/**
	 * @param start the start to set
	 */
	public void setStart(Date start) {
		this.start = start;
	}

	/**
	 * @return the finish
	 */
	public Date getFinish() {
		return finish;
	}

	/**
	 * @param finish the finish to set
	 */
	public void setFinish(Date finish) {
		this.finish = finish;
	}

	/**
	 * @return the task
	 */
	public Task getTask() {
		return task;
	}

	/**
	 * @param task the task to set
	 */
	public void setTask(Task task) {
		this.task = task;
	}

	/**
	 * @return the changeDate
	 */
	public Date getChangeDate() {
		return changeDate;
	}

	/**
	 * @param changeDate the changeDate to set
	 */
	public void setChangeDate(Date changeDate) {
		this.changeDate = changeDate;
	}	
}
