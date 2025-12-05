package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.util.Date;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.entity.ISyncEntity;

/**
 * The persistent class for the RM_ENGINEER database table.
 * 
 * @author stefanini
 * 
 */
@Entity
@Table(name = "RM_ENGINEER")
public class Engineer extends EntityBase implements ISyncEntity,Serializable {

	/**
	 * Serialization number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "ENGINEER_ID", sequenceName = "SEQ_ENGINEER", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ENGINEER_ID")
	private Long id;
	
	/**
	 * Key from Click
	 */
	@Column(name="KEY",nullable=true)
	private Long key;

	/**
	 * Active
	 */
	@Column(name = "ACTIVE",nullable=false)
	private Boolean active;
	
	/**
	 * crewForExternalUse
	 */
	@Column(name = "CREW_FOR_INTERNAL_USE",nullable=false)
	private Boolean crewForInternalUse;
	

	/**
	 * Area
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "AREA_ID", nullable = false)
	private Area area;

	/**
	 * Availability factor
	 */
	@Column(name = "AVAILABILTY_FACTOR")
	private Integer availabiltyFactor;

	/**
	 * Birthday
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "BIRTHDAY")
	private Date birthday;

	/**
	 * Brand of vehicle
	 */
	@Column(name = "BRAND_OF_VEHICLE", length = 50)
	private String brandOfVehicle;

	/**
	 * Calendar
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "CALENDAR_ID")
	private Calendar calendar;

	/**
	 * City
	 */
	@Column(name = "CITY", length = 64,nullable=false)
	private String city;

	/**
	 * City sub division
	 */
	@Column(name = "CITY_SUB_DIVISION", length = 64)
	private String citySubDivision;

	/**
	 * Color
	 */
	@Column(name = "COLOR", length = 50)
	private String color;

	/**
	 * Contractor
	 */
	@Column(name = "CONTRACTOR")
	private Boolean contractor;

	/**
	 * Country
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "COUNTRY_ID", nullable = false)
	private Country country;

	/**
	 * Crew
	 */
	@Column(name = "CREW")
	private Boolean crew;

	/**
	 * Date of inactivation
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DATE_INACTIVATION")
	private Date dateInactivation;

	/**
	 * Date of entry
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DATE_OF_ENTRY")
	private Date dateOfEntry;

	/**
	 * District
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "DISTRICT_ID", nullable = false)
	private District district;

	/**
	 * Efficiency
	 */
	@Column(name = "EFFICIENCY")
	private Integer efficiency;

	/**
	 * Engineer position
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "ENGINEER_POSITION_ID", nullable = false)
	private EngineerPosition engineerPosition;

	/**
	 * Engineer status
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "ENGINEER_STATUS_ID")
	private EngineerStatus engineerStatus;

	/**
	 * Engineer type
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "ENGINEER_TYPE_ID", nullable = false)
	private EngineerType engineerType;

	/**
	 * Gis data source
	 */
	@Column(name = "GIS_DATA_SOURCE")
	private Double gisDataSource;

	/**
	 * Has dynamic data
	 */
	@Column(name = "HAS_DYNAMIC_DATA")
	private Boolean hasDynamicData;

	/**
	 * City
	 */
	@Column(name = "EMAIL", length = 64)
	private String email;
	
	/**
	 * Engineer id
	 */
	@Column(name = "ENGINEER_ID", nullable = false, length = 64)
	private String engineerId;

	/**
	 * Internal
	 */
	@Column(name = "INTERNAL")
	private Boolean internal;

	/**
	 * Latitude
	 */
	@Column(name = "LATITUDE")
	private Double latitude;

	/**
	 * Login name
	 */
	@Column(name = "LOGIN_NAME", length = 64, nullable = false)
	private String loginName;

	/**
	 * Longitude
	 */
	@Column(name = "LONGITUDE")
	private Double longitude;

	/**
	 * Mobile client
	 */
	@Column(name = "MOBILE_CLIENT",nullable=false)
	private Boolean mobileClient;
	
	/**
	 * Mobile client
	 */
	@Column(name = "MOBILE_CLIENT_OWNER",length=100)
	private String mobileClientOwner;
	
