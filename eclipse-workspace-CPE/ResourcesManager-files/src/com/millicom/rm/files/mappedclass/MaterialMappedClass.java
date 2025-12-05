package com.millicom.rm.files.mappedclass;

import com.millicom.rm.files.MappedFileClassBase;


public class MaterialMappedClass extends MappedFileClassBase {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7469480088835727603L;
	
	private String code;
	
	private String name;
	
	private String description;
	
	private String type;
	
	private String measure;
	
	private String typeCategory;
	
	
	public String getCode() {
		return code;
	}


	
	public void setCode(String code) {
		this.code = code;
	}


	public String getName() {
		return name;
	}

	
	public void setName(String name) {
		this.name = name;
	}

	
	public String getDescription() {
		return description;
	}

	
	public void setDescription(String description) {
		this.description = description;
	}

	
	public String getType() {
		return type;
	}

	
	public void setType(String type) {
		this.type = type;
	}


	
	public String getMeasure() {
		return measure;
	}


	
	public void setMeasure(String measure) {
		this.measure = measure;
	}
	
	public String getTypeCategory() {
		return typeCategory;
	}
	
	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}

}
