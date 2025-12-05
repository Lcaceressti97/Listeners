/*
 * Classname: ManagerReportPersistence.java
 * @version Mar 21, 2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.ejb.manager;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;
import org.apache.poi.ss.formula.eval.NotImplementedException;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;

/**
 * 
 * 
 * @author jhernandezo
 *
 * @param <T>
 */
public abstract class ManagerReportPersistence<T extends EntityBase> 
	extends ManagerPersistence<T> implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The Constant MINUS_YEARS.
	 */
	private static final int MINUS_YEARS = -100;

	/**
	 * The Constant ADD_YEARS.
	 */
	private static final int ADD_YEARS = 100;

	/**
	 * The Constant WILDCARD_LIKE_SQL.
	 */
	private static final String WILDCARD_LIKE_SQL = "%";

	/**
	 * The Constant WILDCARD_SEARCH_STRING.
	 */
	private static final String WILDCARD_SEARCH_STRING = "*";

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerViewMaterialTaskRemote#getDataForAsyncReport(java.util.List, java.util.Map)
	 */
	public List<T> getDataForAsyncReport(List<String> restrictions, Map<String, Object> params){
		return super.getDataPage(params, restrictions, null, null, null, Boolean.TRUE).getResultList();
	}

	/**
	 * Default if null max date.
	 *
	 * @param date
	 *            the date
	 * @param defaultDate
	 *            the default date
	 * @return the date
	 */
	protected Date defaultIfNullMaxDate(Date date, Date defaultDate) {
		return date == null ? DateUtils.addYears(defaultDate, ADD_YEARS) : date;
	}

	/**
	 * Default if null min date.
	 *
	 * @param date
	 *            the date
	 * @param defaultDate
	 *            the default date
	 * @return the date
	 */
	protected Date defaultIfNullMinDate(Date date, Date defaultDate) {
		return date == null ? DateUtils.addYears(defaultDate, MINUS_YEARS)
				: date;
	}

	/**
	 * Normalize string for search.
	 *
	 * @param searchOtNumber
	 *            the search ot number
	 * @return the string
	 */
	protected String normalizeStringForSearch(String searchOtNumber) {
		return StringUtils.replace(searchOtNumber, WILDCARD_SEARCH_STRING,
				WILDCARD_LIKE_SQL);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#persist(com.millicom.rm
	 * .api.entity.EntityBase)
	 */
	@Override
	public T persist(T entity)
			throws BasePersistenceException {
		throw new NotImplementedException(getErrorMessage(entity));
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#persist(com.millicom.rm
	 * .api.entity.EntityBase, java.lang.Boolean)
	 */
	@Override
	public T persist(T entity, Boolean autoFlush)
			throws BasePersistenceException {
		throw new NotImplementedException(getErrorMessage(entity));
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#persist(java.util.List)
	 */
	@Override
	public List<T> persist(List<T> entities)
			throws BasePersistenceException {
		throw new NotImplementedException(getErrorMessage(entities));
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#update(com.millicom.rm
	 * .api.entity.EntityBase)
	 */
	@Override
	public T update(T entity)
			throws BasePersistenceException {
		throw new NotImplementedException(getErrorMessage(entity));
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#update(com.millicom.rm
	 * .api.entity.EntityBase, java.lang.Boolean, java.lang.Boolean)
	 */
	@Override
	public T update(T entity, Boolean autoFlush,
			Boolean updateInactives) throws BasePersistenceException {
		throw new NotImplementedException(getErrorMessage(entity));
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#update(java.util.List)
	 */
	@Override
	public List<T> update(List<T> entities)
			throws BasePersistenceException {
		throw new NotImplementedException(getErrorMessage(entities));
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#delete(com.millicom.rm
	 * .api.entity.EntityBase)
	 */
	@Override
	public void delete(T entity) throws BasePersistenceException {
		throw new NotImplementedException(getErrorMessage(entity));
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#delete(com.millicom.rm
	 * .api.entity.EntityBase, java.lang.Boolean)
	 */
	@Override
	public void delete(T entity, Boolean autoFlush)
			throws BasePersistenceException {
		throw new NotImplementedException(getErrorMessage(entity));
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#delete(java.util.List)
	 */
	@Override
	public void delete(List<T> entities)
			throws BasePersistenceException {
		throw new NotImplementedException(getErrorMessage(entities));
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#markAsDisabled(com.millicom
	 * .rm.api.entity.EntityBase)
	 */
	@Override
	public T markAsDisabled(T entity)
			throws BasePersistenceException, EntityWithRelationshipException {
		throw new NotImplementedException(getErrorMessage(entity));
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#markAsDisabled(com.millicom
	 * .rm.api.entity.EntityBase, java.lang.Boolean)
	 */
	@Override
	public T markAsDisabled(T entity,
			Boolean autoflush) throws BasePersistenceException,
			EntityWithRelationshipException {
		throw new NotImplementedException(getErrorMessage(entity));
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#markAsDisabled(java.util
	 * .List)
	 */
	@Override
	public List<T> markAsDisabled(List<T> entities)
			throws BasePersistenceException, EntityWithRelationshipException {
		throw new NotImplementedException(getErrorMessage(entities));
	}
	
	/**
	 * @param entity
	 * @return
	 */
	private String getErrorMessage(T entity){
		return "The entity " + entity + " not support changes.";
	}
	
	
	/**
	 * @param entites
	 * @return
	 */
	private String getErrorMessage(List<T> entities){
		return "The entity " + entities + " not support changes.";
	}
	
}
