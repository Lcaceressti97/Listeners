package com.millicom.rm.files.mappedclass;

import java.io.Serializable;

import com.millicom.rm.files.MappedFileClassBase;

/**
 * The persistent class for the RM_NODE database table.
 * 
 * @author stefanini
 */
public class NodeMappedClass extends MappedFileClassBase implements Serializable{

	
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
	private Long longitude;
	
	/**
	 * 
	 */
	private Long latitude;	
	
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
	private String city;
	
	/**
	 * 
	 */
	private String street;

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
	public Long getLongitude() {
		return longitude;
	}

	/**
	 * @param longitude
	 */
	public void setLongitude(Long longitude) {
		this.longitude = longitude;
	}

	/**
	 * @return
	 */
	public Long getLatitude() {
		return latitude;
	}

	/**
	 * @param latitude
	 */
	public void setLatitude(Long latitude) {
		this.latitude = latitude;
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
	public String getStreet() {
		return street;
	}

	/**
	 * @param street
	 */
	public void setStreet(String street) {
		this.street = street;
	}
		
}
