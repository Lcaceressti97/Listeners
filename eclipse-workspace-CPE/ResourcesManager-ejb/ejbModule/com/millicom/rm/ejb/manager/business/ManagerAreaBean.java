/**
 * 
 */
package com.millicom.rm.ejb.manager.business;

import java.util.HashMap;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.interfaces.manager.business.IManagerAreaRemote;

/**
 * @author stefanini
 *
 */
@Stateless(mappedName="managerAreaBean")
public class ManagerAreaBean extends ManagerPersistence<Area> implements IManagerAreaRemote{
	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerAreaBean.class);

	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.api.persistence.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}
	
	/**
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	@Override
	public Area getAreaByName(String name)throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT area ");
		query.append("FROM Area area ");
		query.append("WHERE LOWER(area.name) = LOWER(:NAME) ");
		query.append("AND area.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", name);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the area with name "+name,
					ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerAreaRemote#getAreaByKey(java.lang.Long)
	 */
	@Override
	public Area getAreaByKey(Long key) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT area ");
		query.append("FROM Area area ");
		query.append("WHERE area.key = :KEY ");
		query.append("AND area.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("KEY", key);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the area with key "+key,
					ex);
			throw ex;
		}
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerAreaRemote#getAreaById(java.lang.Long)
	 */
	public Area getAreaById(Long id) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT area ");
		query.append("FROM Area area ");
		query.append("WHERE area.id = :ID ");
		query.append("AND area.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("ID", id);
		params.put("STATUS", EnumStatus.ACTIVE);
		
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the area with id "+id, ex);
			throw ex;
		}
	}
}
