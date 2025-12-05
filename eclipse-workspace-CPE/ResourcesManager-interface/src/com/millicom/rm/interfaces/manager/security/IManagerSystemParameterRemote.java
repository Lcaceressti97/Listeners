/*
 * Classname: IManagerSystemParameterRemote
 * @version 3.4.1 20/12/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.interfaces.manager.security;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * The Interface IManagerSystemParameterRemote.
 */
@Remote
public interface IManagerSystemParameterRemote extends IManagerPersistence<SystemParameter> {

	/**
	 * Gets the system parameter by name.
	 *
	 * @param name
	 *            the name
	 * @return the system parameter by name
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	@Deprecated
	public SystemParameter getSystemParameterByName(String name) throws BasePersistenceException;

	/**
	 * Exist system parameter item.
	 *
	 * @param systemParameter
	 *            the system parameter
	 * @param item
	 *            the item
	 * @param itemValue
	 *            the item value
	 * @return the boolean
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public Boolean existSystemParameterItem(SystemParameter systemParameter, String item, String itemValue)
			throws BasePersistenceException;

	/**
	 * Gets the system parameter.
	 *
	 * @param name
	 *            the name
	 * @return the system parameter
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public SystemParameter getSystemParameter(EnumSystemParameterName name) throws BasePersistenceException;

	/**
	 * Gets the system parameter long value.
	 *
	 * @param name
	 *            the name
	 * @param defaultValue
	 *            the default value
	 * @return the system parameter long value
	 */
	public  Long getSystemParameterLongValue(EnumSystemParameterName name, Long defaultValue);

	/**
	 * Gets the system parameter string value.
	 *
	 * @param name
	 *            the name
	 * @param defaultValue
	 *            the default value
	 * @return the system parameter string value
	 */
	public String getSystemParameterStringValue(EnumSystemParameterName name, String defaultValue);

	/**
	 * Gets the system parameter boolean value.
	 *
	 * @param name
	 *            the name
	 * @param defaultValue
	 *            the default value
	 * @return the system parameter boolean value
	 */
	public Boolean getSystemParameterBooleanValue(EnumSystemParameterName name, Boolean defaultValue);
	
	/**
	 * Gets the system parameter string value.
	 *
	 * @param name
	 *            the name
	 * @return the system parameter string value
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public String getSystemParameterStringValue(EnumSystemParameterName name) throws BasePersistenceException;
}
