package com.millicom.rm.files.mappedclass;

import java.io.Serializable;

import com.millicom.rm.files.MappedFileClassBase;

/**
 * The persistent class for the RM_TASK_TYPE database table.
 * 
 * @author stefanini
 */
public class TaskTypeMappedClass extends MappedFileClassBase implements Serializable {

	/**
	 * Serialization version number
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * 
	 */
	private String name;


	/**
	 * 
	 */
	private String taskTypeCategory;
	

	/**
	 * 
	 */
	private Integer duration;
	

	/**
	 * 
	 */
	private Integer priority;
	
	/**
	 * 
	 */
	private String skills;


	/**
	 * @return
	 */
	public String getName() {
		return name;
	}


	/**
	 * @param name
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return
	 */
	public Integer getDuration() {
		return duration;
	}


	/**
	 * @param duration
	 */
	public void setDuration(Integer duration) {
		this.duration = duration;
	}

	/**
	 * @return
	 */
	public String getTaskTypeCategory() {
		return taskTypeCategory;
	}

	/**
	 * @param taskTypeCategory
	 */
	public void setTaskTypeCategory(String taskTypeCategory) {
		this.taskTypeCategory = taskTypeCategory;
	}


	/**
	 * @return
	 */
	public Integer getPriority() {
		return priority;
	}


	/**
	 * @param priority
	 */
	public void setPriority(Integer priority) {
		this.priority = priority;
	}


	/**
	 * @return the skills
	 */
	public String getSkills() {
		return skills;
	}


	/**
	 * @param skills the skills to set
	 */
	public void setSkills(String skills) {
		this.skills = skills;
	}	
	
}