	/**
	 * Mobile client
	 */
	@Column(name = "MOBILE_CLIENT_CATEGORY",length=100)
	private String mobileClientCategory;
	
	/**
	 * Mobile client
	 */
	@Column(name = "MOBILE_CLIENT_SUB_CATEGORY",length=100)
	private String mobileClientSubCategory;

	/**
	 * Mobile key
	 */
	@Column(name = "MOBILE_KEY")
	private String mobileKey;

	/**
	 * Name
	 */
	@Column(name = "NAME", nullable = false, length = 64)
	private String name;

	/**
	 * Phone contact 1
	 */
	@Column(name = "PHONE_CONTACT1", length = 50)
	private String phoneContact1;

	/**
	 * Phone contact 2
	 */
	@Column(name = "PHONE_CONTACT2", length = 50)
	private String phoneContact2;

	/**
	 * Post code
	 */
	@Column(name = "POST_CODE", length = 64)
	private String postCode;

	/**
	 * Provider
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "PROVIDER_ID", nullable = false)
	private Provider provider;

	/**
	 * Region
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "REGION_ID", nullable = false)
	private Region region;

	/**
	 * Revision
	 */
	@Column(name = "REVISION")
	private Integer revision;

	/**
	 * SOLicenseInactive
	 */
	@Column(name = "SO_LICENSE_INACTIVE")
	private boolean sOLicenseInactive;
	
	/**
	 * State
	 */
	@Column(name = "STATE", length = 64)
	private String state;

	/**
	 * State sub division
	 */
	@Column(name = "STATE_SUB_DIVISION", length = 64)
	private String stateSubDivision;

	/**
	 * Street
	 */
	@Column(name = "STREET", length = 200,nullable=false)
	private String street;

	/**
	 * Technical code
	 */
	@Column(name = "TECHNICAL_CODE", length = 64)
	private String technicalCode;
	
	@Transient
	private String technicalCodeCountry;
	
	@Transient
	private String technicalCodeProvider;
	
	@Transient
	private String technicalCodeAux;

	/**
	 * Travel speed
	 */
	@Column(name = "TRAVEL_SPEED")
	private Integer travelSpeed;

	/**
	 * Vehicle registration
	 */
	@Column(name = "VEHICLE_REGISTRATION", length = 50)
	private String vehicleRegistration;

	/**
	 * Year of vehicle
	 */
	@Column(name = "YEAR_OF_VEHICLE")	
	private Integer yearOfVehicle;
	
