/*
 * Classname: IManagerPersistence
 * @version 3.4.1 8/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.interfaces.manager;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import javax.persistence.LockModeType;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.web.DataQueryPage;
import com.millicom.rm.api.web.DataSortField;

/**
 * The Interface IManagerPersistence.
 *
 * @param <T>
 *            the generic type
 */
public interface IManagerPersistence<T extends EntityBase> {

	/**
	 * Persist.
	 *
	 * @param entity
	 *            the entity
	 * @return the t
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public T persist(T entity) throws BasePersistenceException;

	/**
	 * Persist.
	 *
	 * @param entity
	 *            the entity
	 * @param autoFlush
	 *            the auto flush
	 * @return the t
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public T persist(T entity, Boolean autoFlush) throws BasePersistenceException;

	/**
	 * Persist.
	 *
	 * @param entities
	 *            the entities
	 * @return the list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public List<T> persist(List<T> entities) throws BasePersistenceException;

	/**
	 * Update.
	 *
	 * @param entity
	 *            the entity
	 * @return the t
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public T update(T entity) throws BasePersistenceException;

	/**
	 * Update.
	 *
	 * @param entity
	 *            the entity
	 * @param autoFlush
	 *            the auto flush
	 * @param updateInactives
	 *            the update inactives
	 * @return the t
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public T update(T entity, Boolean autoFlush, Boolean updateInactives) throws BasePersistenceException;

	/**
	 * Update.
	 *
	 * @param entities
	 *            the entities
	 * @return the list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public List<T> update(List<T> entities) throws BasePersistenceException;

	/**
	 * Locked.
	 *
	 * @param entity
	 *            the entity
	 * @param lock
	 *            the lock
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public void locked(T entity, LockModeType lock) throws BasePersistenceException;

	/**
	 * Delete.
	 *
	 * @param entity
	 *            the entity
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public void delete(T entity) throws BasePersistenceException;

	/**
	 * Delete.
	 *
	 * @param entity
	 *            the entity
	 * @param autoFlush
	 *            the auto flush
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public void delete(T entity, Boolean autoFlush) throws BasePersistenceException;

	/**
	 * Delete.
	 *
	 * @param entities
	 *            the entities
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public void delete(List<T> entities) throws BasePersistenceException;

	/**
	 * Mark as disabled.
	 *
	 * @param entity
	 *            the entity
	 * @return the t
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 * @throws EntityWithRelationshipException
	 *             the entity with relationship exception
	 */
	public T markAsDisabled(T entity) throws BasePersistenceException, EntityWithRelationshipException;

	/**
	 * Mark as disabled.
	 *
	 * @param entity
	 *            the entity
	 * @param autoflush
	 *            the autoflush
	 * @return the t
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 * @throws EntityWithRelationshipException
	 *             the entity with relationship exception
	 */
	public T markAsDisabled(T entity, Boolean autoflush) throws BasePersistenceException,
			EntityWithRelationshipException;

	/**
	 * Mark as disabled.
	 *
	 * @param entities
	 *            the entities
	 * @return the list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 * @throws EntityWithRelationshipException
	 *             the entity with relationship exception
	 */
	public List<T> markAsDisabled(List<T> entities) throws BasePersistenceException,
			EntityWithRelationshipException;

	/**
	 * Have active entities associations.
	 *
	 * @param entity
	 *            the entity
	 * @return the boolean
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public Boolean haveActiveEntitiesAssociations(T entity) throws BasePersistenceException;

	/**
	 * Find by id.
	 *
	 * @param id
	 *            the id
	 * @return the t
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */

	public T findById(Serializable id) throws BasePersistenceException;

	/**
	 * Gets the list.
	 *
	 * @param queryType
	 *            the query type
	 * @param query
	 *            the query
	 * @param queryParameters
	 *            the query parameters
	 * @return the list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public List<T> getList(EnumQueryType queryType, String query, Map<String, Object> queryParameters)
			throws BasePersistenceException;

	/**
	 * Gets the list.
	 *
	 * @param queryType
	 *            the query type
	 * @param query
	 *            the query
	 * @param queryParameters
	 *            the query parameters
	 * @param cl
	 *            the cl
	 * @return the list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public List<T> getList(EnumQueryType queryType, String query, Map<String, Object> queryParameters,
			Class<?> cl) throws BasePersistenceException;

	/**
	 * Gets the list.
	 *
	 * @param queryType
	 *            the query type
	 * @param query
	 *            the query
	 * @param queryParameters
	 *            the query parameters
	 * @param amountRegistersToGet
	 *            the amount registers to get
	 * @param cl
	 *            the cl
	 * @return the list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */

	public List<T> getList(EnumQueryType queryType, String query, Map<String, Object> queryParameters,
			Integer amountRegistersToGet, Class<?> cl) throws BasePersistenceException;

	/**
	 * Gets the ordered list.
	 *
	 * @param queryType
	 *            the query type
	 * @param query
	 *            the query
	 * @param queryParameters
	 *            the query parameters
	 * @param amountRegistersToGet
	 *            the amount registers to get
	 * @param cl
	 *            the cl
	 * @param order
	 *            the order
	 * @return the ordered list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */

	public List<T> getOrderedList(EnumQueryType queryType, String query, Map<String, Object> queryParameters,
			Integer amountRegistersToGet, Class<?> cl, String order) throws BasePersistenceException;

