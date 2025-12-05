package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.util.List;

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
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.entity.ISyncEntity;

/**
 * The persistent class for the RM_TASK_TYPE database table.
 * 
 * @author stefanini
 */
@Entity
@Table(name = "RM_TASK_TYPE", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME" }))
public class TaskType extends EntityBase implements ISyncEntity,Serializable {

	/**
	 * Serialization version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "RM_TASK_TYPE_ID", sequenceName = "SEQ_TASK_TYPE", initialValue = 1, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "RM_TASK_TYPE_ID")
	private Long id;

	/**
	 * Key from Click
	 */
	@Column(name = "KEY", nullable = true)
	private Long key;

	/**
	 * Name
	 */
	@Column(name = "NAME", length = 64, nullable = false)
	private String name;

	/**
	 * Revision
	 */
	@Column(name = "REVISION")
	private Integer revision;

	/**
	 * Category
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "TYPE_CATEGORY_ID", nullable = false)
	private TaskTypeCategory taskTypeCategory;
	
	/**
	 * duration
	 */
	@Column(name = "DURATION")
	private Integer duration;
	
	/**
	 * priority
	 */
	@Column(name = "PRIORITY")
	private Integer priority;
	
	/**
	 * Skills
	 */
	@Transient
	private List<Skill> skills;

	/**
	 * The have skills.
	 */
	@Transient
	private Boolean haveSkills = Boolean.FALSE;

	/**
	 * Default constructor
	 */
	public TaskType() {
		super();
	}
	
	/**
	 * @param name
	 */
	public TaskType(String name) {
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
	 * @return the key
	 */
	@Override
	public Long getKey() {
		return key;
	}

	/**
	 * @param key
	 *            the key to set
	 */
	public void setKey(Long key) {
		this.key = key;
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
	 * @return the revision
	 */
	public Integer getRevision() {
		return revision;
	}

	/**
	 * @param revision
	 *            the revision to set
	 */
	public void setRevision(Integer revision) {
		this.revision = revision;
	}

	/**
	 * @return the taskTypeCategory
	 */
	public TaskTypeCategory getTaskTypeCategory() {
		return taskTypeCategory;
	}

	/**
	 * @param taskTypeCategory
	 *            the taskTypeCategory to set
	 */
	public void setTaskTypeCategory(TaskTypeCategory taskTypeCategory) {
		this.taskTypeCategory = taskTypeCategory;
	}

	/**
	 * @return the skills
	 */
	public List<Skill> getSkills() {
		return skills;
	}

	/**
	 * @param skills the skills to set
	 */
	public void setSkills(List<Skill> skills) {
		this.skills = skills;
	}

	/**
	 * @return the duration
	 */
	public Integer getDuration() {
		return duration;
	}

	/**
	 * @param duration the duration to set
	 */
	public void setDuration(Integer duration) {
		this.duration = duration;
	}

	/**
	 * @return the priority
	 */
	public Integer getPriority() {
		return priority;
	}

	/**
	 * @param priority the priority to set
	 */
	public void setPriority(Integer priority) {
		this.priority = priority;
	}
	
	/**
	 * Gets the have skills.
	 *
	 * @return the have skills
	 */
	public Boolean getHaveSkills() {
		return haveSkills;
	}

	/**
	 * Sets the have skills.
	 *
	 * @param haveSkills
	 *            the new have skills
	 */
	public void setHaveSkills(Boolean haveSkills) {
		this.haveSkills = haveSkills;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "TaskType [id=" + id + ", name=" + name + ", revision="
				+ revision + ", taskTypeCategory=" + taskTypeCategory
				+ ", status=" + status + "]";
	}
}