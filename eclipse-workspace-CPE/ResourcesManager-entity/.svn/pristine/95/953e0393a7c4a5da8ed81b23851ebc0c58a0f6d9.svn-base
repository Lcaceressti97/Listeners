package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.millicom.rm.api.entity.EntityBase;

/**
 * The persistent class for the RM_ASSIGNMENT database table.
 * 
 * @author stefanini
 * 
 */
@Entity
@Table(name = "RM_ASSIGNMENT")
public class Assignment extends EntityBase implements Serializable {

	/**
	 * Serialization number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "ASSIGNMENT_ID", sequenceName = "SEQ_ASSIGNMENT", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ASSIGNMENT_ID")
	private Long id;

	/**
	 * Key from Click
	 */
	@Column(name = "KEY", nullable = true)
	private Long key;

	/**
	 * Absence request
	 */
	@Column(name = "ABSENCE_REQUEST", length = 50)
	private String absenceRequest;

	/**
	 * Assignment engineers
	 */
	@Column(name = "ASSIGNMENT_ENGINEERS", length = 128)
	private String assignmentEngineers;

	/**
	 * Assignment source
	 */
	@Column(name = "ASSIGNMENT_SOURCE")
	private Integer assignmentSource;

	/**
	 * Binary data
	 */
	@Column(name = "BINARY_DATA", length = 256)
	private String binaryData;

	/**
	 * City
	 */
	@Column(name = "CITY", length = 64)
	private String city;

	/**
	 * City sub division
	 */
	@Column(name = "CITY_SUB_DIVISION", length = 64)
	private String citySubDivision;

	/**
	 * Comment
	 */
	@Column(name = "COMMENT_ASSIGMENT", length = 255)
	private String comment;

	/**
	 * Contractor index
	 */
	@Column(name = "CONTRACTOR_INDEX")
	private Integer contractorIndex;

