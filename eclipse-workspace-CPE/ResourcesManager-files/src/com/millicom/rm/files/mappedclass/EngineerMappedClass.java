package com.millicom.rm.files.mappedclass;

import java.io.Serializable;
import java.util.Date;

import com.millicom.rm.files.MappedFileClassBase;

/**
 * The persistent class for the RM_ENGINEER database table.
 * 
 * @author stefanini
 * 
 */
public class EngineerMappedClass extends MappedFileClassBase implements Serializable {

	/**
	 * Serialization number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private Boolean active;
	
	/**
	 * 
	 */
	private Boolean crewForInternalUse;	

	/**
	 * 
	 */
	private Long keyArea;

	/**
	 * 
	 */
	private Integer availabiltyFactor;

	/**
	 * 
	 */
	private Date birthday;

	/**
	 * 
	 */
	private String brandOfVehicle;


	/**
	 * 
	 */
	private String city;

	/**
	 * 
	 */
	private String citySubDivision;

	/**
	 * 
	 */
	private String color;

	/**
	 * 
	 */
	private Boolean contractor;

	/**
	 * 
	 */
	private Long keyCountry;

	/**
	 * 
	 */
	private Boolean crew;

	/**
	 * 
	 */
	private Date dateInactivation;

	/**
	 * 
	 */
	private Date dateOfEntry;

	/**
	 * 
	 */
	private Long keyDistrict;
	
	/**
	 * 
	 */
	private String districtName;
	
	/**
	 * 
	 */
	private String regionName;


	/**
	 * 
	 */
	private Integer efficiency;

	/**
	 * 
	 */
	private String engineerPosition;

	/**
	 * 
	 */
	private String engineerStatus;

	/**
	 * 
	 */
	private Long keyEngineerType;

	/**
	 * 
	 */
	private Double gisDataSource;

	/**
	 * 
	 */
	private Boolean hasDynamicData;

	/**
	 * 
	 */
	private String email;
	
	/**
	 * 
	 */
	private String engineerId;

	/**
	 * 
	 */
	private Boolean internal;

	/**
	 * 
	 */
	private Long latitude;

	/**
	 * 
	 */
	private String loginName;
	
	/**
	 * 
	 */
	private String position;

	/**
	 * 
	 */
	private Long longitude;

	/**
	 * 
	 */
	private Boolean mobileClient;
	
	/**
	 * 
	 */
	private String mobileClientOwner;
	
	/**
	 * 
	 */
	private String mobileClientCategory;
	
	/**
	 * 
	 */
	private String mobileClientSubCategory;


	/**
	 * 
	 */
	private String mobileKey;
	
	/**
	 * 
	 */
	private String engineerType;


	/**
	 * 
	 */
	private String name;

	/**
	 * 
	 */
	private String phoneContact1;

	/**
	 * 
	 */
	private String phoneContact2;

	/**
	 * 
	 */
	private String postCode;
	
	/**
	 * 
	 */
	private String skills;
	
	/**
	 * 
	 */
	private String workingDistricts;
	
	/**
	 * 
	 */
	private String providerName;

	/**
	 * 
	 */
	private Long keyprovider;

	/**
	 * 
	 */
	private Long keyRegion;

	/**
	 * 
	 */
	private Boolean sOLicenseInactive;
	
	/**
	 * 
	 */
	private String state;
	
	/**
	 * 
	 */
	private String calendar;

	/**
	 * 
	 */
	private String stateSubDivision;

	/**
	 * 
	 */
	private String street;

	/**
	 * 
	 */
	private String technicalCode;

	/**
	 * 
	 */
	private Integer travelSpeed;

	/**
	 * 
	 */
	private String vehicleRegistration;


	/**
	 * 
	 */
	private Integer yearOfVehicle;
	
	/**
	 * 
	 */
	private Long keyAuxiliarEngineer;
	
	/**
	 * 
	 */
	private Long keySupervisor;
	

	/**
	 * @return
	 */
	public Boolean getActive() {
		return active;
	}

	/**
	 * @param active
	 */
	public void setActive(Boolean active) {
		this.active = active;
	}

