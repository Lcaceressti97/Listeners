/*
 * Classname: ISyncMaterialType.java
 * @version 9/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.interfaces.sync;

import java.util.List;
import java.util.Map;

import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.entity.business.Material;

/**
 * The Interface ISyncMaterialType.
 */
public interface ISyncMaterialType {

	/**
	 * Creates the.
	 *
	 * @param materialType
	 *            the material type
	 * @throws SynchronizationException
	 *             the synchronization exception
	 */
	public void create(Material materialType) throws SynchronizationException;
	
	/**
	 * Delete.
	 *
	 * @param materialTypeList
	 *            the material type list
	 * @throws SynchronizationException
	 *             the synchronization exception
	 */
	public void delete(List<Material> materialTypeList) throws SynchronizationException;
	
	/**
	 * Update.
	 *
	 * @param materialTypeList
	 *            the material type list
	 * @throws SynchronizationException
	 *             the synchronization exception
	 */
	public void update(List<Material> materialTypeList) throws SynchronizationException;
	
	/**
	 * Gets the data.
	 *
	 * @return the data
	 * @throws SynchronizationException
	 *             the synchronization exception
	 */
	public Map<String, Long> getData() throws SynchronizationException;
	
}
