package com.millicom.rm.files.mappedclass;

import java.io.Serializable;

import com.millicom.rm.files.MappedFileClassBase;

/**
 * The persistent class for the RM_TASK_TYPE_CATEGORY database table.
 * @author stefanini
 */
public class TaskTypeCatgMappedClass extends MappedFileClassBase implements Serializable {

	/**
	 * Serialization version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private String name;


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
}