	/**
	 * @return
	 */
	public Boolean getCrewForInternalUse() {
		return crewForInternalUse;
	}

	/**
	 * @param crewForInternalUse
	 */
	public void setCrewForInternalUse(Boolean crewForInternalUse) {
		this.crewForInternalUse = crewForInternalUse;
	}

	/**
	 * @return
	 */
	public Long getKeyArea() {
		return keyArea;
	}

	/**
	 * @param keyArea
	 */
	public void setKeyArea(Long keyArea) {
		this.keyArea = keyArea;
	}

	/**
	 * @return
	 */
	public Integer getAvailabiltyFactor() {
		return availabiltyFactor;
	}

	/**
	 * @param availabiltyFactor
	 */
	public void setAvailabiltyFactor(Integer availabiltyFactor) {
		this.availabiltyFactor = availabiltyFactor;
	}

	/**
	 * @return
	 */
	public Date getBirthday() {
		return birthday;
	}

	/**
	 * @param birthday
	 */
	public void setBirthday(Date birthday) {
		this.birthday = birthday;
	}

	/**
	 * @return
	 */
	public String getBrandOfVehicle() {
		return brandOfVehicle;
	}

	/**
	 * @param brandOfVehicle
	 */
	public void setBrandOfVehicle(String brandOfVehicle) {
		this.brandOfVehicle = brandOfVehicle;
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
	public String getCitySubDivision() {
		return citySubDivision;
	}

	/**
	 * @param citySubDivision
	 */
	public void setCitySubDivision(String citySubDivision) {
		this.citySubDivision = citySubDivision;
	}

	/**
	 * @return
	 */
	public String getColor() {
		return color;
	}

	/**
	 * @param color
	 */
	public void setColor(String color) {
		this.color = color;
	}

	/**
	 * @return
	 */
	public Boolean getContractor() {
		return contractor;
	}

	/**
	 * @param contractor
	 */
	public void setContractor(Boolean contractor) {
		this.contractor = contractor;
	}

	/**
	 * @return
	 */
	public Long getKeyCountry() {
		return keyCountry;
	}

	/**
	 * @param keyCountry
	 */
	public void setKeyCountry(Long keyCountry) {
		this.keyCountry = keyCountry;
	}

	/**
	 * @return
	 */
	public Boolean getCrew() {
		return crew;
	}

	/**
	 * @param crew
	 */
	public void setCrew(Boolean crew) {
		this.crew = crew;
	}

	/**
	 * @return
	 */
	public Date getDateInactivation() {
		return dateInactivation;
	}

	/**
	 * @param dateInactivation
	 */
	public void setDateInactivation(Date dateInactivation) {
		this.dateInactivation = dateInactivation;
	}

	/**
	 * @return
	 */
	public Date getDateOfEntry() {
		return dateOfEntry;
	}

	/**
	 * @param dateOfEntry
	 */
	public void setDateOfEntry(Date dateOfEntry) {
		this.dateOfEntry = dateOfEntry;
	}

	/**
	 * @return
	 */
	public Long getKeyDistrict() {
		return keyDistrict;
	}

	/**
	 * @param keyDistrict
	 */
	public void setKeyDistrict(Long keyDistrict) {
		this.keyDistrict = keyDistrict;
	}

	/**
	 * @return
	 */
	public Integer getEfficiency() {
		return efficiency;
	}

	/**
	 * @param efficiency
	 */
	public void setEfficiency(Integer efficiency) {
		this.efficiency = efficiency;
	}

	/**
	 * @return
	 */
	public String getEngineerPosition() {
		return engineerPosition;
	}

	/**
	 * @param engineerPosition
	 */
	public void setEngineerPosition(String engineerPosition) {
		this.engineerPosition = engineerPosition;
	}

	/**
	 * @return
	 */
	public String getEngineerStatus() {
		return engineerStatus;
	}

	/**
	 * @param engineerStatus
	 */
	public void setEngineerStatus(String engineerStatus) {
		this.engineerStatus = engineerStatus;
	}

	/**
	 * @return
	 */
	public Long getKeyEngineerType() {
		return keyEngineerType;
	}

	/**
	 * @param keyEngineerType
	 */
	public void setKeyEngineerType(Long keyEngineerType) {
		this.keyEngineerType = keyEngineerType;
	}

	/**
	 * @return
	 */
	public Double getGisDataSource() {
		return gisDataSource;
	}

	/**
	 * @param gisDataSource
	 */
	public void setGisDataSource(Double gisDataSource) {
		this.gisDataSource = gisDataSource;
	}

	/**
	 * @return
	 */
	public Boolean getHasDynamicData() {
		return hasDynamicData;
	}

	/**
	 * @param hasDynamicData
	 */
	public void setHasDynamicData(Boolean hasDynamicData) {
		this.hasDynamicData = hasDynamicData;
	}

	/**
	 * @return
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param email
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * @return
	 */
	public String getEngineerId() {
		return engineerId;
	}

	/**
	 * @param engineerId
	 */
	public void setEngineerId(String engineerId) {
		this.engineerId = engineerId;
	}

	/**
	 * @return
	 */
	public Boolean getInternal() {
		return internal;
	}

	/**
	 * @param internal
	 */
	public void setInternal(Boolean internal) {
		this.internal = internal;
	}


	/**
	 * @return
	 */
	public String getLoginName() {
		return loginName;
	}

	/**
	 * @param loginName
	 */
	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}