	/**
	 * supervisor
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "AUXILIAR_ENGINEER")
	private Engineer auxiliarEngineer;

	/**
	 * dependingTechnician
	 */
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "auxiliarEngineer")
	private Set<Engineer> assignedAuxiliary;
	
	/**
	 * supervisor
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "SUPERVISOR_ENGINEER")
	private Engineer supervisor;

	/**
	 * dependingTechnician
	 */
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "supervisor")
	private Set<Engineer> dependingTechnician;
	
	@Column(name = "REFERENCE_CODE")
	private Long referenceCode;
	
	/**
	 * The skills
	 */
	@Transient
	private List<Skill> skills;
	
	@Transient
	private Long longitudeLong;
	
	@Transient
	private Long latitudeLong;
	
	/**
	 * The districts
	 */
	@Transient
	private List<District> districts;
	
	@Transient
	private String countryName;
	
	/**
	 * Default constructor
	 */
	public Engineer() {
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
	 * @return the active
	 */
	public Boolean getActive() {
		return active;
	}

	/**
	 * @param active
	 *            the active to set
	 */
	public void setActive(Boolean active) {
		this.active = active;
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
	 * @return the availabiltyFactor
	 */
	public Integer getAvailabiltyFactor() {
		return availabiltyFactor;
	}

	/**
	 * @param availabiltyFactor
	 *            the availabiltyFactor to set
	 */
	public void setAvailabiltyFactor(Integer availabiltyFactor) {
		this.availabiltyFactor = availabiltyFactor;
	}

	/**
	 * @return the birthday
	 */
	public Date getBirthday() {
		return birthday;
	}

	/**
	 * @param birthday
	 *            the birthday to set
	 */
	public void setBirthday(Date birthday) {
		this.birthday = birthday;
	}

	/**
	 * @return the brandOfVehicle
	 */
	public String getBrandOfVehicle() {
		return brandOfVehicle;
	}

	/**
	 * @param brandOfVehicle
	 *            the brandOfVehicle to set
	 */
	public void setBrandOfVehicle(String brandOfVehicle) {
		this.brandOfVehicle = brandOfVehicle;
	}

	/**
	 * @return the calendar
	 */
	public Calendar getCalendar() {
		return calendar;
	}

	/**
	 * @param calendar
	 *            the calendar to set
	 */
	public void setCalendar(Calendar calendar) {
		this.calendar = calendar;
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
	 * @return the citySubDivision
	 */
	public String getCitySubDivision() {
		return citySubDivision;
	}

	/**
	 * @param citySubDivision
	 *            the citySubDivision to set
	 */
	public void setCitySubDivision(String citySubDivision) {
		this.citySubDivision = citySubDivision;
	}

	/**
	 * @return the color
	 */
	public String getColor() {
		return color;
	}

	/**
	 * @param color
	 *            the color to set
	 */
	public void setColor(String color) {
		this.color = color;
	}

	/**
	 * @return the contractor
	 */
	public Boolean getContractor() {
		return contractor;
	}

	/**
	 * @param contractor
	 *            the contractor to set
	 */
	public void setContractor(Boolean contractor) {
		this.contractor = contractor;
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
	 * @return the crew
	 */
	public Boolean getCrew() {
		return crew;
	}

	/**
	 * @param crew
	 *            the crew to set
	 */
	public void setCrew(Boolean crew) {
		this.crew = crew;
	}

	/**
	 * @return the dateInactivation
	 */
	public Date getDateInactivation() {
		return dateInactivation;
	}

	/**
	 * @param dateInactivation
	 *            the dateInactivation to set
	 */
	public void setDateInactivation(Date dateInactivation) {
		this.dateInactivation = dateInactivation;
	}

	/**
	 * @return the dateOfEntry
	 */
	public Date getDateOfEntry() {
		return dateOfEntry;
	}

	/**
	 * @param dateOfEntry
	 *            the dateOfEntry to set
	 */
	public void setDateOfEntry(Date dateOfEntry) {
		this.dateOfEntry = dateOfEntry;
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
	 * @return the efficiency
	 */
	public Integer getEfficiency() {
		return efficiency;
	}

	/**
	 * @param efficiency
	 *            the efficiency to set
	 */
	public void setEfficiency(Integer efficiency) {
		this.efficiency = efficiency;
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
	 * @return the engineerPosition
	 */
	public EngineerPosition getEngineerPosition() {
		return engineerPosition;
	}

	/**
	 * @param engineerPosition
	 *            the engineerPosition to set
	 */
	public void setEngineerPosition(EngineerPosition engineerPosition) {
		this.engineerPosition = engineerPosition;
	}

	/**
	 * @return the engineerStatus
	 */
	public EngineerStatus getEngineerStatus() {
		return engineerStatus;
	}

	/**
	 * @param engineerStatus
	 *            the engineerStatus to set
	 */
	public void setEngineerStatus(EngineerStatus engineerStatus) {
		this.engineerStatus = engineerStatus;
	}

	/**
	 * @return the engineerType
	 */
	public EngineerType getEngineerType() {
		return engineerType;
	}

	/**
	 * @param engineerType
	 *            the engineerType to set
	 */
	public void setEngineerType(EngineerType engineerType) {
		this.engineerType = engineerType;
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
	 * @return the hasDynamicData
	 */
	public Boolean getHasDynamicData() {
		return hasDynamicData;
	}

	/**
	 * @param hasDynamicData
	 *            the hasDynamicData to set
	 */
	public void setHasDynamicData(Boolean hasDynamicData) {
		this.hasDynamicData = hasDynamicData;
	}

	/**
	 * @return the engineerId
	 */
	public String getEngineerId() {
		return engineerId;
	}

	/**
	 * @param engineerId
	 *            the engineerId to set
	 */
	public void setEngineerId(String engineerId) {
		this.engineerId = engineerId;
	}

	/**
	 * @return the internal
	 */
	public Boolean getInternal() {
		return internal;
	}

	/**
	 * @param internal
	 *            the internal to set
	 */
	public void setInternal(Boolean internal) {
		this.internal = internal;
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
	 * @return the loginName
	 */
	public String getLoginName() {
		return loginName;
	}

	/**
	 * @param loginName
	 *            the loginName to set
	 */
	public void setLoginName(String loginName) {
		this.loginName = loginName;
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
	 * @return the mobileClient
	 */
	public Boolean getMobileClient() {
		return mobileClient;
	}

	/**
	 * @param mobileClient
	 *            the mobileClient to set
	 */
	public void setMobileClient(Boolean mobileClient) {
		this.mobileClient = mobileClient;
	}

	/**
	 * @return the mobileKey
	 */
	public String getMobileKey() {
		return mobileKey;
	}

	/**
	 * @param mobileKey
	 *            the mobileKey to set
	 */
	public void setMobileKey(String mobileKey) {
		this.mobileKey = mobileKey;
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
	 * @return the phoneContact1
	 */
	public String getPhoneContact1() {
		return phoneContact1;
	}

	/**
	 * @param phoneContact1
	 *            the phoneContact1 to set
	 */
	public void setPhoneContact1(String phoneContact1) {
		this.phoneContact1 = phoneContact1;
	}

	/**
	 * @return the phoneContact2
	 */
	public String getPhoneContact2() {
		return phoneContact2;
	}

	/**
	 * @param phoneContact2
	 *            the phoneContact2 to set
	 */
	public void setPhoneContact2(String phoneContact2) {
		this.phoneContact2 = phoneContact2;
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
	 * @return the provider
	 */
	public Provider getProvider() {
		return provider;
	}

	/**
	 * @param provider
	 *            the provider to set
	 */
	public void setProvider(Provider provider) {
		this.provider = provider;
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
	 * @return the stateSubDivision
	 */
	public String getStateSubDivision() {
		return stateSubDivision;
	}

	/**
	 * @param stateSubDivision
	 *            the stateSubDivision to set
	 */
	public void setStateSubDivision(String stateSubDivision) {
		this.stateSubDivision = stateSubDivision;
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
	 * @return the technicalCode
	 */
	public String getTechnicalCode() {
		return technicalCode;
	}

	/**
	 * @param technicalCode
	 *            the technicalCode to set
	 */
	public void setTechnicalCode(String technicalCode) {
		this.technicalCode = technicalCode;
	}

	/**
	 * @return the travelSpeed
	 */
	public Integer getTravelSpeed() {
		return travelSpeed;
	}

	/**
	 * @param travelSpeed
	 *            the travelSpeed to set
	 */
	public void setTravelSpeed(Integer travelSpeed) {
		this.travelSpeed = travelSpeed;
	}

	/**
	 * @return the vehicleRegistration
	 */
	public String getVehicleRegistration() {
		return vehicleRegistration;
	}

	/**
	 * @param vehicleRegistration
	 *            the vehicleRegistration to set
	 */
	public void setVehicleRegistration(String vehicleRegistration) {
		this.vehicleRegistration = vehicleRegistration;
	}

	/**
	 * @return the yearOfVehicle
	 */
	public Integer getYearOfVehicle() {
		return yearOfVehicle;
	}

	/**
	 * @param yearOfVehicle
	 *            the yearOfVehicle to set
	 */
	public void setYearOfVehicle(Integer yearOfVehicle) {
		this.yearOfVehicle = yearOfVehicle;
	}	

	/**
	 * @return the mobileClientOwner
	 */
	public String getMobileClientOwner() {
		return mobileClientOwner;
	}

	/**
	 * @param mobileClientOwner the mobileClientOwner to set
	 */
	public void setMobileClientOwner(String mobileClientOwner) {
		this.mobileClientOwner = mobileClientOwner;
	}

	/**
	 * @return the mobileClientCategory
	 */
	public String getMobileClientCategory() {
		return mobileClientCategory;
	}

	/**
	 * @param mobileClientCategory the mobileClientCategory to set
	 */
	public void setMobileClientCategory(String mobileClientCategory) {
		this.mobileClientCategory = mobileClientCategory;
	}

	/**
	 * @return the mobileClientSubCategory
	 */
	public String getMobileClientSubCategory() {
		return mobileClientSubCategory;
	}

	/**
	 * @param mobileClientSubCategory the mobileClientSubCategory to set
	 */
	public void setMobileClientSubCategory(String mobileClientSubCategory) {
		this.mobileClientSubCategory = mobileClientSubCategory;
	}
	
	/**
	 * @return the crewForInternalUse
	 */
	public Boolean getCrewForInternalUse() {
		return crewForInternalUse;
	}

	/**
	 * @param crewForInternalUse the crewForInternalUse to set
	 */
	public void setCrewForInternalUse(Boolean crewForInternalUse) {
		this.crewForInternalUse = crewForInternalUse;
	}

	/**
	 * @return the supervisor
	 */
	public Engineer getSupervisor() {
		return supervisor;
	}

	/**
	 * @param supervisor the supervisor to set
	 */
	public void setSupervisor(Engineer supervisor) {
		this.supervisor = supervisor;
	}	

	/**
	 * @return the dependingTechnician
	 */
	public Set<Engineer> getDependingTechnician() {
		return dependingTechnician;
	}

	/**
	 * @param dependingTechnician the dependingTechnician to set
	 */
	public void setDependingTechnician(Set<Engineer> dependingTechnician) {
		this.dependingTechnician = dependingTechnician;
	}

	/**
	 * @return the auxiliarEngineer
	 */
	public Engineer getAuxiliarEngineer() {
		return auxiliarEngineer;
	}

	/**
	 * @param auxiliarEngineer the auxiliarEngineer to set
	 */
	public void setAuxiliarEngineer(Engineer auxiliarEngineer) {
		this.auxiliarEngineer = auxiliarEngineer;
	}

	/**
	 * @return the assignedAuxiliary
	 */
	public Set<Engineer> getAssignedAuxiliary() {
		return assignedAuxiliary;
	}

	/**
	 * @param assignedAuxiliary the assignedAuxiliary to set
	 */
	public void setAssignedAuxiliary(Set<Engineer> assignedAuxiliary) {
		this.assignedAuxiliary = assignedAuxiliary;
	}

	/**
	 * @return the sOLicenseInactive
	 */
	public boolean issOLicenseInactive() {
		return sOLicenseInactive;
	}

	/**
	 * @param sOLicenseInactive the sOLicenseInactive to set
	 */
	public void setsOLicenseInactive(boolean sOLicenseInactive) {
		this.sOLicenseInactive = sOLicenseInactive;
	}	

	/**
	 * @return the technicalCodeCountry
	 */
	public String getTechnicalCodeCountry() {
		return technicalCodeCountry;
	}

	/**
	 * @param technicalCodeCountry the technicalCodeCountry to set
	 */
	public void setTechnicalCodeCountry(String technicalCodeCountry) {
		this.technicalCodeCountry = technicalCodeCountry;
	}

	/**
	 * @return the technicalCodeProvider
	 */
	public String getTechnicalCodeProvider() {
		return technicalCodeProvider;
	}

	/**
	 * @param technicalCodeProvider the technicalCodeProvider to set
	 */
	public void setTechnicalCodeProvider(String technicalCodeProvider) {
		this.technicalCodeProvider = technicalCodeProvider;
	}

	/**
	 * @return the technicalCodeAux
	 */
	public String getTechnicalCodeAux() {
		return technicalCodeAux;
	}

	/**
	 * @param technicalCodeAux the technicalCodeAux to set
	 */
	public void setTechnicalCodeAux(String technicalCodeAux) {
		this.technicalCodeAux = technicalCodeAux;
	}	

	/**
	 * @return the skills
	 */
	public List<Skill> getSkills() {
		return skills;
	}

	/**
	 * @param skills the skills to set
	 */
	public void setSkills(List<Skill> skills) {
		this.skills = skills;
	}

	/**
	 * @return the districts
	 */
	public List<District> getDistricts() {
		return districts;
	}

	/**
	 * @param districts the districts to set
	 */
	public void setDistricts(List<District> districts) {
		this.districts = districts;
	}
	
	/**
	 * @return the referenceCode
	 */
	public Long getReferenceCode() {
		return referenceCode;
	}

	/**
	 * @param referenceCode the referenceCode to set
	 */
	public void setReferenceCode(Long referenceCode) {
		this.referenceCode = referenceCode;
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
	 * @return the longitudeLong
	 */
	public Long getLongitudeLong() {
		return longitudeLong;
	}

	/**
	 * @param longitudeLong the longitudeLong to set
	 */
	public void setLongitudeLong(Long longitudeLong) {
		this.longitudeLong = longitudeLong;
	}

	/**
	 * @return the latitudeLong
	 */
	public Long getLatitudeLong() {
		return latitudeLong;
	}

	/**
	 * @param latitudeLong the latitudeLong to set
	 */
	public void setLatitudeLong(Long latitudeLong) {
		this.latitudeLong = latitudeLong;
	}

	@Override
	public String toString() {
		return "Engineer [id=" + id + ", key=" + key + ", active=" + active
				+ ", crewForInternalUse=" + crewForInternalUse + ", area="
				+ area + ", availabiltyFactor=" + availabiltyFactor
				+ ", birthday=" + birthday + ", brandOfVehicle="
				+ brandOfVehicle + ", calendar=" + calendar + ", city=" + city
				+ ", citySubDivision=" + citySubDivision + ", color=" + color
				+ ", contractor=" + contractor + ", country=" + country
				+ ", crew=" + crew + ", dateInactivation=" + dateInactivation
				+ ", dateOfEntry=" + dateOfEntry + ", district=" + district
				+ ", efficiency=" + efficiency + ", engineerPosition="
				+ engineerPosition + ", engineerStatus=" + engineerStatus
				+ ", engineerType=" + engineerType + ", gisDataSource="
				+ gisDataSource + ", hasDynamicData=" + hasDynamicData
				+ ", email=" + email + ", engineerId=" + engineerId
				+ ", internal=" + internal + ", latitude=" + latitude
				+ ", loginName=" + loginName + ", longitude=" + longitude
				+ ", mobileClient=" + mobileClient + ", mobileClientOwner="
				+ mobileClientOwner + ", mobileClientCategory="
				+ mobileClientCategory + ", mobileClientSubCategory="
				+ mobileClientSubCategory + ", mobileKey=" + mobileKey
				+ ", name=" + name + ", phoneContact1=" + phoneContact1
				+ ", phoneContact2=" + phoneContact2 + ", postCode=" + postCode
				+ ", provider=" + provider + ", region=" + region
				+ ", revision=" + revision + ", sOLicenseInactive="
				+ sOLicenseInactive + ", state=" + state
				+ ", stateSubDivision=" + stateSubDivision + ", street="
				+ street + ", technicalCode=" + technicalCode
				+ ", technicalCodeCountry=" + technicalCodeCountry
				+ ", technicalCodeProvider=" + technicalCodeProvider
				+ ", technicalCodeAux=" + technicalCodeAux + ", travelSpeed="
				+ travelSpeed + ", vehicleRegistration=" + vehicleRegistration
				+ ", yearOfVehicle=" + yearOfVehicle + ", auxiliarEngineer="
				+ auxiliarEngineer + ", assignedAuxiliary=" + assignedAuxiliary
				+ ", supervisor=" + supervisor + ", dependingTechnician="
				+ dependingTechnician + ", referenceCode=" + referenceCode
				+ ", skills=" + skills + ", longitudeLong=" + longitudeLong
				+ ", latitudeLong=" + latitudeLong + ", districts=" + districts
				+ ", countryName=" + countryName + "]";
	}
	
}