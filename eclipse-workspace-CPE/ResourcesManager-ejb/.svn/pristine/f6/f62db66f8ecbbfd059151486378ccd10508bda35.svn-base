/*
 * Classname: ManagerPersistence
 * @version 3.4.1 8/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.ejb.manager;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.persistence.EntityManager;
import javax.persistence.LockModeType;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.Query;
import javax.persistence.TemporalType;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumReturnType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.MethodData;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.web.DataQueryPage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.entity.RelationshipEntity;
import com.millicom.rm.entity.RelationshipMapped;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * The Class ManagerPersistence.
 *
 * @param <T>
 *            the generic type
 */
public abstract class ManagerPersistence<T extends EntityBase> implements Serializable, IManagerPersistence<T> {

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerPersistence.class);

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The Constant FROM_PATTERN.
	 */
	private static final Pattern FROM_PATTERN = Pattern.compile("(^|\\s)(from)\\s", Pattern.CASE_INSENSITIVE);

	/**
	 * The Constant WHERE_PATTERN.
	 */
	private static final Pattern WHERE_PATTERN = Pattern.compile("\\s(where)\\s", Pattern.CASE_INSENSITIVE);

	/**
	 * The Constant ORDER_PATTERN.
	 */
	private static final Pattern ORDER_PATTERN = Pattern.compile("\\s(order)(\\s)+by\\s", Pattern.CASE_INSENSITIVE);

	/**
	 * Gets the entity manager.
	 *
	 * @return the entity manager
	 */
	protected abstract EntityManager getEntityManager();

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.IManagerPersistence#persist(com.millicom
	 * .rm.api.entity.EntityBase)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public T persist(T entity) throws BasePersistenceException {
		return persist(entity, Boolean.TRUE);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#insertar(com.millicom
	 * .core.entity.EntityBase)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public T persist(T entity, Boolean autoFlush) throws BasePersistenceException {
		try {
			// If the entity has no established the value of status, Active is
			// set by default
			if (entity.getStatus() == null) {
				entity.setStatus(EnumStatus.ACTIVE);
			}

			getEntityManager().persist(entity);

			if (autoFlush) {
				getEntityManager().flush();
			}

			entity.setIsLastTable(Boolean.FALSE);

			return entity;
		} catch (Exception ex) {
			logger.error("Error on ManagerPersistence.persist entity='"+ReflectionUtil.toStringObject(entity)+"' error='"+ex.getMessage()+"'", ex);
			throw new BasePersistenceException("Error saving the entity " + entity.getClass().getSimpleName() + ". ",
					ex);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#insertar(java.util
	 * .List)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public List<T> persist(List<T> entities) throws BasePersistenceException {

		for (T entity : entities) {
			persist(entity, Boolean.FALSE);
		}

		getEntityManager().flush();

		return entities;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#actualizar(com.millicom
	 * .core.entity.EntityBase)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public T update(T entity) throws BasePersistenceException {
		return update(entity, Boolean.TRUE, Boolean.FALSE);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#actualizar(com.millicom
	 * .core.entity.EntityBase, java.lang.Boolean)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public T update(T entity, Boolean autoFlush, Boolean updateInactives) throws BasePersistenceException {
		try {
			if (updateInactives) {
				entity = getEntityManager().merge(entity);

				if (autoFlush) {
					getEntityManager().flush();
				}
			} else {
				// If register is inactive, the changes are made, if no, discard
				// the changes
				if (entity.getStatus() != null && EnumStatus.ACTIVE.equals(entity.getStatus())) {
					entity = getEntityManager().merge(entity);

					if (autoFlush) {
						getEntityManager().flush();
					}
				} else {
					logger.warn("Changes discarded because the register have Inactive status.Cannot be modified ...");
				}
			}

			return entity;
		} catch (Exception ex) {
			logger.error("Error on ManagerPersistence.update entity='"+ReflectionUtil.toStringObject(entity)+"' error='"+ex.getMessage()+"'", ex);
			throw new BasePersistenceException("Error updating the entity " + entity.getClass().getSimpleName() + ". ",
					ex);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#actualizar(java.util
	 * .List)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public List<T> update(List<T> entities) throws BasePersistenceException {

		List<T> newEntities = new ArrayList<T>();

		for (T entity : entities) {
			newEntities.add(update(entity, Boolean.FALSE, Boolean.FALSE));
		}

		getEntityManager().flush();

		return newEntities;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#bloquear(com.millicom
	 * .core.entity.EntityBase, javax.persistence.LockModeType)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void locked(T entity, LockModeType lock) throws BasePersistenceException {
		getEntityManager().lock(entity, lock);
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.IManagerPersistence#delete(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public void delete(T entity) throws BasePersistenceException{
		 delete(entity, Boolean.TRUE);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#eliminar(com.millicom
	 * .core.entity.EntityBase)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void delete(T entity, Boolean autoFlush) throws BasePersistenceException {
		try {
			entity = getEntityManager().merge(entity);
			getEntityManager().remove(entity);

			if (autoFlush) {
				getEntityManager().flush();
			}
		} catch (Exception ex) {
			logger.error("Error on ManagerPersistence.delete entity='"+ReflectionUtil.toStringObject(entity)+"' error='"+ex.getMessage()+"'", ex);
			throw new BasePersistenceException("Error deleting the entity " + entity.getClass().getSimpleName() + ". ",
					ex);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#eliminar(java.util
	 * .List)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void delete(List<T> entities) throws BasePersistenceException {

		for (T entity : entities) {
			delete(entity, Boolean.FALSE);
		}

		getEntityManager().flush();
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.IManagerPersistence#markAsDisabled(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public T markAsDisabled(T entity) throws BasePersistenceException, EntityWithRelationshipException{
		return markAsDisabled(entity, Boolean.TRUE);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#marcarComoDesactivado
	 * (com.millicom.core.entity.EntityBase)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public T markAsDisabled(T entity, Boolean autoflush) throws BasePersistenceException, EntityWithRelationshipException {
		// If the relationship map don't have the entity, throws a warning
		// message
		// TODO consult the entities relationship
		if (!RelationshipMapped.getInstance(new ArrayList<RelationshipEntity>()).getEntitiesRelationships()
				.containsKey(entity.getClass())) {
			logger.warn("The class " + entity.getClass().getName() + " has no mapped relationships  in  file "
					+ RelationshipMapped.class.getName());

		} else if (haveActiveEntitiesAssociations(entity)) {
			logger.error("The entity " + entity.getClass().getName()
					+ " can't be disabled because this have associated records.");
			throw new EntityWithRelationshipException("The entity " + entity.getClass().getName()
					+ " can't be disabled " + "because this have associated records.");
		}

		// Is marked as deleted
		entity.setStatus(EnumStatus.INACTIVE);
		update(entity, autoflush, Boolean.TRUE);

		return entity;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#marcarComoDesactivado
	 * (java.util.List)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public List<T> markAsDisabled(List<T> entities) throws BasePersistenceException, EntityWithRelationshipException {

		for (T entity : entities) {
			markAsDisabled(entity, Boolean.FALSE);
		}

		getEntityManager().flush();
		
		return entities;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.core.ejb.managers.IManagerPersistence#
	 * tieneEntidadAsociacionesActivas(com.millicom.core.entity. EntityBase)
	 */
	@Override
	public Boolean haveActiveEntitiesAssociations(T entity) throws BasePersistenceException {
		MethodData methodDataPrimaryKey = ReflectionUtil.getInstance().getPrimaryKeyMethod(entity.getClass());
		String countAttribute = StringUtils.EMPTY;

		if (EnumReturnType.STANDARD.equals(methodDataPrimaryKey.getReturnType())) {
			countAttribute = methodDataPrimaryKey.getFieldName();
		} else {
			// If is a composite primary key
			countAttribute = methodDataPrimaryKey.getFieldName() + "."
					+ methodDataPrimaryKey.getMethod().getReturnType().getDeclaredFields()[1].getName();
		}

		// TODO Consult the entities relationships
		String query = RelationshipMapped.getInstance(new ArrayList<RelationshipEntity>())
				.constructQueyCountAsociations(entity.getClass(), countAttribute);
		String parameterAlias = entity.getClass().getSimpleName().toUpperCase();

		HashMap<String, Object> parameters = new HashMap<String, Object>();
		parameters.put(parameterAlias, entity);
		parameters.put("STATUS", EnumStatus.ACTIVE);

		return countRegisters(EnumQueryType.QUERY_JPQL, query, parameters) > 0;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#buscarPorId(java.lang
	 * .Object)
	 */
	@SuppressWarnings("unchecked")
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	@Override
	public T findById(Serializable id) throws BasePersistenceException {
		try {
			return (T) getEntityManager().find(ReflectionUtil.getTypeSuperClass(this), id);
		} catch (Exception ex) {
			logger.error("Error on ManagerPersistence.findById class="+ReflectionUtil.getTypeSuperClass(this)+" id='"+id+"' error='"+ex.getMessage()+"'", ex);
			throw new BasePersistenceException("Error consulting the entity " + ReflectionUtil.getTypeSuperClass(this)
					+ " with the ID=" + id, ex);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#obtenerLista(com.millicom
	 * .core.enums.EnumQueryType, java.lang.String, java.util.Map)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public List<T> getList(EnumQueryType queryType, String query, Map<String, Object> queryParameters)
			throws BasePersistenceException {
		// amountRegistersToGet=null because we need to get all registers
		return getList(queryType, query, queryParameters, null, null);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#obtenerLista(com.millicom
	 * .core.enums.EnumQueryType, java.lang.String, java.util.Map,
	 * java.lang.Class)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public List<T> getList(EnumQueryType queryType, String query, Map<String, Object> queryParameters, Class<?> cl)
			throws BasePersistenceException {
		// amountRegistersToGet=null because we need to get all registers
		return getList(queryType, query, queryParameters, null, cl);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#obtenerLista(com.millicom
	 * .core.enums.EnumQueryType, java.lang.String, java.util.Map,
	 * java.lang.Integer, java.lang.Class)
	 */
	@Override
	@SuppressWarnings("unchecked")
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public List<T> getList(EnumQueryType queryType, String query, Map<String, Object> queryParameters,
			Integer amountRegistersToGet, Class<?> cl) throws BasePersistenceException {
		getEntityManager().clear();

		// Creates the QueryObject
		Query queryToExecute = builtQueryObject(queryType, query, cl);

		// Passes the parameters to the query
		if (queryParameters != null && !queryParameters.isEmpty()) {
			
			Iterator<Map.Entry<String, Object>> it = queryParameters.entrySet().iterator();
			
			while (it.hasNext()) {
				Map.Entry<String, Object> paramEntry = it.next();
				queryToExecute.setParameter(String.valueOf(paramEntry.getKey()), paramEntry.getValue());
			}
		}

		// If a limit of records was established, it is passed to the Query
		// object
		if (amountRegistersToGet != null && amountRegistersToGet.compareTo(0) > 0) {
			queryToExecute.setMaxResults(amountRegistersToGet);
		}

		try {
			return queryToExecute.getResultList();
		} catch (Exception ex) {
			logger.error("Error on ManagerPersistence.getList entity='"+query+"' params="+queryParameters+" error='"+ex.getMessage()+"'", ex);
			throw new BasePersistenceException("No es posible realizar la consulta sobre la entidad "
					+ ReflectionUtil.getTypeSuperClass(this) + ".", ex);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#obtenerLista(com.millicom
	 * .core.enums.EnumQueryType, java.lang.String, java.util.Map,
	 * java.lang.Integer, java.lang.Class)
	 */
	@Override
	@SuppressWarnings("unchecked")
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public List<T> getOrderedList(EnumQueryType queryType, String query, Map<String, Object> queryParameters,
			Integer amountRegistersToGet, Class<?> cl, String order) throws BasePersistenceException {
		getEntityManager().clear();

		// Creates the QueryObject
		Query queryToExecute = builtQueryObject(queryType, query, cl);

		// Passes the parameters to the query
		if (queryParameters != null && !queryParameters.isEmpty()) {
			
			Iterator<Map.Entry<String, Object>> it = queryParameters.entrySet().iterator();
			
			while (it.hasNext()) {
				Map.Entry<String, Object> paramEntry = it.next();
				queryToExecute.setParameter(String.valueOf(paramEntry.getKey()), paramEntry.getValue());
			}
		}

		// If a limit of records was established, it is passed to the Query
		// object
		if (amountRegistersToGet != null && amountRegistersToGet.compareTo(0) > 0) {
			queryToExecute.setMaxResults(amountRegistersToGet);
		}

		try {
			return queryToExecute.getResultList();
		} catch (Exception ex) {
			logger.error("Error on ManagerPersistence.getOrderedList entity='"+query+"' params="+queryParameters+" error='"+ex.getMessage()+"'", ex);
			throw new BasePersistenceException("No es posible realizar la consulta sobre la entidad "
					+ ReflectionUtil.getTypeSuperClass(this) + ".", ex);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#obtenerLista(com.millicom
	 * .core.enums.EnumQueryType, java.lang.String)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public List<T> getList(EnumQueryType queryType, String jPQLQuery) throws BasePersistenceException {
		return getList(queryType, jPQLQuery, null, null, null);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#obtenerLista(com.millicom
	 * .core.enums.EnumQueryType, java.lang.String, java.lang.Integer)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public List<T> getList(EnumQueryType queryType, String jPQLQuery, Integer amountRegisterToGet)
			throws BasePersistenceException {
		return getList(queryType, jPQLQuery, null, amountRegisterToGet, null);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#obtenerListaCompleta()
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public List<T> getCompleteList() throws BasePersistenceException {
		return getList(EnumQueryType.QUERY_JPQL, getBaseQuery());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.stefanini.core.api.interfaces.IManagerPersistence#
	 * obtenerListaCompletaActivos(java.lang.Class)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public List<T> getActiveCompleteList() throws BasePersistenceException {
		return getList(EnumQueryType.QUERY_JPQL, getActiveBaseQuery());
	}
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.stefanini.core.api.interfaces.IManagerPersistence#
	 * obtenerListaCompletaActivos(java.lang.Class)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public List<T> getOrderedActiveCompleteList(String field) throws BasePersistenceException {
		return getList(EnumQueryType.QUERY_JPQL, getOrderedActiveBaseQuery(field));
	}
	

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#obtenerElemento(com
	 * .millicom.core.enums.EnumQueryType, java.lang.String, java.util.Map)
	 */
	@Override
	@SuppressWarnings("unchecked")
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public T getElement(EnumQueryType queryType, String query, Map<String, Object> queryParameters)
			throws BasePersistenceException {

		getEntityManager().clear();

		// Creates the Query object
		Query queryToExecute = builtQueryObject(queryType, query, null);

		// Passes the parameters to the query
		if (queryParameters != null && !queryParameters.isEmpty()) {
			
			Iterator<Map.Entry<String, Object>> it = queryParameters.entrySet().iterator();
			
			while (it.hasNext()) {
				Map.Entry<String, Object> paramEntry = it.next();
				queryToExecute.setParameter(String.valueOf(paramEntry.getKey()), paramEntry.getValue());
			}
		}

		try {
			return (T) queryToExecute.getSingleResult();
		} catch (NoResultException nrex) {
			if(!StringUtils.contains(query, "ClassConfigAudit")){
				logger.debug("Error on ManagerPersistence.getElement entity='"+query+"' params="+queryParameters+" error='"+nrex.getMessage()+"'", nrex);
			}
			
			return null;
		} catch (NonUniqueResultException nurex) {
			logger.debug("It found more than one record with the criteria provided.", nurex);
			return null;
		} catch (Exception ex) {
			logger.error("Error on ManagerPersistence.getElement entity='"+query+"' params="+queryParameters+" error='"+ex.getMessage()+"'", ex);
			throw new BasePersistenceException("Unable to perform the query on the entity "
					+ ReflectionUtil.getTypeSuperClass(this) + ".", ex);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#obtenerElemento(com
	 * .millicom.core.enums.EnumQueryType, java.lang.String)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public T getElement(EnumQueryType queryType, String jPQLQuery) throws BasePersistenceException {
		return getElement(queryType, jPQLQuery, null);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#ejecutarQueryMasivo
	 * (com.millicom.core.enums.EnumQueryType, java.lang.String, java.util.Map)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public Integer executeMassiveQuery(EnumQueryType queryType, String query, Map<String, Object> queryParameter)
			throws BasePersistenceException {
		// Creates the Query object
		Query queryToExecute = builtQueryObject(queryType, query, null);

		// Passes the parameters to the query
		if (queryParameter != null && !queryParameter.isEmpty()) {
			
			Iterator<Map.Entry<String, Object>> it = queryParameter.entrySet().iterator();
			
			while (it.hasNext()) {
				Map.Entry<String, Object> paramEntry = it.next();
				queryToExecute.setParameter(String.valueOf(paramEntry.getKey()), paramEntry.getValue());
			}
		}

		try {
			return queryToExecute.executeUpdate();
		} catch (NoResultException nrex) {
			logger.debug("Unable to find a record that meets the criteria provided. "+queryType+" entity='"+query+"' params="+queryParameter+" error='"+nrex.getMessage()+"'", nrex);
			return null;
		} catch (NonUniqueResultException nurex) {
			logger.debug("It found more than one record with the criteria provided. "+queryType+" entity='"+query+"' params="+queryParameter+" error='"+nurex.getMessage()+"'", nurex);
			return null;
		} catch (Exception ex) {
			throw new BasePersistenceException("Unable to perform the query on the entity "
					+ ReflectionUtil.getTypeSuperClass(this) + ".", ex);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#contarRegistros(com
	 * .millicom.core.enums.EnumQueryType, java.lang.String, java.util.Map)
	 */
	@Override
	public Long countRegisters(EnumQueryType queryType, String query, Map<String, Object> queryParameters)
			throws BasePersistenceException {
		// Creates the Query objecy
		Query queryToExecute = builtQueryObject(queryType, query, null);

		// Passes the parameters to the query
		if (queryParameters != null && !queryParameters.isEmpty()) {
			
			Iterator<Map.Entry<String, Object>> it = queryParameters.entrySet().iterator();
			
			while (it.hasNext()) {
				Map.Entry<String, Object> paramEntry = it.next();
				queryToExecute.setParameter(String.valueOf(paramEntry.getKey()), paramEntry.getValue());
			}
		}

		try {
			return (Long) queryToExecute.getSingleResult();
		} catch (Exception ex) {
			throw new BasePersistenceException("Unable to perform the query to count records of the entity  "
					+ ReflectionUtil.getTypeSuperClass(this) + ".", ex);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#obtenerListaObjetos
	 * (com.millicom.core.enums.EnumQueryType, java.lang.String, java.util.Map)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public List<Object[]> resultList(EnumQueryType queryType, String query, Map<String, Object> queryParameters)
			throws BasePersistenceException {
		return resultList(queryType, query, queryParameters, null);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#obtenerListaObjetos
	 * (com.millicom.core.enums.EnumQueryType, java.lang.String, java.util.Map,
	 * java.lang.Integer)
	 */
	@Override
	@SuppressWarnings("unchecked")
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public List<Object[]> resultList(EnumQueryType queryType, String query, Map<String, Object> queryParameters,
			Integer amountRegistersToGet) throws BasePersistenceException {
		getEntityManager().clear();

		// Creates the Query object
		Query queryToExecute = builtQueryObject(queryType, query, null);

		// Pass the parameters to the query
		if (queryParameters != null && !queryParameters.isEmpty()) {
			
			Iterator<Map.Entry<String, Object>> it = queryParameters.entrySet().iterator();
			
			while (it.hasNext()) {
				Map.Entry<String, Object> paramEntry = it.next();
				queryToExecute.setParameter(String.valueOf(paramEntry.getKey()), paramEntry.getValue());
			}
		}

		// If a limit of records was established, it is passed to the Query
		// object
		if (amountRegistersToGet != null && amountRegistersToGet.compareTo(0) > 0) {
			queryToExecute.setMaxResults(amountRegistersToGet);
		}

		try {
			return queryToExecute.getResultList();
		} catch (Exception ex) {
			throw new BasePersistenceException("Unable to perform the query on the entity "
					+ ReflectionUtil.getTypeSuperClass(this) + ".", ex);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#obtenerListaObjetos
	 * (com.millicom.core.enums.EnumQueryType, java.lang.String)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public List<Object[]> resultList(EnumQueryType queryType, String query) throws BasePersistenceException {
		return resultList(queryType, query, null, null);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#obtenerListaObjetos
	 * (com.millicom.core.enums.EnumQueryType, java.lang.String,
	 * java.lang.Integer)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public List<Object[]> resultList(EnumQueryType queryType, String query, Integer amountRegistersToGet)
			throws BasePersistenceException {
		return resultList(queryType, query, null, amountRegistersToGet);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.IManagerPersistence#singleResult(com.millicom
	 * .rm.api.enums.EnumQueryType, java.lang.String)
	 */
	@Override
	public T singleResult(EnumQueryType queryType, String query) throws BasePersistenceException {
		return singleResult(queryType, query, null);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#obtenerSoloUnElemento
	 * (com.millicom.core.enums.EnumQueryType, java.lang.String, java.util.Map)
	 */
	@Override
	@SuppressWarnings("unchecked")
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	public T singleResult(EnumQueryType queryType, String jPQLQuery, Map<String, Object> queryParameters)
			throws BasePersistenceException {
		// Crates the Query object
		Query query = builtQueryObject(queryType, jPQLQuery, null);

		// Passes the parameters to the query
		if (queryParameters != null && !queryParameters.isEmpty()) {
			
			Iterator<Map.Entry<String, Object>> it = queryParameters.entrySet().iterator();
			
			while (it.hasNext()) {
				Map.Entry<String, Object> paramEntry = it.next();
				query.setParameter(String.valueOf(paramEntry.getKey()), paramEntry.getValue());
			}
		}

		try {
			// Gets only one element
			query.setMaxResults(1);

			return (T) query.getSingleResult();
		} catch (NoResultException nrex) {
			logger.debug("Unable to find a record that meets the criteria provided. "+queryType+" entity='"+query+"' params="+queryParameters+" error='"+nrex.getMessage()+"'", nrex);
			return null;
		} catch (Exception ex) {
			throw new BasePersistenceException("Unable to perform the query on the entity "
					+ ReflectionUtil.getTypeSuperClass(this) + ".", ex);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.core.ejb.managers.IManagerPersistence#buscarPorRowID(java
	 * .lang.String)
	 */
	@Override
	public T findByRowID(String rowID) throws BasePersistenceException {
		String entityName = ReflectionUtil.getTypeSuperClass(this).getSimpleName();
		String alias = entityName.toLowerCase();

		StringBuilder query = new StringBuilder(getBaseQuery());
		query.append("WHERE " + alias + ".rowID = :ROWID");

		HashMap<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("ROWID", rowID);

		return getElement(EnumQueryType.QUERY_JPQL, query.toString(), parameters);
	}

	/**
	 * Load data page.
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
	 * @return the data query page
	 */
	public DataQueryPage<T> loadDataPage(Map<String, Object> queryParams, List<String> restrictions,
			List<DataSortField> sortFields, Integer firstResult, Integer pageSize,Boolean allRecords) {

		String subject = ReflectionUtil.getTypeSuperClass(this).getSimpleName().toLowerCase();

		StringBuilder query = buildQuery(restrictions, sortFields);

		return loadDataPage(query.toString(), queryParams, firstResult, pageSize, subject,allRecords);
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.IManagerPersistence#buildQuery(java.util.List, java.util.List)
	 */
	public StringBuilder buildQuery(List<String> restrictions, List<DataSortField> sortFields) {
		
		String subject = ReflectionUtil.getTypeSuperClass(this).getSimpleName().toLowerCase();
		
		StringBuilder query = new StringBuilder(getBaseQuery());
		if (restrictions != null && !restrictions.isEmpty()) {
			query.append("WHERE ");

			if (restrictions.size() == 1) {
				query.append(restrictions.get(0));
				query.append(" ");
			} else {
				for (int i = 0; i < restrictions.size(); i++) {
					query.append(restrictions.get(i));

					if (i != (restrictions.size() - 1)) {
						query.append(" AND ");
					} else {
						query.append(" ");
					}
				}
			}
		}
	

		if (sortFields != null && !sortFields.isEmpty()) {

			query.append("ORDER BY ");

			StringBuilder sort = new StringBuilder();
			int cantidadCampos = 0;

			for (DataSortField dataSortField : sortFields) {
				cantidadCampos++;

				sort.append(subject);
				sort.append(".");
				sort.append(dataSortField.getName());
				sort.append(" ");
				sort.append(dataSortField.getSortAsc() ? "ASC" : "DESC");

				// Si no esta en le ultimo campo, agrega la coma
				if (cantidadCampos < sortFields.size()) {
					sort.append(", ");
				}
			}
			query.append(sort);
		}
		return query;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.IManagerPersistence#getDataPage(java.util.Map, java.util.List, java.util.List, java.lang.Integer, java.lang.Integer, java.lang.Boolean)
	 */
	@Override
	public DataQueryPage<T> getDataPage(Map<String, Object> queryParams, List<String> restrictions,
			List<DataSortField> sortFields, Integer firstResult, Integer pageSize,Boolean allRecords) {
		return loadDataPage(queryParams, restrictions, sortFields, firstResult, pageSize,allRecords);
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.IManagerPersistence#getResultCountForQuery(java.lang.String, java.util.Map, java.util.List)
	 */
	public Long getResultCountForQuery(String subject, Map<String, Object> queryParams, List<String> restrictions){
		StringBuilder query = buildQuery(restrictions, null);
		
		Query queryCount = getEntityManager().createQuery(createCountQuery(query.toString(), subject));

		// Sets the parameters
		if (queryParams != null && !queryParams.isEmpty()) {
			for (Entry<String, Object> param : queryParams.entrySet()) {
				// If is a Date, the parameter is sent as timestamp
				if (param.getValue() instanceof java.util.Date) {
					queryCount.setParameter(param.getKey(), (Date) param.getValue(), TemporalType.TIMESTAMP);
				} else {
					queryCount.setParameter(param.getKey(), param.getValue());
				}
			}
		}
		
		return (Long) queryCount.getSingleResult();
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.IManagerPersistence#resultCountForQueryExceedsLimit(java.lang.String, java.util.Map, java.util.List, int)
	 */
	public Boolean resultCountForQueryExceedsLimit(String subject, Map<String, Object> queryParams, List<String> restrictions, int limitCount){
		StringBuilder query = buildQuery(restrictions, null);
		
		Query queryCount = getEntityManager().createQuery(createCountQuery(query.toString(), subject));
		queryCount.setMaxResults(limitCount + NumberUtils.INTEGER_ONE);

		// Sets the parameters
		if (queryParams != null && !queryParams.isEmpty()) {
			for (Entry<String, Object> param : queryParams.entrySet()) {
				// If is a Date, the parameter is sent as timestamp
				if (param.getValue() instanceof java.util.Date) {
					queryCount.setParameter(param.getKey(), (Date) param.getValue(), TemporalType.TIMESTAMP);
				} else {
					queryCount.setParameter(param.getKey(), param.getValue());
				}
			}
		}
		
		Long count = (Long) queryCount.getSingleResult();
		return count.compareTo(Long.valueOf(limitCount)) > 0;
	}


	/**
	 * Load data page.
	 *
	 * @param query
	 *            the query
	 * @param queryParams
	 *            the query params
	 * @param firstResult
	 *            the first result
	 * @param pageSize
	 *            the page size
	 * @param countSubject
	 *            the count subject
	 * @param allRecords
	 *            the all records
	 * @return the data query page
	 */
	@SuppressWarnings("unchecked")
	private DataQueryPage<T> loadDataPage(String query, Map<String, Object> queryParams, Integer firstResult,
			Integer pageSize, String countSubject, Boolean allRecords) {

		DataQueryPage<T> dataQueryPage = new DataQueryPage<T>();

		Query queryData = getEntityManager().createQuery(query);
		queryData.setHint("javax.persistence.cache.storeMode", "BYPASS");
		
		Query queryCount = getEntityManager().createQuery(createCountQuery(query, countSubject));

		// Sets the parameters
		if (queryParams != null && !queryParams.isEmpty()) {
			for (Entry<String, Object> param : queryParams.entrySet()) {
				// If is a Date, the parameter is sent as timestamp
				if (param.getValue() instanceof java.util.Date) {
					queryData.setParameter(param.getKey(), (Date) param.getValue(), TemporalType.TIMESTAMP);
					queryCount.setParameter(param.getKey(), (Date) param.getValue(), TemporalType.TIMESTAMP);
				} else {
					queryData.setParameter(param.getKey(), param.getValue());
					queryCount.setParameter(param.getKey(), param.getValue());
				}
			}
		}
		
		if(!allRecords){			
			queryData.setFirstResult(firstResult);
			queryData.setMaxResults(pageSize);
		}

		// Executes the query and load the data
		dataQueryPage.setResultList(queryData.getResultList());

		// Gets all registers
		dataQueryPage.setCount((Long) queryCount.getSingleResult());

		return dataQueryPage;
	}
	

	/**
	 * Creates the count query.
	 *
	 * @param query
	 *            the query
	 * @param subject
	 *            the subject
	 * @return the string
	 */
	private String createCountQuery(String query, String subject) {

		Matcher fromMatcher = FROM_PATTERN.matcher(query);

		if (!fromMatcher.find()) {
			throw new IllegalArgumentException("no from clause found in query");
		}

		int fromLoc = fromMatcher.start(2);

		Matcher orderMatcher = ORDER_PATTERN.matcher(query);
		int orderLoc = orderMatcher.find() ? orderMatcher.start(1) : query.length();

		Matcher whereMatcher = WHERE_PATTERN.matcher(query);
		int whereLoc = whereMatcher.find() ? whereMatcher.start(1) : orderLoc;

		return new StringBuilder(query.length() + 15).append("select count(" + subject + ") ")
				.append(query.substring(fromLoc, whereLoc).replace("join fetch", "join"))
				.append(query.substring(whereLoc, orderLoc)).toString().trim();
	}

	/**
	 * Built query object.
	 *
	 * @param queryType
	 *            the query type
	 * @param query
	 *            the query
	 * @param cl
	 *            the cl
	 * @return the query
	 */
	private Query builtQueryObject(EnumQueryType queryType, String query, Class<?> cl) {
		// Creates the Query object according the query type
		Query queryFinal = null;

		switch (queryType) {
		case QUERY_JPQL:
			queryFinal = getEntityManager().createQuery(query);
			break;

		case QUERY_NAMED_QUERY:
			queryFinal = getEntityManager().createNamedQuery(query);
			break;

		case QUERY_SQL_NATIVE:
			if (cl != null) {
				queryFinal = getEntityManager().createNativeQuery(query, cl);
			} else {
				queryFinal = getEntityManager().createNativeQuery(query);
			}

			break;
		}

		return queryFinal;
	}

	/**
	 * Gets the base query.
	 *
	 * @return the base query
	 */
	private String getBaseQuery() {
		String entityName = ReflectionUtil.getTypeSuperClass(this).getSimpleName();
		StringBuffer query = new StringBuffer();
		query.append("SELECT ");
		query.append(entityName.toLowerCase());
		query.append(" FROM ");
		query.append(entityName);
		query.append(" ");
		query.append(entityName.toLowerCase());
		query.append(" ");
		return query.toString();
	}

	/**
	 * Gets the active base query.
	 *
	 * @return the active base query
	 */
	private String getActiveBaseQuery() {
		String entityName = ReflectionUtil.getTypeSuperClass(this).getSimpleName();
		StringBuffer query = new StringBuffer();
		query.append("SELECT ");
		query.append(entityName.toLowerCase());
		query.append(" FROM ");
		query.append(entityName);
		query.append(" ");
		query.append(entityName.toLowerCase());
		query.append(" ");
		query.append("WHERE ");
		query.append(entityName.toLowerCase());
		query.append(".");
		query.append("status = com.millicom.rm.api.enums.EnumStatus.ACTIVE");
		return query.toString();
	}
	
	/**
	 * Gets the ordered active base query.
	 *
	 * @param field
	 *            the field
	 * @return the ordered active base query
	 */
	private String getOrderedActiveBaseQuery(String field) {
		String entityName = ReflectionUtil.getTypeSuperClass(this).getSimpleName();
		StringBuffer query = new StringBuffer();
		query.append("SELECT ");
		query.append(entityName.toLowerCase());
		query.append(" FROM ");
		query.append(entityName);
		query.append(" ");
		query.append(entityName.toLowerCase());
		query.append(" ");
		query.append("WHERE ");
		query.append(entityName.toLowerCase());
		query.append(".");
		query.append("status = com.millicom.rm.api.enums.EnumStatus.ACTIVE");
		query.append(" ORDER BY ");
		query.append(entityName.toLowerCase());
		query.append(".");
		query.append(field);
		return query.toString();
	}
}