	/**
	 * @return
	 */
	public Boolean getMobileClient() {
		return mobileClient;
	}

	/**
	 * @param mobileClient
	 */
	public void setMobileClient(Boolean mobileClient) {
		this.mobileClient = mobileClient;
	}

	/**
	 * @return
	 */
	public String getMobileClientOwner() {
		return mobileClientOwner;
	}

	/**
	 * @param mobileClientOwner
	 */
	public void setMobileClientOwner(String mobileClientOwner) {
		this.mobileClientOwner = mobileClientOwner;
	}

	/**
	 * @return
	 */
	public String getMobileClientCategory() {
		return mobileClientCategory;
	}

	/**
	 * @param mobileClientCategory
	 */
	public void setMobileClientCategory(String mobileClientCategory) {
		this.mobileClientCategory = mobileClientCategory;
	}

	/**
	 * @return
	 */
	public String getMobileClientSubCategory() {
		return mobileClientSubCategory;
	}

	/**
	 * @param mobileClientSubCategory
	 */
	public void setMobileClientSubCategory(String mobileClientSubCategory) {
		this.mobileClientSubCategory = mobileClientSubCategory;
	}

	/**
	 * @return
	 */
	public String getMobileKey() {
		return mobileKey;
	}

	/**
	 * @param mobileKey
	 */
	public void setMobileKey(String mobileKey) {
		this.mobileKey = mobileKey;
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
	public String getPhoneContact1() {
		return phoneContact1;
	}

	/**
	 * @param phoneContact1
	 */
	public void setPhoneContact1(String phoneContact1) {
		this.phoneContact1 = phoneContact1;
	}

	/**
	 * @return
	 */
	public String getPhoneContact2() {
		return phoneContact2;
	}

	/**
	 * @param phoneContact2
	 */
	public void setPhoneContact2(String phoneContact2) {
		this.phoneContact2 = phoneContact2;
	}

	/**
	 * @return
	 */
	public String getPostCode() {
		return postCode;
	}

	/**
	 * @param postCode
	 */
	public void setPostCode(String postCode) {
		this.postCode = postCode;
	}

	/**
	 * @return
	 */
	public Long getKeyprovider() {
		return keyprovider;
	}

	/**
	 * @param keyprovider
	 */
	public void setKeyprovider(Long keyprovider) {
		this.keyprovider = keyprovider;
	}

	/**
	 * @return
	 */
	public Long getKeyRegion() {
		return keyRegion;
	}

	/**
	 * @param keyRegion
	 */
	public void setKeyRegion(Long keyRegion) {
		this.keyRegion = keyRegion;
	}

	/**
	 * @return
	 */
	public Boolean getsOLicenseInactive() {
		return sOLicenseInactive;
	}

	/**
	 * @param sOLicenseInactive
	 */
	public void setsOLicenseInactive(Boolean sOLicenseInactive) {
		this.sOLicenseInactive = sOLicenseInactive;
	}

	/**
	 * @return
	 */
	public String getState() {
		return state;
	}

	/**
	 * @param state
	 */
	public void setState(String state) {
		this.state = state;
	}

	/**
	 * @return
	 */
	public String getStateSubDivision() {
		return stateSubDivision;
	}

	/**
	 * @param stateSubDivision
	 */
	public void setStateSubDivision(String stateSubDivision) {
		this.stateSubDivision = stateSubDivision;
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
	public String getTechnicalCode() {
		return technicalCode;
	}

	/**
	 * @param technicalCode
	 */
	public void setTechnicalCode(String technicalCode) {
		this.technicalCode = technicalCode;
	}

	/**
	 * @return
	 */
	public Integer getTravelSpeed() {
		return travelSpeed;
	}

	/**
	 * @param travelSpeed
	 */
	public void setTravelSpeed(Integer travelSpeed) {
		this.travelSpeed = travelSpeed;
	}

	/**
	 * @return
	 */
	public String getVehicleRegistration() {
		return vehicleRegistration;
	}

	/**
	 * @param vehicleRegistration
	 */
	public void setVehicleRegistration(String vehicleRegistration) {
		this.vehicleRegistration = vehicleRegistration;
	}

	/**
	 * @return
	 */
	public Integer getYearOfVehicle() {
		return yearOfVehicle;
	}

	/**
	 * @param yearOfVehicle
	 */
	public void setYearOfVehicle(Integer yearOfVehicle) {
		this.yearOfVehicle = yearOfVehicle;
	}

	/**
	 * @return
	 */
	public Long getKeyAuxiliarEngineer() {
		return keyAuxiliarEngineer;
	}

	/**
	 * @param keyAuxiliarEngineer
	 */
	public void setKeyAuxiliarEngineer(Long keyAuxiliarEngineer) {
		this.keyAuxiliarEngineer = keyAuxiliarEngineer;
	}

	/**
	 * @return
	 */
	public Long getKeySupervisor() {
		return keySupervisor;
	}

	/**
	 * @param keySupervisor
	 */
	public void setKeySupervisor(Long keySupervisor) {
		this.keySupervisor = keySupervisor;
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
	 * @return the workingDistricts
	 */
	public String getWorkingDistricts() {
		return workingDistricts;
	}

	/**
	 * @param workingDistricts the workingDistricts to set
	 */
	public void setWorkingDistricts(String workingDistricts) {
		this.workingDistricts = workingDistricts;
	}

	/**
	 * @return the skills
	 */
	public String getSkills() {
		return skills;
	}

	/**
	 * @param skills the skills to set
	 */
	public void setSkills(String skills) {
		this.skills = skills;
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
	 * @return the position
	 */
	public String getPosition() {
		return position;
	}

	/**
	 * @param position the position to set
	 */
	public void setPosition(String position) {
		this.position = position;
	}

	/**
	 * @return the engineerType
	 */
	public String getEngineerType() {
		return engineerType;
	}

	/**
	 * @param engineerType the engineerType to set
	 */
	public void setEngineerType(String engineerType) {
		this.engineerType = engineerType;
	}

	/**
	 * @return the calendar
	 */
	public String getCalendar() {
		return calendar;
	}

	/**
	 * @param calendar the calendar to set
	 */
	public void setCalendar(String calendar) {
		this.calendar = calendar;
	}

	/**
	 * @return the latitude
	 */
	public Long getLatitude() {
		return latitude;
	}

	/**
	 * @param latitude the latitude to set
	 */
	public void setLatitude(Long latitude) {
		this.latitude = latitude;
	}

	/**
	 * @return the longitude
	 */
	public Long getLongitude() {
		return longitude;
	}

	/**
	 * @param longitude the longitude to set
	 */
	public void setLongitude(Long longitude) {
		this.longitude = longitude;
	}
	
	
	
}