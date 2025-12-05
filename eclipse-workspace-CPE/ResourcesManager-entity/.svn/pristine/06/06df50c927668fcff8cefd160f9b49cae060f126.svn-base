package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.util.List;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.entity.ISyncEntity;

/**
 * The persistent class for the RM_DISTRICT database table.
 * 
 */
@Entity
@Table(name = "RM_DISTRICT")
public class District extends EntityBase implements ISyncEntity,Serializable {

	/**
	 * Serialization number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "DISTRICT_ID", sequenceName = "SEQ_DISTRICT", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "DISTRICT_ID")
	private Long id;
	
	/**
	 * Key from Click
	 */
	@Column(name="KEY",nullable=true)
	private Long key;

	/**
	 * City
	 */
	@Column(name = "CITY", length = 64, nullable = false)
	private String city;

	/**
	 * Country
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "COUNTRY_ID", nullable = false)
	private Country country;

	/**
	 * Gis data source
	 */
	@Column(name = "GIS_DATA_SOURCE")
	private Double gisDataSource;

	/**
	 * Latitude
	 */
	@Column(name = "LATITUDE")
	private Double latitude;

	/**
	 * Longitude
	 */
	@Column(name = "LONGITUDE")
	private Double longitude;

	/**
	 * Name
	 */
	@Column(name = "NAME", length = 64, nullable = false)
	private String name;

	/**
	 * Post code
	 */
	@Column(name = "POST_CODE", length = 64)
	private String postCode;

	/**
	 * Region parent
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "REGION_PARENT", nullable = false)
	private Region regionParent;
	
	@Transient
	private List<Region> regions;

	/**
	 * Revision
	 */
	@Column(name = "REVISION")
	private Integer revision;

	/**
	 * Same site distance radius
	 */
	@Column(name = "SAME_SITE_DISTANCE_RADIUS")
	private Integer sameSiteDistanceRadius;

	/**
	 * Same site time radius
	 */
	@Column(name = "SAME_SITE_TIME_RADIUS")
	private Integer sameSiteTimeRadius;

	/**
	 * State
	 */
	@Column(name = "STATE", length = 64)
	private String state;

	/**
	 * Street
	 */
	@Column(name = "STREET", length = 64)
	private String street;

	/**
	 * Time zone
	 */
	@Column(name = "TIME_ZONE", length = 64)
	private String timeZone;

	/**
	 * District parent
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_PARENT_DISTRICT", nullable = true)
	private District parent;

	/**
	 * Adjacent districts
	 */
	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "parent")
	private Set<District> adjacentDistricts;
	
	/**
	 * Default constructor
	 */
	public District() {
	}

	/**
	 * @return the id
	 */
	@Override
	public Long getId() {
		return id;
	}

	/**
	 * @param id
	 *            the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}
	
	/**
	 * @return the key
	 */
	@Override
	public Long getKey() {
		return key;
	}

	/**
	 * @param key the key to set
	 */
	public void setKey(Long key) {
		this.key = key;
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
	 * @return the country
	 */
	public Country getCountry() {
		return country;
	}

	/**
	 * @param country
	 *            the country to set
	 */
	public void setCountry(Country country) {
		this.country = country;
	}

	/**
	 * @return the gisDataSource
	 */
	public Double getGisDataSource() {
		return gisDataSource;
	}

	/**
	 * @param gisDataSource
	 *            the gisDataSource to set
	 */
	public void setGisDataSource(Double gisDataSource) {
		this.gisDataSource = gisDataSource;
	}

	/**
	 * @return the latitude
	 */
	public Double getLatitude() {
		return latitude;
	}

	/**
	 * @param latitude
	 *            the latitude to set
	 */
	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	/**
	 * @return the longitude
	 */
	public Double getLongitude() {
		return longitude;
	}

	/**
	 * @param longitude
	 *            the longitude to set
	 */
	public void setLongitude(Double longitude) {
		this.longitude = longitude;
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
	 * @return the postCode
	 */
	public String getPostCode() {
		return postCode;
	}

	/**
	 * @param postCode
	 *            the postCode to set
	 */
	public void setPostCode(String postCode) {
		this.postCode = postCode;
	}

	/**
	 * @return the regionParent
	 */
	public Region getRegionParent() {
		return regionParent;
	}

	/**
	 * @param regionParent
	 *            the regionParent to set
	 */
	public void setRegionParent(Region regionParent) {
		this.regionParent = regionParent;
	}

	/**
	 * @return the revision
	 */
	public Integer getRevision() {
		return revision;
	}

	/**
	 * @param revision
	 *            the revision to set
	 */
	public void setRevision(Integer revision) {
		this.revision = revision;
	}

	/**
	 * @return the sameSiteDistanceRadius
	 */
	public Integer getSameSiteDistanceRadius() {
		return sameSiteDistanceRadius;
	}

	/**
	 * @param sameSiteDistanceRadius
	 *            the sameSiteDistanceRadius to set
	 */
	public void setSameSiteDistanceRadius(Integer sameSiteDistanceRadius) {
		this.sameSiteDistanceRadius = sameSiteDistanceRadius;
	}

	/**
	 * @return the sameSiteTimeRadius
	 */
	public Integer getSameSiteTimeRadius() {
		return sameSiteTimeRadius;
	}

	/**
	 * @param sameSiteTimeRadius
	 *            the sameSiteTimeRadius to set
	 */
	public void setSameSiteTimeRadius(Integer sameSiteTimeRadius) {
		this.sameSiteTimeRadius = sameSiteTimeRadius;
	}

	/**
	 * @return the state
	 */
	public String getState() {
		return state;
	}

	/**
	 * @param state
	 *            the state to set
	 */
	public void setState(String state) {
		this.state = state;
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
	 * @return the timeZone
	 */
	public String getTimeZone() {
		return timeZone;
	}

	/**
	 * @param timeZone
	 *            the timeZone to set
	 */
	public void setTimeZone(String timeZone) {
		this.timeZone = timeZone;
	}

	/**
	 * @return the parent
	 */
	public District getParent() {
		return parent;
	}

	/**
	 * @param parent the parent to set
	 */
	public void setParent(District parent) {
		this.parent = parent;
	}

	/**
	 * @return the adjacentDistricts
	 */
	public Set<District> getAdjacentDistricts() {
		return adjacentDistricts;
	}

	/**
	 * @param adjacentDistricts the adjacentDistricts to set
	 */
	public void setAdjacentDistricts(Set<District> adjacentDistricts) {
		this.adjacentDistricts = adjacentDistricts;
	}

	public List<Region> getRegions() {
		return regions;
	}

	public void setRegions(List<Region> regions) {
		this.regions = regions;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "District [id=" + id + ", city=" + city + ", country=" + country
				+ ", gisDataSource=" + gisDataSource + ", latitude=" + latitude
				+ ", longitude=" + longitude + ", name=" + name + ", postCode="
				+ postCode + ", regionParent=" + regionParent + ", revision="
				+ revision + ", sameSiteDistanceRadius="
				+ sameSiteDistanceRadius + ", sameSiteTimeRadius="
				+ sameSiteTimeRadius + ", state=" + state + ", street="
				+ street + ", timeZone=" + timeZone + ", status=" + status
				+ "]";
	}

}