package com.millicom.rm.files.mappedclass;

import java.io.Serializable;

import com.millicom.rm.files.MappedFileClassBase;

/**
 * The persistent class for the RM_UBICATION database table.
 * 
 * @author stefanini
 */
public class LocationMappedClass extends MappedFileClassBase implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * 
	 */
	private String name;
	

	/**
	 * 
	 */
	private String area;
	
	/**
	 * 
	 */
	private String region;
	
	/**
	 * 
	 */
	private String district;
	
	/**
	 * 
	 */
	private String node;
	
	/**
	 * 
	 */
	private String street;
	
	/**
	 * 
	 */
	private String city;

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
	public String getStreet() {
		return street;
	}

	/**
	 * @param street
	 */
	public void setStreet(String street) {
		this.street = street;
	}

	/**
	 * @return
	 */
	public String getCity() {
		return city;
	}

	/**
	 * @param city
	 */
	public void setCity(String city) {
		this.city = city;
	}

	/**
	 * @return
	 */
	public String getArea() {
		return area;
	}

	/**
	 * @param area
	 */
	public void setArea(String area) {
		this.area = area;
	}

	/**
	 * @return
	 */
	public String getRegion() {
		return region;
	}

	/**
	 * @param region
	 */
	public void setRegion(String region) {
		this.region = region;
	}

	/**
	 * @return
	 */
	public String getDistrict() {
		return district;
	}

	/**
	 * @param district
	 */
	public void setDistrict(String district) {
		this.district = district;
	}

	/**
	 * @return
	 */
	public String getNode() {
		return node;
	}

	/**
	 * @param node
	 */
	public void setNode(String node) {
		this.node = node;
	}
}
