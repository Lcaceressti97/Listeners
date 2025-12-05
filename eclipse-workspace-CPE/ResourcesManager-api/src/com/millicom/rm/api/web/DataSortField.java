package com.millicom.rm.api.web;

import java.io.Serializable;

/**
 * Contiene la informacion de un campo y su ordenamiento
 * 
 * @author gquinones
 *
 */
public class DataSortField implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private String name;
	
	/**
	 * 
	 */
	private Boolean sortAsc;
	
	/**
	 * 
	 */
	public DataSortField(){}
	
	/**
	 * @param name
	 * @param sortAsc
	 */
	public DataSortField(String name, Boolean sortAsc) {
		this.name = name;
		this.sortAsc = sortAsc;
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
	public Boolean getSortAsc() {
		return sortAsc;
	}

	/**
	 * @param sortAsc
	 */
	public void setSortAsc(Boolean sortAsc) {
		this.sortAsc = sortAsc;
	}
}
