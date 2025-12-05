/*
 * Classname: IManagerMaterialRemote.java
 * @version 27/02/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.Material;
import com.millicom.rm.interfaces.manager.IManagerPersistence;


/**
 * The Interface IManagerMaterialRemote.
 */
@Remote
public interface IManagerMaterialRemote extends IManagerPersistence<Material> {
	
	/**
	 * Exist name.
	 *
	 * @param material
	 *            the material
	 * @return the boolean
	 */
	public Boolean existName(Material  material);
	
	/**
	 * Exist code.
	 *
	 * @param material
	 *            the material
	 * @return the boolean
	 */
	public Boolean existCode(Material  material);
	
	/**
	 * Sincronize update.
	 *
	 * @param entities
	 *            the entities
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public void sincronizeUpdate(List<Material> entities)
			throws BasePersistenceException;

	/**
	 * Update old material type.
	 *
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public void updateOldMaterialType() throws BasePersistenceException;

}
