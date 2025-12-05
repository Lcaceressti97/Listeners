/*
 * Classname: RequestGetAvailabilityAppointmentDTO.java
 * @version 19/04/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.api.dto;

import java.io.Serializable;
import java.util.Date;

/**
 * The Class RequestGetAvailabilityAppointmentDTO.
 */
public class RequestGetAvailabilityAppointmentDTO implements Serializable {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The node name.
	 */
	private String nodeName;
	
	/**
	 * The Call id.
	 */
	private String CallID;	 
	
	/**
	 * The Number.
	 */
	private Integer Number;     
	
	/**
	 * The Open date.
	 */
	private Date OpenDate;	 //Fecha y hora sin segundos
	
	/**
	 * The Early start.
	 */
	private Date EarlyStart; //Fecha y hora sin segundos
	
	/**
	 * The Due date.
	 */
	private Date DueDate;	 //Fecha y hora sin segundos
	
	/**
	 * The Late start.
	 */
	private Date LateStart;	 //Fecha y hora sin segundos
	
	/**
	 * The Area.
	 */
	private String Area;	 
	
	/**
	 * The Region.
	 */
	private String Region;	 
	
	/**
	 * The District.
	 */
	private String District; 
	
	/**
	 * The Priority.
	 */
	private Integer Priority;	 
	
	/**
	 * The Task type category.
	 */
	private String TaskTypeCategory;	        
	
	/**
	 * The Task type.
	 */
	private String TaskType;	                
	
	/**
	 * The Duration.
	 */
	private Integer Duration;	                    
	
	/**
	 * The Number of required engineers.
	 */
	private Integer NumberOfRequiredEngineers;	    
	
	/**
	 * The MC billing account info.
	 */
	private String MCBillingAccountInfo;	    
	
	/**
	 * The City.
	 */
	private String City;	                    
	
	/**
	 * The Country id.
	 */
	private String CountryID;	                
	
	/**
	 * The Profile.
	 */
	private String Profile;	                    
	
	/**
	 * The Period start.
	 */
	private Date PeriodStart; 	                //Fecha y hora sin segundos
	
	/**
	 * The Period finish.
	 */
	private Date PeriodFinish;	                //Fecha y hora sin segundos
	
	/**
	 * The Exclude current appointment.
	 */
	private boolean ExcludeCurrentAppointment;
	
	/**
	 * The time zone.
	 */
	private String timeZone;
	
	/**
	 * longitude
	 */
	private String longitude;
	
	/**
	 * latitude
	 */
	private String latitude;
	
	

	/**
	 * Gets the node name.
	 *
	 * @return the node name
	 */
	public String getNodeName() {
		return nodeName;
	}

	/**
	 * Gets the call id.
	 *
	 * @return the call id
	 */
	public String getCallID() {
		return CallID;
	}

	/**
	 * Gets the number.
	 *
	 * @return the number
	 */
	public Integer getNumber() {
		return Number;
	}

	/**
	 * Gets the open date.
	 *
	 * @return the open date
	 */
	public Date getOpenDate() {
		return OpenDate;
	}

	/**
	 * Gets the early start.
	 *
	 * @return the early start
	 */
	public Date getEarlyStart() {
		return EarlyStart;
	}

	/**
	 * Gets the due date.
	 *
	 * @return the due date
	 */
	public Date getDueDate() {
		return DueDate;
	}

	/**
	 * Gets the late start.
	 *
	 * @return the late start
	 */
	public Date getLateStart() {
		return LateStart;
	}

	/**
	 * Gets the area.
	 *
	 * @return the area
	 */
	public String getArea() {
		return Area;
	}

	/**
	 * Gets the region.
	 *
	 * @return the region
	 */
	public String getRegion() {
		return Region;
	}

	/**
	 * Gets the district.
	 *
	 * @return the district
	 */
	public String getDistrict() {
		return District;
	}

	/**
	 * Gets the priority.
	 *
	 * @return the priority
	 */
	public Integer getPriority() {
		return Priority;
	}

	/**
	 * Gets the task type category.
	 *
	 * @return the task type category
	 */
	public String getTaskTypeCategory() {
		return TaskTypeCategory;
	}

	/**
	 * Gets the task type.
	 *
	 * @return the task type
	 */
	public String getTaskType() {
		return TaskType;
	}

	/**
	 * Gets the duration.
	 *
	 * @return the duration
	 */
	public Integer getDuration() {
		return Duration;
	}

	/**
	 * Gets the number of required engineers.
	 *
	 * @return the number of required engineers
	 */
	public Integer getNumberOfRequiredEngineers() {
		return NumberOfRequiredEngineers;
	}

	/**
	 * Gets the MC billing account info.
	 *
	 * @return the MC billing account info
	 */
	public String getMCBillingAccountInfo() {
		return MCBillingAccountInfo;
	}

	/**
	 * Gets the city.
	 *
	 * @return the city
	 */
	public String getCity() {
		return City;
	}

	/**
	 * Gets the country id.
	 *
	 * @return the country id
	 */
	public String getCountryID() {
		return CountryID;
	}

	/**
	 * Gets the profile.
	 *
	 * @return the profile
	 */
	public String getProfile() {
		return Profile;
	}

	/**
	 * Gets the period start.
	 *
	 * @return the period start
	 */
	public Date getPeriodStart() {
		return PeriodStart;
	}

	/**
	 * Gets the period finish.
	 *
	 * @return the period finish
	 */
	public Date getPeriodFinish() {
		return PeriodFinish;
	}

	/**
	 * Checks if is exclude current appointment.
	 *
	 * @return true, if is exclude current appointment
	 */
	public boolean isExcludeCurrentAppointment() {
		return ExcludeCurrentAppointment;
	}

