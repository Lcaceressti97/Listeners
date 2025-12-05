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
import com.millicom.rm.entity.business.Country;
import com.millicom.rm.interfaces.manager.business.IManagerCountryRemote;

/**
 * @author stefanini
 * 
 */
@Stateless(mappedName = "managerCountryBean")
public class ManagerCountryBean extends ManagerPersistence<Country> implements IManagerCountryRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerCountryBean.class);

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

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.manager.business.IManagerCountryRemote#
	 * getCountryByKey(java.lang.Long)
	 */
	@Override
	public Country getCountryByName(String name) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT country ");
		query.append("FROM Country country ");
		query.append("WHERE country.name = :NAME ");
		query.append("AND country.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", name);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the country with name " + name, ex);
			throw ex;
		}
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerCountryRemote#existCountry(com.millicom.rm.entity.business.Country)
	 */
	public Boolean existCountry(Country country) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT country ");
		query.append("FROM Country country ");
		query.append("WHERE country.name = :NAME ");
		query.append("AND country.status = :STATUS ");
		
		if (country.getId() != null) {
			query.append("AND country.id <> :COUNTRY_ID ");
		}

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", country.getName());
		params.put("STATUS", EnumStatus.ACTIVE);
		
		if (country.getId() != null) {
			params.put("COUNTRY_ID", country.getId());
		}
		
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the country with name " + country.getName(), ex);
			throw ex;
		}
	}

}
