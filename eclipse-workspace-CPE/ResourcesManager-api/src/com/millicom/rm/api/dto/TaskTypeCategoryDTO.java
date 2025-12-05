package com.millicom.rm.api.dto;

import java.io.Serializable;

public class TaskTypeCategoryDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String key;
	private String name;
	private String externalRefID;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getExternalRefID() {
		return externalRefID;
	}
	
	public void setExternalRefID(String externalRefID) {
		this.externalRefID = externalRefID;
	}
	
}