	/**
	 * Gets the list.
	 *
	 * @param queryType
	 *            the query type
	 * @param jPQLQuery
	 *            the j pql query
	 * @return the list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public List<T> getList(EnumQueryType queryType, String jPQLQuery) throws BasePersistenceException;

	/**
	 * Gets the list.
	 *
	 * @param queryType
	 *            the query type
	 * @param jPQLQuery
	 *            the j pql query
	 * @param amountRegistersToGet
	 *            the amount registers to get
	 * @return the list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public List<T> getList(EnumQueryType queryType, String jPQLQuery, Integer amountRegistersToGet)
			throws BasePersistenceException;

	/**
	 * Gets the complete list.
	 *
	 * @return the complete list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public List<T> getCompleteList() throws BasePersistenceException;

	/**
	 * Gets the active complete list.
	 *
	 * @return the active complete list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public List<T> getActiveCompleteList() throws BasePersistenceException;

	/**
	 * Gets the ordered active complete list.
	 *
	 * @param field
	 *            the field
	 * @return the ordered active complete list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public List<T> getOrderedActiveCompleteList(String field) throws BasePersistenceException;

	/**
	 * Gets the element.
	 *
	 * @param queryType
	 *            the query type
	 * @param query
	 *            the query
	 * @param queryParameters
	 *            the query parameters
	 * @return the element
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public T getElement(EnumQueryType queryType, String query, Map<String, Object> queryParameters)
			throws BasePersistenceException;

	/**
	 * Gets the element.
	 *
	 * @param queryType
	 *            the query type
	 * @param jPQLQuery
	 *            the j pql query
	 * @return the element
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public T getElement(EnumQueryType queryType, String jPQLQuery) throws BasePersistenceException;

	/**
	 * Execute massive query.
	 *
	 * @param queryType
	 *            the query type
	 * @param query
	 *            the query
	 * @param queryParameters
	 *            the query parameters
	 * @return the integer
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public Integer executeMassiveQuery(EnumQueryType queryType, String query,
			Map<String, Object> queryParameters) throws BasePersistenceException;

	/**
	 * Count registers.
	 *
	 * @param queryType
	 *            the query type
	 * @param query
	 *            the query
	 * @param queryParameters
	 *            the query parameters
	 * @return the long
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public Long countRegisters(EnumQueryType queryType, String query, Map<String, Object> queryParameters)
			throws BasePersistenceException;

	/**
	 * Result list.
	 *
	 * @param queryType
	 *            the query type
	 * @param query
	 *            the query
	 * @param queryParameters
	 *            the query parameters
	 * @return the list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public List<Object[]> resultList(EnumQueryType queryType, String query,
			Map<String, Object> queryParameters) throws BasePersistenceException;

	/**
	 * Result list.
	 *
	 * @param queryType
	 *            the query type
	 * @param query
	 *            the query
	 * @param queryParameters
	 *            the query parameters
	 * @param amountRegistersToGet
	 *            the amount registers to get
	 * @return the list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public List<Object[]> resultList(EnumQueryType queryType, String query,
			Map<String, Object> queryParameters, Integer amountRegistersToGet)
			throws BasePersistenceException;

	/**
	 * Result list.
	 *
	 * @param queryType
	 *            the query type
	 * @param query
	 *            the query
	 * @return the list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public List<Object[]> resultList(EnumQueryType queryType, String query) throws BasePersistenceException;

	/**
	 * Result list.
	 *
	 * @param queryType
	 *            the query type
	 * @param query
	 *            the query
	 * @param amountRegistersToGet
	 *            the amount registers to get
	 * @return the list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public List<Object[]> resultList(EnumQueryType queryType, String query, Integer amountRegistersToGet)
			throws BasePersistenceException;

	/**
	 * Single result.
	 *
	 * @param queryType
	 *            the query type
	 * @param query
	 *            the query
	 * @return the t
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public T singleResult(EnumQueryType queryType, String query) throws BasePersistenceException;

	/**
	 * Single result.
	 *
	 * @param queryType
	 *            the query type
	 * @param jPQLquery
	 *            the j pq lquery
	 * @param queryParameters
	 *            the query parameters
	 * @return the t
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public T singleResult(EnumQueryType queryType, String jPQLquery, Map<String, Object> queryParameters)
			throws BasePersistenceException;

	/**
	 * Find by row id.
	 *
	 * @param rowID
	 *            the row id
	 * @return the t
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public T findByRowID(String rowID) throws BasePersistenceException;

	/**
	 * Gets the data page.
	 *
	 * @param queryParams
	 *            the query params
	 * @param restrictions
	 *            the restrictions
	 * @param sortFields
	 *            the sort fields
	 * @param firstResult
	 *            the first result
	 * @param pageSize
	 *            the page size
	 * @param allRecords
	 *            the all records
	 * @return the data page
	 */
	public DataQueryPage<T> getDataPage(Map<String, Object> queryParams, List<String> restrictions,
			List<DataSortField> sortFields, Integer firstResult, Integer pageSize, Boolean allRecords);
	
	/**
	 * Gets the result count for query.
	 *
	 * @param subject
	 *            the subject
	 * @param queryParams
	 *            the query params
	 * @param restrictions
	 *            the restrictions
	 * @return the result count for query
	 */
	public Long getResultCountForQuery(String subject, Map<String, Object> queryParams, List<String> restrictions);
	
	/**
	 * Result count for query exceeds limit.
	 *
	 * @param subject
	 *            the subject
	 * @param queryParams
	 *            the query params
	 * @param restrictions
	 *            the restrictions
	 * @param limitCount
	 *            the limit count
	 * @return the boolean
	 */
	public Boolean resultCountForQueryExceedsLimit(String subject, Map<String, Object> queryParams, List<String> restrictions, int limitCount);
	
	/**
	 * Builds the query.
	 *
	 * @param restrictions
	 *            the restrictions
	 * @param sortFields
	 *            the sort fields
	 * @return the string builder
	 */
	public StringBuilder buildQuery(List<String> restrictions, List<DataSortField> sortFields);
}
