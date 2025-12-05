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
 * The persistent class for the RM_TASK_SKILL database table.
 * 
 */
@Entity
@Table(name = "RM_TASK_SKILL", uniqueConstraints = @UniqueConstraint(columnNames = {
		"SKILL_ID", "TASK_ID" }))
public class TaskSkill extends EntityBase implements Serializable {

	/**
	 * Serial version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * id attribute
	 */
	@Id
	@SequenceGenerator(name = "TASK_SKILL_ID", sequenceName = "SEQ_TASK_SKILL", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TASK_SKILL_ID")
	private Long id;

	/**
	 * skill attribute
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "SKILL_ID",nullable=false)
	private Skill skill;

	/**
	 * task attribute
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "TASK_ID",nullable=false)
	private Task task;

	/**
	 * taskSkillList attribute
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "TASK_SKILL_LIST_ID", nullable = false)
	private TaskSkillList taskSkillList;

	/**
	 * Default constructor
	 */
	public TaskSkill() {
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
	 * @return the skill
	 */
	public Skill getSkill() {
		return skill;
	}

	/**
	 * @param skill
	 *            the skill to set
	 */
	public void setSkill(Skill skill) {
		this.skill = skill;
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
	 * @return the taskSkillList
	 */
	public TaskSkillList getTaskSkillList() {
		return taskSkillList;
	}

	/**
	 * @param taskSkillList
	 *            the taskSkillList to set
	 */
	public void setTaskSkillList(TaskSkillList taskSkillList) {
		this.taskSkillList = taskSkillList;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "TaskSkill [id=" + id + ", skill=" + skill + ", task=" + task
				+ ", taskSkillList=" + taskSkillList + "]";
	}
}