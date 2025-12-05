package com.millicom.rm.api.dto;

import java.io.Serializable;

/**
 * 
 * @author stefanini
 *
 */
public class CalendarIntervalDTO implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The day
	 */
	private String day;
	
	/**
	 * The startHour
	 */
	private String startHour;
	
	/**
	 * The finishHour
	 */
	private String finishHour;
	
	/**
	 * The type
	 */
	private String type;

	/**
	 * @return the day
	 */
	public String getDay() {
		return day;
	}

	/**
	 * @param day the day to set
	 */
	public void setDay(String day) {
		this.day = day;
	}

	/**
	 * @return the startHour
	 */
	public String getStartHour() {
		return startHour;
	}

	/**
	 * @param startHour the startHour to set
	 */
	public void setStartHour(String startHour) {
		this.startHour = startHour;
	}

	/**
	 * @return the finishHour
	 */
	public String getFinishHour() {
		return finishHour;
	}

	/**
	 * @param finishHour the finishHour to set
	 */
	public void setFinishHour(String finishHour) {
		this.finishHour = finishHour;
	}

	/**
	 * @return the type
	 */
	public String getType() {
		return type;
	}

	/**
	 * @param type the type to set
	 */
	public void setType(String type) {
		this.type = type;
	}
}
