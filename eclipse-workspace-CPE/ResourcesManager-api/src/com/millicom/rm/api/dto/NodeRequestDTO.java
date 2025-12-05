/**
 * 
 */
package com.millicom.rm.api.dto;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 * @author aportiz@stefanini.com
 *
 */
@XmlRootElement(name = "Node", namespace = "http://rm.ws.node.schema")
@XmlType(propOrder = { "name", "area", "region", "district", "city", "street", "longitude", "latitude", "status",
		"isDangerous", "isDigital", "isDown" })
public class NodeRequestDTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String status;
	private Long longitude;
	private Long latitude;
	private String name;
	private String area;
	private String region;
	private String district;
	private String city;
	private String street;
	private Boolean isDangerous;
	private Boolean isDigital;
	private Boolean isDown;

	/**
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * @param status
	 *            the status to set
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * @return the longitude
	 */
	public Long getLongitude() {
		return longitude;
	}

	/**
	 * @param longitude
	 *            the longitude to set
	 */
	public void setLongitude(Long longitude) {
		this.longitude = longitude;
	}

	/**
	 * @return the latitude
	 */
	public Long getLatitude() {
		return latitude;
	}

	/**
	 * @param latitude
	 *            the latitude to set
	 */
	public void setLatitude(Long latitude) {
		this.latitude = latitude;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name
	 *            the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the area
	 */
	public String getArea() {
		return area;
	}

	/**
	 * @param area
	 *            the area to set
	 */
	public void setArea(String area) {
		this.area = area;
	}

	/**
	 * @return the region
	 */
	public String getRegion() {
		return region;
	}

	/**
	 * @param region
	 *            the region to set
	 */
	public void setRegion(String region) {
		this.region = region;
	}

	/**
	 * @return the district
	 */
	public String getDistrict() {
		return district;
	}

	/**
	 * @param district
	 *            the district to set
	 */
	public void setDistrict(String district) {
		this.district = district;
	}

	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * @param city
	 *            the city to set
	 */
	public void setCity(String city) {
		this.city = city;
	}

	/**
	 * @return the street
	 */
	public String getStreet() {
		return street;
	}

	/**
	 * @param street
	 *            the street to set
	 */
	public void setStreet(String street) {
		this.street = street;
	}

	/**
	 * @return the isDangerous
	 */
	public Boolean getIsDangerous() {
		return isDangerous;
	}

	/**
	 * @param isDangerous
	 *            the isDangerous to set
	 */
	public void setIsDangerous(Boolean isDangerous) {
		this.isDangerous = isDangerous;
	}

	/**
	 * @return the isDigital
	 */
	public Boolean getIsDigital() {
		return isDigital;
	}

	/**
	 * @param isDigital
	 *            the isDigital to set
	 */
	public void setIsDigital(Boolean isDigital) {
		this.isDigital = isDigital;
	}

	/**
	 * @return the isDown
	 */
	public Boolean getIsDown() {
		return isDown;
	}

	/**
	 * @param isDown
	 *            the isDown to set
	 */
	public void setIsDown(Boolean isDown) {
		this.isDown = isDown;
	}

}
