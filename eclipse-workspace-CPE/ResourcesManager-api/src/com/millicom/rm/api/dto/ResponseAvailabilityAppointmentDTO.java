package com.millicom.rm.api.dto;

import java.io.Serializable;
import java.util.Date;

public class ResponseAvailabilityAppointmentDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * The Start
	 */
	private Date Start;
	
	/**
	 * The Finish
	 */
	private Date Finish;
	
	/**
	 * The Grade
	 */
	private Integer Grade;

	/**
	 * @return the start
	 */
	public Date getStart() {
		return Start;
	}

	/**
	 * @param start the start to set
	 */
	public void setStart(Date start) {
		Start = start;
	}

	/**
	 * @return the finish
	 */
	public Date getFinish() {
		return Finish;
	}

	/**
	 * @param finish the finish to set
	 */
	public void setFinish(Date finish) {
		Finish = finish;
	}

	/**
	 * @return the grade
	 */
	public Integer getGrade() {
		return Grade;
	}

	/**
	 * @param grade the grade to set
	 */
	public void setGrade(Integer grade) {
		Grade = grade;
	}

	/**
	 * @return the serialversionuid
	 */
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	

}
