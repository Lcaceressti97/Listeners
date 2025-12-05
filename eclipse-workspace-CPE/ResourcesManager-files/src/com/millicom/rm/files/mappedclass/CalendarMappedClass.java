package com.millicom.rm.files.mappedclass;

import java.io.Serializable;

import com.millicom.rm.files.MappedFileClassBase;


public class CalendarMappedClass extends MappedFileClassBase implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * 
	 */
	private String baseCalendar;

	/**
	 * 
	 */
	private String loginName;

	/**
	 * 
	 */
	private String name;

	/**
	 * 
	 */
	private Boolean base;

	/**
	 * 
	 */
	private String timeZone;
	
	/**
	 * 
	 */
	private Boolean useCalendarTimeZone;

	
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
	public Boolean getBase() {
		return base;
	}

	/**
	 * @param base
	 */
	public void setBase(Boolean base) {
		this.base = base;
	}

	/**
	 * @return
	 */
	public String getTimeZone() {
		return timeZone;
	}

	/**
	 * @param timeZone
	 */
	public void setTimeZone(String timeZone) {
		this.timeZone = timeZone;
	}

	/**
	 * @return
	 */
	public String getBaseCalendar() {
		return baseCalendar;
	}

	/**
	 * @param baseCalendar
	 */
	public void setBaseCalendar(String baseCalendar) {
		this.baseCalendar = baseCalendar;
	}

	/**
	 * @return
	 */
	public Boolean getUseCalendarTimeZone() {
		return useCalendarTimeZone;
	}

	/**
	 * @param useCalendarTimeZone
	 */
	public void setUseCalendarTimeZone(Boolean useCalendarTimeZone) {
		this.useCalendarTimeZone = useCalendarTimeZone;
	}

}