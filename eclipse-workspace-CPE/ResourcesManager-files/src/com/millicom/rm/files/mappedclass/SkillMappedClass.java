package com.millicom.rm.files.mappedclass;

import java.io.Serializable;

import com.millicom.rm.files.MappedFileClassBase;


/**
 * The persistent class for the RM_SKILL database table.
 * 
 */
public class SkillMappedClass extends MappedFileClassBase implements Serializable {
	
	/**
	 * Serialization number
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