/*
 * Classname: ReportMaterialsDTO.java
 * @version 15/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.entity.dto;

import java.io.Serializable;
import java.util.Date;

import com.millicom.rm.entity.business.WarehouseMaterial;

/**
 * The Class ReportMaterialsDTO.
 */
public class ReportMaterialsDTO implements Serializable{
	
	
	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * The warehouse material.
	 */
	private WarehouseMaterial warehouseMaterial;
	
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
	private Date assigmentDateStart;
	
	/**
	 * The assigment date finish.
	 */
	private Date assigmentDateFinish;
	

	/**
	 * Gets the warehouseMaterial.
	 *
	 * @return the warehouseMaterial
	 */
	public WarehouseMaterial getWarehouseMaterial() {
		return warehouseMaterial;
	}


	/**
	 * Sets the warehouseMaterial.
	 *
	 * @param warehouseMaterial
	 *            the new warehouseMaterial
	 */
	public void setWarehouseMaterial(WarehouseMaterial warehouseMaterial) {
		this.warehouseMaterial = warehouseMaterial;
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
	public Date getAssigmentDateStart() {
		return assigmentDateStart;
	}


	/**
	 * Sets the assigment date start.
	 *
	 * @param assigmentDateStart
	 *            the new assigment date start
	 */
	public void setAssigmentDateStart(Date assigmentDateStart) {
		this.assigmentDateStart = assigmentDateStart;
	}


	/**
	 * Gets the assigment date finish.
	 *
	 * @return the assigment date finish
	 */
	public Date getAssigmentDateFinish() {
		return assigmentDateFinish;
	}


	/**
	 * Sets the assigment date finish.
	 *
	 * @param assigmentDateFinish
	 *            the new assigment date finish
	 */
	public void setAssigmentDateFinish(Date assigmentDateFinish) {
		this.assigmentDateFinish = assigmentDateFinish;
	}
}