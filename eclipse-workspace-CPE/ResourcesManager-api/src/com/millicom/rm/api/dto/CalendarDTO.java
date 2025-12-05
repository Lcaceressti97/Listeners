package com.millicom.rm.api.dto;

import java.io.Serializable;
import java.util.List;

/**
 * 
 * @author stefanini
 *
 */
public class CalendarDTO implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The  name
	 */
	private String name;
	
	/**
	 * The baseCalendarName
	 */
	private String baseCalendarName;
	
	/**
	 * The loginName
	 */
	private String loginName;
	
	/**
	 * The baseCalendar
	 */
	private String baseCalendar;
	
	/**
	 * The useCalendarTimeZone
	 */
	private String useCalendarTimeZone;
	
	/**
	 * The key
	 */
	private String key;
	
	/**
	 * 
	 */
	private List<CalendarIntervalDTO> intervals;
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
	 * @return the baseCalendarName
	 */
	public String getBaseCalendarName() {
		return baseCalendarName;
	}

	/**
	 * @param baseCalendarName the baseCalendarName to set
	 */
	public void setBaseCalendarName(String baseCalendarName) {
		this.baseCalendarName = baseCalendarName;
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
	 * @return the baseCalendar
	 */
	public String getBaseCalendar() {
		return baseCalendar;
	}

	/**
	 * @param baseCalendar the baseCalendar to set
	 */
	public void setBaseCalendar(String baseCalendar) {
		this.baseCalendar = baseCalendar;
	}

	/**
	 * @return the useCalendarTimeZone
	 */
	public String getUseCalendarTimeZone() {
		return useCalendarTimeZone;
	}

	/**
	 * @param useCalendarTimeZone the useCalendarTimeZone to set
	 */
	public void setUseCalendarTimeZone(String useCalendarTimeZone) {
		this.useCalendarTimeZone = useCalendarTimeZone;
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
	 * @return the intervals
	 */
	public List<CalendarIntervalDTO> getIntervals() {
		return intervals;
	}

	/**
	 * @param intervals the intervals to set
	 */
	public void setIntervals(List<CalendarIntervalDTO> intervals) {
		this.intervals = intervals;
	}	
}
