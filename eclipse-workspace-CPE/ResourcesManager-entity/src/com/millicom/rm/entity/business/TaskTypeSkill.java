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
 * The persistent class for the RM_TASK_TYPE_SKILL database table.
 * 
 * @author stefanini
 *
 */
@Entity
@Table(name = "RM_TASK_TYPE_SKILL", uniqueConstraints = @UniqueConstraint(columnNames = {
		"TASK_TYPE_ID", "SKILL_ID" }))
public class TaskTypeSkill extends EntityBase implements Serializable{
	
	/**
	 * Serial version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "TASK_TYPE_SKILL_ID", sequenceName = "SEQ_TASK_TYPE_SKILL", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TASK_TYPE_SKILL_ID")
	private Long id;
	
	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "TASK_TYPE_ID",nullable=false)
	private TaskType taskType;
	
	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "SKILL_ID",nullable=false)
	private Skill skill;	
	
	/**
	 * 
	 */
	public TaskTypeSkill() {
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
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return the taskType
	 */
	public TaskType getTaskType() {
		return taskType;
	}

	/**
	 * @param taskType the taskType to set
	 */
	public void setTaskType(TaskType taskType) {
		this.taskType = taskType;
	}

	/**
	 * @return the skill
	 */
	public Skill getSkill() {
		return skill;
	}

	/**
	 * @param skill the skill to set
	 */
	public void setSkill(Skill skill) {
		this.skill = skill;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "TaskTypeSkill [id=" + id + ", taskType=" + taskType
				+ ", skill=" + skill + "]";
	}
}
