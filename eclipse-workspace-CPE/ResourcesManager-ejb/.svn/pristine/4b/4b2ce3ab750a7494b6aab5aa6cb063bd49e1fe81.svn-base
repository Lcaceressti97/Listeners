/*
 * Classname: ManagerSystemParameterBean
 * @version 3.4.1 20/12/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.ejb.manager.security;

import java.util.HashMap;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.commons.lang.BooleanUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.interfaces.manager.security.IManagerSystemParameterRemote;

/**
 * The Class ManagerSystemParameterBean.
 */
@Stateless(mappedName = "managerSystemParameterBean")
public class ManagerSystemParameterBean extends ManagerPersistence<SystemParameter> implements
		IManagerSystemParameterRemote {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerSystemParameterBean.class);

	/**
	 * The em.
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;


	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.api.persistence.ManagerPersistence#getEntityManager()
	 */

	protected EntityManager getEntityManager() {
		return em;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerSystemParameterRemote#getSystemParameterBooleanValue(com.millicom.rm.api.util.EnumSystemParameterName)
	 */

	public Boolean getSystemParameterBooleanValue(EnumSystemParameterName name, Boolean defaultValue) {
		try {
			return getSystemParameterBooleanValue(name);
		} catch (BasePersistenceException e) {
			logger.warn("Error...", e);
			return defaultValue;
		}
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerSystemParameterRemote#getSystemParameterBooleanValue(com.millicom.rm.api.util.EnumSystemParameterName)
	 */
	public Boolean getSystemParameterBooleanValue(EnumSystemParameterName name)
			throws BasePersistenceException {
		SystemParameter sys = getSystemParameter(name);
		return BooleanUtils.toBoolean(sys.getValue());
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerSystemParameterRemote#getSystemParameterStringValue(com.millicom.rm.api.util.EnumSystemParameterName, java.lang.String)
	 */

	public String getSystemParameterStringValue(EnumSystemParameterName name, String defaultValue) {
		try {
			final String value = getSystemParameterStringValue(name);
			return StringUtils.defaultIfEmpty(value, defaultValue);
		} catch (BasePersistenceException e) {
			logger.warn("Error...", e);
			return defaultValue;
		}
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerSystemParameterRemote#getSystemParameterStringValue(com.millicom.rm.api.util.EnumSystemParameterName)
	 */
	public String getSystemParameterStringValue(EnumSystemParameterName name) throws BasePersistenceException {
		SystemParameter sys = getSystemParameter(name);
		return sys.getValue();
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerSystemParameterRemote#getSystemParameterLongValue(com.millicom.rm.api.util.EnumSystemParameterName, java.lang.Long)
	 */

	public Long getSystemParameterLongValue(EnumSystemParameterName name, Long defaultValue) {
		try {
			String value = getSystemParameterStringValue(name);
			return NumberUtils.toLong(value, defaultValue);
		} catch (BasePersistenceException e) {
			logger.warn("Error...", e);
			return defaultValue;
		}
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerSystemParameterRemote#getSystemParameter(com.millicom.rm.api.util.EnumSystemParameterName)
	 */

	public SystemParameter getSystemParameter(EnumSystemParameterName name) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();
		query.append("SELECT parameter ");
		query.append("FROM SystemParameter parameter ");
		query.append("WHERE parameter.name = :NAME ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", name.toString());
		
		
		try {
			final SystemParameter sys = getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
			if(sys == null){
				throw new BasePersistenceException("The system parameter "+name.toString()+" not exists, please configure in admin system parameter");
			}
			
			return sys;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the system paramater getSystemParameterByName(" + name + ")", ex);
			throw ex;
		}
	}
	 

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.security.managers.IManagerSystemParameterRemote
	 * #getSystemParameters()
	 */

	@Deprecated
	public SystemParameter getSystemParameterByName(String name) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();
		query.append("SELECT parameter ");
		query.append("FROM SystemParameter parameter ");
		query.append("WHERE parameter.name = :NAME ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", name);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the system paramater getSystemParameterByName(" + name + ")", ex);
			throw ex;
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.security.managers.IManagerSystemParameterRemote
	 * #
	 * existSystemParameterItem(com.millicom.rm.entity.security.SystemParameter,
	 * java.lang.String, java.lang.String)
	 */

	public Boolean existSystemParameterItem(SystemParameter systemParameter, String item, String itemValue)
			throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT sp ");
		query.append("FROM SystemParameter sp ");
		query.append("WHERE sp.");
		query.append(item);
		query.append("= :SYSTEM_PARAMETER_ITEM ");
		query.append("AND sp.status = :STATUS ");

		if (systemParameter.getId() != null) {
			query.append("AND sp.id <> :SYSTEM_PARAMETER_ID ");
		}

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("SYSTEM_PARAMETER_ITEM", itemValue);
		params.put("STATUS", EnumStatus.ACTIVE);

		if (systemParameter.getId() != null) {
			params.put("SYSTEM_PARAMETER_ID", systemParameter.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the systemParameter existSystemParameterItem(" + systemParameter + ")", ex);
			throw ex;
		}
	}

}