	/**
	 * Sets the node name.
	 *
	 * @param nodeName
	 *            the new node name
	 */
	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	/**
	 * Sets the call id.
	 *
	 * @param callID
	 *            the new call id
	 */
	public void setCallID(String callID) {
		CallID = callID;
	}

	/**
	 * Sets the number.
	 *
	 * @param number
	 *            the new number
	 */
	public void setNumber(Integer number) {
		Number = number;
	}

	/**
	 * Sets the open date.
	 *
	 * @param openDate
	 *            the new open date
	 */
	public void setOpenDate(Date openDate) {
		OpenDate = openDate;
	}

	/**
	 * Sets the early start.
	 *
	 * @param earlyStart
	 *            the new early start
	 */
	public void setEarlyStart(Date earlyStart) {
		EarlyStart = earlyStart;
	}

	/**
	 * Sets the due date.
	 *
	 * @param dueDate
	 *            the new due date
	 */
	public void setDueDate(Date dueDate) {
		DueDate = dueDate;
	}

	/**
	 * Sets the late start.
	 *
	 * @param lateStart
	 *            the new late start
	 */
	public void setLateStart(Date lateStart) {
		LateStart = lateStart;
	}

	/**
	 * Sets the area.
	 *
	 * @param area
	 *            the new area
	 */
	public void setArea(String area) {
		Area = area;
	}

	/**
	 * Sets the region.
	 *
	 * @param region
	 *            the new region
	 */
	public void setRegion(String region) {
		Region = region;
	}

	/**
	 * Sets the district.
	 *
	 * @param district
	 *            the new district
	 */
	public void setDistrict(String district) {
		District = district;
	}

	/**
	 * Sets the priority.
	 *
	 * @param priority
	 *            the new priority
	 */
	public void setPriority(Integer priority) {
		Priority = priority;
	}

	/**
	 * Sets the task type category.
	 *
	 * @param taskTypeCategory
	 *            the new task type category
	 */
	public void setTaskTypeCategory(String taskTypeCategory) {
		TaskTypeCategory = taskTypeCategory;
	}

	/**
	 * Sets the task type.
	 *
	 * @param taskType
	 *            the new task type
	 */
	public void setTaskType(String taskType) {
		TaskType = taskType;
	}

	/**
	 * Sets the duration.
	 *
	 * @param duration
	 *            the new duration
	 */
	public void setDuration(Integer duration) {
		Duration = duration;
	}

	/**
	 * Sets the number of required engineers.
	 *
	 * @param numberOfRequiredEngineers
	 *            the new number of required engineers
	 */
	public void setNumberOfRequiredEngineers(Integer numberOfRequiredEngineers) {
		NumberOfRequiredEngineers = numberOfRequiredEngineers;
	}

	/**
	 * Sets the MC billing account info.
	 *
	 * @param mCBillingAccountInfo
	 *            the new MC billing account info
	 */
	public void setMCBillingAccountInfo(String mCBillingAccountInfo) {
		MCBillingAccountInfo = mCBillingAccountInfo;
	}

	/**
	 * Sets the city.
	 *
	 * @param city
	 *            the new city
	 */
	public void setCity(String city) {
		City = city;
	}

	/**
	 * Sets the country id.
	 *
	 * @param countryID
	 *            the new country id
	 */
	public void setCountryID(String countryID) {
		CountryID = countryID;
	}

	/**
	 * Sets the profile.
	 *
	 * @param profile
	 *            the new profile
	 */
	public void setProfile(String profile) {
		Profile = profile;
	}

	/**
	 * Sets the period start.
	 *
	 * @param periodStart
	 *            the new period start
	 */
	public void setPeriodStart(Date periodStart) {
		PeriodStart = periodStart;
	}

	/**
	 * Sets the period finish.
	 *
	 * @param periodFinish
	 *            the new period finish
	 */
	public void setPeriodFinish(Date periodFinish) {
		PeriodFinish = periodFinish;
	}

	/**
	 * Sets the exclude current appointment.
	 *
	 * @param excludeCurrentAppointment
	 *            the new exclude current appointment
	 */
	public void setExcludeCurrentAppointment(boolean excludeCurrentAppointment) {
		ExcludeCurrentAppointment = excludeCurrentAppointment;
	}

	/**
	 * Gets the time zone.
	 *
	 * @return the time zone
	 */
	public String getTimeZone() {
		return timeZone;
	}

	/**
	 * Sets the time zone.
	 *
	 * @param timeZone
	 *            the new time zone
	 */
	public void setTimeZone(String timeZone) {
		this.timeZone = timeZone;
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

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "RequestGetAvailabilityAppointmentDTO [nodeName=" + nodeName
				+ ", CallID=" + CallID + ", Number=" + Number + ", OpenDate="
				+ OpenDate + ", EarlyStart=" + EarlyStart + ", DueDate="
				+ DueDate + ", LateStart=" + LateStart + ", Area=" + Area
				+ ", Region=" + Region + ", District=" + District
				+ ", Priority=" + Priority + ", TaskTypeCategory="
				+ TaskTypeCategory + ", TaskType=" + TaskType + ", Duration="
				+ Duration + ", NumberOfRequiredEngineers="
				+ NumberOfRequiredEngineers + ", MCBillingAccountInfo="
				+ MCBillingAccountInfo + ", City=" + City + ", CountryID="
				+ CountryID + ", Profile=" + Profile + ", PeriodStart="
				+ PeriodStart + ", PeriodFinish=" + PeriodFinish
				+ ", ExcludeCurrentAppointment=" + ExcludeCurrentAppointment
				+ ", timeZone=" + timeZone + "]";
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */

	

	
}
