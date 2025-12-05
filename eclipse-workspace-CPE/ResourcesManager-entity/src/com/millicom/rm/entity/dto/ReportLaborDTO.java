/*
 * Classname: ReportLaborDTO.java
 * @version Mar 21, 2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.entity.dto;

import java.io.Serializable;
import java.util.Date;

import com.millicom.rm.entity.business.Labor;

/**
 * The Class ReportLaborDTO.
 */
public class ReportLaborDTO implements Serializable {
	
	
	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * The warehouse material.
	 */
	private Labor labor;
	
	/**
	 * The open date start.
	 */
	private Date openDateStart;
	
	/**
	 * The open date end.
	 */
	private Date openDateEnd;
	
	/**
	 * The closing date start.
	 */
	private Date closingDateStart;
	
	/**
	 * The closing date finish.
	 */
	private Date closingDateFinish;
	
	/**
	 * The assigment date start.
	 */
	private Date creationLaborDateStart;
	
	/**
	 * The assigment date finish.
	 */
	private Date creationLaborDateFinish;
	

	/**
	 * Gets the warehouseMaterial.
	 *
	 * @return the warehouseMaterial
	 */
	public Labor getLabor() {
		return labor;
	}


	/**
	 * Sets the warehouseMaterial.
	 *
	 * @param warehouseMaterial
	 *            the new warehouseMaterial
	 */
	public void setLabor(Labor labor) {
		this.labor = labor;
	}


	/**
	 * Gets the open date start.
	 *
	 * @return the open date start
	 */
	public Date getOpenDateStart() {
		return openDateStart;
	}


	/**
	 * Sets the open date start.
	 *
	 * @param openDateStart
	 *            the new open date start
	 */
	public void setOpenDateStart(Date openDateStart) {
		this.openDateStart = openDateStart;
	}


	/**
	 * Gets the closing date finish.
	 *
	 * @return the closing date finish
	 */
	public Date getClosingDateFinish() {
		return closingDateFinish;
	}


	/**
	 * Sets the closing date finish.
	 *
	 * @param closingDateFinish
	 *            the new closing date finish
	 */
	public void setClosingDateFinish(Date closingDateFinish) {
		this.closingDateFinish = closingDateFinish;
	}


	/**
	 * Gets the open date end.
	 *
	 * @return the open date end
	 */
	public Date getOpenDateEnd() {
		return openDateEnd;
	}


	/**
	 * Sets the open date end.
	 *
	 * @param openDateEnd
	 *            the new open date end
	 */
	public void setOpenDateEnd(Date openDateEnd) {
		this.openDateEnd = openDateEnd;
	}


	/**
	 * Gets the closing date start.
	 *
	 * @return the closing date start
	 */
	public Date getClosingDateStart() {
		return closingDateStart;
	}


	/**
	 * Sets the closing date start.
	 *
	 * @param closingDateStart
	 *            the new closing date start
	 */
	public void setClosingDateStart(Date closingDateStart) {
		this.closingDateStart = closingDateStart;
	}


	/**
	 * Gets the assigment date start.
	 *
	 * @return the assigment date start
	 */
	public Date getCreationLaborDateStart() {
		return creationLaborDateStart;
	}


	/**
	 * Gets the assigment date finish.
	 *
	 * @return the assigment date finish
	 */
	public Date getCreationLaborDateFinish() {
		return creationLaborDateFinish;
	}


	/**
	 * Sets the assigment date start.
	 *
	 * @param creationLaborDateStart
	 *            the new assigment date start
	 */
	public void setCreationLaborDateStart(Date creationLaborDateStart) {
		this.creationLaborDateStart = creationLaborDateStart;
	}


	/**
	 * Sets the assigment date finish.
	 *
	 * @param creationLaborDateFinish
	 *            the new assigment date finish
	 */
	public void setCreationLaborDateFinish(Date creationLaborDateFinish) {
		this.creationLaborDateFinish = creationLaborDateFinish;
	}

	
	
}
