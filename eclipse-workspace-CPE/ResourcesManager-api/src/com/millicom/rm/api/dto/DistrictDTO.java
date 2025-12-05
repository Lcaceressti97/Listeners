package com.millicom.rm.api.dto;

import java.io.Serializable;

/**
 * 
 * @author stefanini
 *
 */
public class DistrictDTO implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The key
	 */
	private String key;
	
	/**
	 * The name
	 */
	private String name;

	/**
	 * Default constructor
	 */
	public DistrictDTO() {
		super();
		
	}

	/**
	 * Fields constructor
	 * @param key
	 * @param name
	 */
	public DistrictDTO(String key, String name) {
		super();
		this.key = key;
		this.name = name;
	}

	/**
	 * @return the key
	 */
	public String getKey() {
		return key;
	}

	/**
	 * @param key the key to set
	 */
	public void setKey(String key) {
		this.key = key;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

}
