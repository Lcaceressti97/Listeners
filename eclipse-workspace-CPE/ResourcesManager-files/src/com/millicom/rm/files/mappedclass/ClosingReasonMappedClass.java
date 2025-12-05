package com.millicom.rm.files.mappedclass;

import java.io.Serializable;

import com.millicom.rm.files.MappedFileClassBase;

/**
 * The persistent class for the RM_CLOSING_REASON database table.
 * @author stefanini
 *
 */
public class ClosingReasonMappedClass extends MappedFileClassBase implements Serializable{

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
	private String description;

	/**
	 * 
	 */
	private String taskType;
	
	/**
	 * 
	 */
	private String closingReasonType;

	/**
	 * @return
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description
	 */
	public void setDescription(String description) {
		this.description = description;
	}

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
	public String getTaskType() {
		return taskType;
	}

	/**
	 * @param taskType
	 */
	public void setTaskType(String taskType) {
		this.taskType = taskType;
	}

	/**
	 * @return
	 */
	public String getClosingReasonType() {
		return closingReasonType;
	}

	/**
	 * @param closingReasonType
	 */
	public void setClosingReasonType(String closingReasonType) {
		this.closingReasonType = closingReasonType;
	}
}
