package com.millicom.rm.api.dto;

import java.io.Serializable;
import java.util.List;

/**
 * 
 * @author stefanini
 *
 */
public class EngineerDTO implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The id
	 */
	private String id;
	
	/**
	 * The key
	 */
	private String key;
	
	/**
	 * The revision
	 */
	private String revision;
	
	/**
	 * The name
	 */
	private String name;
	
	/**
	 * The regionKey
	 */
	private String regionKey;
	
	/**
	 * The regionName
	 */
	private String regionName;
	
	/**
	 * The districtKey
	 */
	private String districtKey;
	
	/**
	 * The districtName
	 */
	private String districtName;
	
	/**
	 * The postCode
	 */
	private String postCode;
	
	/**
	 * The calendarKey
	 */
	private String calendarKey;
		
	/**
	 * The calendarName
	 */
	private String calendarName;
	
	/**
	 * The engineerTypeKey
	 */
	private String engineerTypeKey;
	
	/**
	 * The internal
	 */
	private String internal;
	
	/**
	 * The mobileClient
	 */
	private String mobileClient;
	
	/**
	 * The latitude
	 */
	private String latitude;
	
	/**
	 * The longitude
	 */
	private String longitude;
	
	/**
	 * The street
	 */
	private String street;
	
	/**
	 * The city
	 */
	private String city;
	
	/**
	 * The state
	 */
	private String state;
	
	/**
	 * The countryKey
	 */
	private String countryKey;
	
	/**
	 * The countryName
	 */
	private String countryName;
	
	/**
	 * The crewForExternalUse
	 */
	private String crewForExternalUse;
	
	/**
	 * The stateSubdivision
	 */
	private String stateSubdivision;
	
	/**
	 * The citySubdivision
	 */
	private String citySubdivision;
	
	/**
	 * The sOLicenseInactive
	 */
	private String sOLicenseInactive;
	
	/**
	 * The mobilePhone
	 */
	private String mobilePhone;
	
	/**
	 * The email
	 */
	private String email;
	
	/**
	 * The loginName
	 */
	private String loginName;
	
	/**
	 * The mobileKey
	 */
	private String mobileKey;
	
	/**
	 * The areaKey
	 */
	private String areaKey;
	
	/**
	 * The areaName
	 */
	private String areaName;
	
	/**
	 * The providerName
	 */
	private String providerName;
	
	/**
	 * The workingDistricts
	 */
	private List<DistrictDTO> workingDistricts;
	
	/**
	 * The skills
	 */
	private List<SkillDTO> skills;
	
	/**
	 * The active
	 */
	private String active;
	
	/**
	 * The crew
	 */
	private String crew;
	
	/**
	 * The engineerTypeName
	 */
	private String engineerTypeName;

	/**
	 * Default constructor
	 */
	public EngineerDTO() {
		super();
	}

	/**
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(String id) {
		this.id = id;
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
	 * @return the revision
	 */
	public String getRevision() {
		return revision;
	}

	/**
	 * @param revision the revision to set
	 */
	public void setRevision(String revision) {
		this.revision = revision;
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

	/**
	 * @return the regionKey
	 */
	public String getRegionKey() {
		return regionKey;
	}

	/**
	 * @param regionKey the regionKey to set
	 */
	public void setRegionKey(String regionKey) {
		this.regionKey = regionKey;
	}

	/**
	 * @return the regionName
	 */
	public String getRegionName() {
		return regionName;
	}

	/**
	 * @param regionName the regionName to set
	 */
	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}

	/**
	 * @return the districtKey
	 */
	public String getDistrictKey() {
		return districtKey;
	}

	/**
	 * @param districtKey the districtKey to set
	 */
	public void setDistrictKey(String districtKey) {
		this.districtKey = districtKey;
	}

	/**
	 * @return the districtName
	 */
	public String getDistrictName() {
		return districtName;
	}

	/**
	 * @param districtName the districtName to set
	 */
	public void setDistrictName(String districtName) {
		this.districtName = districtName;
	}

	/**
	 * @return the postCode
	 */
	public String getPostCode() {
		return postCode;
	}

	/**
	 * @param postCode the postCode to set
	 */
	public void setPostCode(String postCode) {
		this.postCode = postCode;
	}

	/**
	 * @return the calendarKey
	 */
	public String getCalendarKey() {
		return calendarKey;
	}

	/**
	 * @param calendarKey the calendarKey to set
	 */
	public void setCalendarKey(String calendarKey) {
		this.calendarKey = calendarKey;
	}

	/**
	 * @return the calendarName
	 */
	public String getCalendarName() {
		return calendarName;
	}

	/**
	 * @param calendarName the calendarName to set
	 */
	public void setCalendarName(String calendarName) {
		this.calendarName = calendarName;
	}

	/**
	 * @return the engineerTypeKey
	 */
	public String getEngineerTypeKey() {
		return engineerTypeKey;
	}

	/**
	 * @param engineerTypeKey the engineerTypeKey to set
	 */
	public void setEngineerTypeKey(String engineerTypeKey) {
		this.engineerTypeKey = engineerTypeKey;
	}

	/**
	 * @return the internal
	 */
	public String getInternal() {
		return internal;
	}

	/**
	 * @param internal the internal to set
	 */
	public void setInternal(String internal) {
		this.internal = internal;
	}

	/**
	 * @return the mobileClient
	 */
	public String getMobileClient() {
		return mobileClient;
	}

	/**
	 * @param mobileClient the mobileClient to set
	 */
	public void setMobileClient(String mobileClient) {
		this.mobileClient = mobileClient;
	}

	/**
	 * @return the latitude
	 */
	public String getLatitude() {
		return latitude;
	}

	/**
	 * @param latitude the latitude to set
	 */
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	/**
	 * @return the longitude
	 */
	public String getLongitude() {
		return longitude;
	}

	/**
	 * @param longitude the longitude to set
	 */
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	/**
	 * @return the street
	 */
	public String getStreet() {
		return street;
	}

	/**
	 * @param street the street to set
	 */
	public void setStreet(String street) {
		this.street = street;
	}

	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * @param city the city to set
	 */
	public void setCity(String city) {
		this.city = city;
	}

	/**
	 * @return the state
	 */
	public String getState() {
		return state;
	}

	/**
	 * @param state the state to set
	 */
	public void setState(String state) {
		this.state = state;
	}

	/**
	 * @return the countryKey
	 */
	public String getCountryKey() {
		return countryKey;
	}

	/**
	 * @param countryKey the countryKey to set
	 */
	public void setCountryKey(String countryKey) {
		this.countryKey = countryKey;
	}

	/**
	 * @return the countryName
	 */
	public String getCountryName() {
		return countryName;
	}

	/**
	 * @param countryName the countryName to set
	 */
	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	/**
	 * @return the crewForExternalUse
	 */
	public String getCrewForExternalUse() {
		return crewForExternalUse;
	}

	/**
	 * @param crewForExternalUse the crewForExternalUse to set
	 */
	public void setCrewForExternalUse(String crewForExternalUse) {
		this.crewForExternalUse = crewForExternalUse;
	}

	/**
	 * @return the stateSubdivision
	 */
	public String getStateSubdivision() {
		return stateSubdivision;
	}

	/**
	 * @param stateSubdivision the stateSubdivision to set
	 */
	public void setStateSubdivision(String stateSubdivision) {
		this.stateSubdivision = stateSubdivision;
	}

	/**
	 * @return the citySubdivision
	 */
	public String getCitySubdivision() {
		return citySubdivision;
	}

	/**
	 * @param citySubdivision the citySubdivision to set
	 */
	public void setCitySubdivision(String citySubdivision) {
		this.citySubdivision = citySubdivision;
	}

	/**
	 * @return the sOLicenseInactive
	 */
	public String getsOLicenseInactive() {
		return sOLicenseInactive;
	}

	/**
	 * @param sOLicenseInactive the sOLicenseInactive to set
	 */
	public void setsOLicenseInactive(String sOLicenseInactive) {
		this.sOLicenseInactive = sOLicenseInactive;
	}

	/**
	 * @return the mobilePhone
	 */
	public String getMobilePhone() {
		return mobilePhone;
	}

	/**
	 * @param mobilePhone the mobilePhone to set
	 */
	public void setMobilePhone(String mobilePhone) {
		this.mobilePhone = mobilePhone;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param email the email to set
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * @return the loginName
	 */
	public String getLoginName() {
		return loginName;
	}

	/**
	 * @param loginName the loginName to set
	 */
	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	/**
	 * @return the mobileKey
	 */
	public String getMobileKey() {
		return mobileKey;
	}

	/**
	 * @param mobileKey the mobileKey to set
	 */
	public void setMobileKey(String mobileKey) {
		this.mobileKey = mobileKey;
	}

	/**
	 * @return the areaKey
	 */
	public String getAreaKey() {
		return areaKey;
	}

	/**
	 * @param areaKey the areaKey to set
	 */
	public void setAreaKey(String areaKey) {
		this.areaKey = areaKey;
	}

	/**
	 * @return the areaName
	 */
	public String getAreaName() {
		return areaName;
	}

	/**
	 * @param areaName the areaName to set
	 */
	public void setAreaName(String areaName) {
		this.areaName = areaName;
	}

	/**
	 * @return the providerName
	 */
	public String getProviderName() {
		return providerName;
	}

	/**
	 * @param providerName the providerName to set
	 */
	public void setProviderName(String providerName) {
		this.providerName = providerName;
	}

	/**
	 * @return the workingDistricts
	 */
	public List<DistrictDTO> getWorkingDistricts() {
		return workingDistricts;
	}

	/**
	 * @param workingDistricts the workingDistricts to set
	 */
	public void setWorkingDistricts(List<DistrictDTO> workingDistricts) {
		this.workingDistricts = workingDistricts;
	}

	/**
	 * @return the skills
	 */
	public List<SkillDTO> getSkills() {
		return skills;
	}

	/**
	 * @param skills the skills to set
	 */
	public void setSkills(List<SkillDTO> skills) {
		this.skills = skills;
	}

	/**
	 * @return the active
	 */
	public String getActive() {
		return active;
	}

	/**
	 * @param active the active to set
	 */
	public void setActive(String active) {
		this.active = active;
	}

	/**
	 * @return the crew
	 */
	public String getCrew() {
		return crew;
	}

	/**
	 * @param crew the crew to set
	 */
	public void setCrew(String crew) {
		this.crew = crew;
	}

	/**
	 * @return the engineerTypeName
	 */
	public String getEngineerTypeName() {
		return engineerTypeName;
	}

	/**
	 * @param engineerTypeName the engineerTypeName to set
	 */
	public void setEngineerTypeName(String engineerTypeName) {
		this.engineerTypeName = engineerTypeName;
	}	
}
