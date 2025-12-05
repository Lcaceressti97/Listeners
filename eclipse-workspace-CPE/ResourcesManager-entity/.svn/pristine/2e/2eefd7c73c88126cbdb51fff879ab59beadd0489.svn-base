package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Cacheable;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.millicom.rm.api.entity.EntityBase;

/**
 * The persistent class for the RM_NODE database table.
 * 
 * @author stefanini
 */

@Entity
@Table(name = "RM_NODE")
@Cacheable(false)
public class Node extends EntityBase implements Serializable {

    /**
     * Primary Key Entity
     */
    @Id
    @SequenceGenerator(name = "NODE_ID", sequenceName = "SEQ_NODE", initialValue = 1, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "NODE_ID")
    private Long id;

    /**
     * Node's name
     */
    @Column(name = "NAME", length = 64, nullable = false)
    private String name;

    /**
     * Node's longitude
     */
    @Column(name = "LONGITUDE", nullable = false)
    private Long longitude;

    /**
     * Node's latitude
     */
    @Column(name = "LATITUDE", nullable = false)
    private Long latitude;

    /**
     * Node's name
     */
    @Column(name = "AREA", length = 64)
    private String areaName;

    /**
     * Node's name
     */
    @Column(name = "REGION", length = 64)
    private String regionName;

    /**
     * Node's name
     */
    @Column(name = "DISTRICT", length = 64)
    private String districtName;

    /**
     * Node's name
     */
    @Column(name = "CITY", length = 64)
    private String city;

    /**
     * Node's name
     */
    @Column(name = "STREET", length = 300)
    private String street;

    @Column(name = "IS_DANGEROUS")
    private Boolean isDangerous;

    @Column(name = "IS_DIGITAL")
    private Boolean isDigital;

    @Column(name = "IS_DOWN")
    private Boolean isDown;

    @Transient
    private Area area;

    @Transient
    private Region region;

    @Transient
    private District district;

    @Transient
    private NodeEventHistory nodeEventHistoryTemp;

    @OneToMany(mappedBy = "node", fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
    @OrderBy("id")
    private List<NodeEventHistory> nodeEventHistory;

    /**
     * Serialization version number
     */
    private static final long serialVersionUID = 1L;

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.api.entity.EntityBase#getId()
     */
    @Override
    public Long getId() {
	return id;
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
     * @param id
     *            the id to set
     */
    public void setId(Long id) {
	this.id = id;
    }

    /**
     * @return the areaName
     */
    public String getAreaName() {
	return areaName;
    }

    /**
     * @param areaName
     *            the areaName to set
     */
    public void setAreaName(String areaName) {
	this.areaName = areaName;
    }

    /**
     * @return the regionName
     */
    public String getRegionName() {
	return regionName;
    }

    /**
     * @param regionName
     *            the regionName to set
     */
    public void setRegionName(String regionName) {
	this.regionName = regionName;
    }

    /**
     * @return the districtName
     */
    public String getDistrictName() {
	return districtName;
    }

    /**
     * @param districtName
     *            the districtName to set
     */
    public void setDistrictName(String districtName) {
	this.districtName = districtName;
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
     * @return the area
     */
    public Area getArea() {
	return area;
    }

    /**
     * @param area
     *            the area to set
     */
    public void setArea(Area area) {
	this.area = area;
    }

    /**
     * @return the region
     */
    public Region getRegion() {
	return region;
    }

    /**
     * @param region
     *            the region to set
     */
    public void setRegion(Region region) {
	this.region = region;
    }

    /**
     * @return the district
     */
    public District getDistrict() {
	return district;
    }

    /**
     * @param district
     *            the district to set
     */
    public void setDistrict(District district) {
	this.district = district;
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
    public void setIsDangerous(boolean isDangerous) {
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

    /**
     * @return the nodeEventHistory
     */
    public List<NodeEventHistory> getNodeEventHistory() {
	return nodeEventHistory;
    }

    /**
     * @param nodeEventHistory
     *            the nodeEventHistory to set
     */
    public void setNodeEventHistory(List<NodeEventHistory> nodeEventHistory) {
	this.nodeEventHistory = nodeEventHistory;
    }

    /**
     * @return the nodeEventHistoryTemp
     */
    public NodeEventHistory getNodeEventHistoryTemp() {
	return nodeEventHistoryTemp;
    }

    /**
     * @param nodeEventHistoryTemp
     *            the nodeEventHistoryTemp to set
     */
    public void setNodeEventHistoryTemp(NodeEventHistory nodeEventHistoryTemp) {
	this.nodeEventHistoryTemp = nodeEventHistoryTemp;
    }

}