	/**
	 * Country
	 */
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "COUNTRY_ID", nullable = false)
	private Country country;

	/**
	 * External comment
	 */
	@Column(name = "EXTERNAL_COMMENT", length = 200)
	private String externalComment;

	/**
	 * External reference id
	 */
	@Column(name = "EXTERNAL_REFERENCE_ID", length = 50)
	private String externalReferenceId;

	/**
	 * Finish
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "FINISH_DATE")
	private Date finish;

	/**
	 * Gis data source
	 */
	@Column(name = "GIS_DATA_SOURCE")
	private Double gisDataSource;

	/**
	 * Assignment id
	 */
	@Column(name = "ASSIGN_ID", length = 50)
	private String assignmentId;

	/**
	 * Ignore in roster
	 */
	@Column(name = "IGNORE_IN_ROSTER")
	private Integer ignoreInRoster;

	/**
	 * Include break duration
	 */
	@Column(name = "INCLUDE_BREAK_DURATION")
	private Integer includeBreakDuration;

	/**
	 * Is break include
	 */
	@Column(name = "IS_BREAK_INCLUDE")
	private Boolean isBreakInclude;

	/**
	 * Is crew assignment
	 */
	@Column(name = "IS_CREW_ASSIGNMENT")
	private Boolean isCrewAssignment;

	/**
	 * Latitude
	 */
	@Column(name = "LATITUDE")
	private Double latitude;

	/**
	 * Location
	 */
	@Column(name = "LOCATION", length = 64)
	private String location;

	/**
	 * Logic policy
	 */
	@Column(name = "LOGIC_POLICY", length = 128)
	private String logicPolicy;

	/**
	 * Longitude
	 */
	@Column(name = "LONGITUDE")
	private Double longitude;

	/**
	 * Non availability type
	 */
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "NON_AVAILABILITY_TYPE_ID")
	private NonAvailabilityType nonAvailabilityType;

	/**
	 * Post code
	 */
	@Column(name = "POST_CODE", length = 64)
	private String postCode;

	/**
	 * Revision
	 */
	@Column(name = "REVISION")
	private Integer revision;

	/**
	 * Start
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "START_DATE")
	private Date start;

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
	@Column(name = "STREET", length = 64)
	private String street;

	/**
	 * Task
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "TASK_ID", nullable = false)
	private Task task;

	/**
	 * Work agreement id
	 */
	@Column(name = "WORK_AGREEMENT_ID", length = 50)
	private String workAgreementId;

	/**
	 * Default constructor
	 */
	public Assignment() {
	}

	/**
	 * @return the id
	 */
	@Override
	public Long getId() {
		return id;
	}

	/**
	 * @return the key
	 */
	public Long getKey() {
		return key;
	}

	/**
	 * @param key
	 *            the key to set
	 */
	public void setKey(Long key) {
		this.key = key;
	}

	/**
	 * @param id
	 *            the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return the absenceRequest
	 */
	public String getAbsenceRequest() {
		return absenceRequest;
	}

	/**
	 * @param absenceRequest
	 *            the absenceRequest to set
	 */
	public void setAbsenceRequest(String absenceRequest) {
		this.absenceRequest = absenceRequest;
	}

	/**
	 * @return the assignmentEngineers
	 */
	public String getAssignmentEngineers() {
		return assignmentEngineers;
	}

	/**
	 * @param assignmentEngineers
	 *            the assignmentEngineers to set
	 */
	public void setAssignmentEngineers(String assignmentEngineers) {
		this.assignmentEngineers = assignmentEngineers;
	}

	/**
	 * @return the assignmentSource
	 */
	public Integer getAssignmentSource() {
		return assignmentSource;
	}

	/**
	 * @param assignmentSource
	 *            the assignmentSource to set
	 */
	public void setAssignmentSource(Integer assignmentSource) {
		this.assignmentSource = assignmentSource;
	}

	/**
	 * @return the binaryData
	 */
	public String getBinaryData() {
		return binaryData;
	}

	/**
	 * @param binaryData
	 *            the binaryData to set
	 */
	public void setBinaryData(String binaryData) {
		this.binaryData = binaryData;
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
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * @param comment
	 *            the comment to set
	 */
	public void setComment(String comment) {
		this.comment = comment;
	}

	/**
	 * @return the contractorIndex
	 */
	public Integer getContractorIndex() {
		return contractorIndex;
	}

	/**
	 * @param contractorIndex
	 *            the contractorIndex to set
	 */
	public void setContractorIndex(Integer contractorIndex) {
		this.contractorIndex = contractorIndex;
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
	 * @return the externalComment
	 */
	public String getExternalComment() {
		return externalComment;
	}

	/**
	 * @param externalComment
	 *            the externalComment to set
	 */
	public void setExternalComment(String externalComment) {
		this.externalComment = externalComment;
	}

	/**
	 * @return the externalReferenceId
	 */
	public String getExternalReferenceId() {
		return externalReferenceId;
	}

	/**
	 * @param externalReferenceId
	 *            the externalReferenceId to set
	 */
	public void setExternalReferenceId(String externalReferenceId) {
		this.externalReferenceId = externalReferenceId;
	}

	/**
	 * @return the finish
	 */
	public Date getFinish() {
		return finish;
	}

	/**
	 * @param finish
	 *            the finish to set
	 */
	public void setFinish(Date finish) {
		this.finish = finish;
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
	 * @return the assignmentId
	 */
	public String getAssignmentId() {
		return assignmentId;
	}

	/**
	 * @param assignmentId
	 *            the assignmentId to set
	 */
	public void setAssignmentId(String assignmentId) {
		this.assignmentId = assignmentId;
	}

	/**
	 * @return the ignoreInRoster
	 */
	public Integer getIgnoreInRoster() {
		return ignoreInRoster;
	}

	/**
	 * @param ignoreInRoster
	 *            the ignoreInRoster to set
	 */
	public void setIgnoreInRoster(Integer ignoreInRoster) {
		this.ignoreInRoster = ignoreInRoster;
	}

	/**
	 * @return the includeBreakDuration
	 */
	public Integer getIncludeBreakDuration() {
		return includeBreakDuration;
	}

	/**
	 * @param includeBreakDuration
	 *            the includeBreakDuration to set
	 */
	public void setIncludeBreakDuration(Integer includeBreakDuration) {
		this.includeBreakDuration = includeBreakDuration;
	}

	/**
	 * @return the isBreakInclude
	 */
	public Boolean getIsBreakInclude() {
		return isBreakInclude;
	}

	/**
	 * @param isBreakInclude
	 *            the isBreakInclude to set
	 */
	public void setIsBreakInclude(Boolean isBreakInclude) {
		this.isBreakInclude = isBreakInclude;
	}

	/**
	 * @return the isCrewAssignment
	 */
	public Boolean getIsCrewAssignment() {
		return isCrewAssignment;
	}

	/**
	 * @param isCrewAssignment
	 *            the isCrewAssignment to set
	 */
	public void setIsCrewAssignment(Boolean isCrewAssignment) {
		this.isCrewAssignment = isCrewAssignment;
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
	 * @return the location
	 */
	public String getLocation() {
		return location;
	}

	/**
	 * @param location
	 *            the location to set
	 */
	public void setLocation(String location) {
		this.location = location;
	}

	/**
	 * @return the logicPolicy
	 */
	public String getLogicPolicy() {
		return logicPolicy;
	}

	/**
	 * @param logicPolicy
	 *            the logicPolicy to set
	 */
	public void setLogicPolicy(String logicPolicy) {
		this.logicPolicy = logicPolicy;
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
	 * @return the nonAvailabilityType
	 */
	public NonAvailabilityType getNonAvailabilityType() {
		return nonAvailabilityType;
	}

	/**
	 * @param nonAvailabilityType
	 *            the nonAvailabilityType to set
	 */
	public void setNonAvailabilityType(NonAvailabilityType nonAvailabilityType) {
		this.nonAvailabilityType = nonAvailabilityType;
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
	 * @return the start
	 */
	public Date getStart() {
		return start;
	}

	/**
	 * @param start
	 *            the start to set
	 */
	public void setStart(Date start) {
		this.start = start;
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
	 * @return the task
	 */
	public Task getTask() {
		return task;
	}

	/**
	 * @param task
	 *            the task to set
	 */
	public void setTask(Task task) {
		this.task = task;
	}

	/**
	 * @return the workAgreementId
	 */
	public String getWorkAgreementId() {
		return workAgreementId;
	}

	/**
	 * @param workAgreementId
	 *            the workAgreementId to set
	 */
	public void setWorkAgreementId(String workAgreementId) {
		this.workAgreementId = workAgreementId;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "Assignment [id=" + id + ", absenceRequest=" + absenceRequest
				+ ", assignmentEngineers=" + assignmentEngineers
				+ ", assignmentSource=" + assignmentSource + ", binaryData="
				+ binaryData + ", city=" + city + ", citySubDivision="
				+ citySubDivision + ", comment=" + comment
				+ ", contractorIndex=" + contractorIndex + ", country="
				+ country + ", externalComment=" + externalComment
				+ ", externalReferenceId=" + externalReferenceId + ", finish="
				+ finish + ", gisDataSource=" + gisDataSource
				+ ", assignmentId=" + assignmentId + ", ignoreInRoster="
				+ ignoreInRoster + ", includeBreakDuration="
				+ includeBreakDuration + ", isBreakInclude=" + isBreakInclude
				+ ", isCrewAssignment=" + isCrewAssignment + ", latitude="
				+ latitude + ", location=" + location + ", logicPolicy="
				+ logicPolicy + ", longitude=" + longitude
				+ ", nonAvailabilityType=" + nonAvailabilityType
				+ ", postCode=" + postCode + ", revision=" + revision
				+ ", start=" + start + ", state=" + state
				+ ", stateSubDivision=" + stateSubDivision + ", street="
				+ street + ", task=" + task + ", workAgreementId="
				+ workAgreementId + ", status=" + status + "]";
	}

}