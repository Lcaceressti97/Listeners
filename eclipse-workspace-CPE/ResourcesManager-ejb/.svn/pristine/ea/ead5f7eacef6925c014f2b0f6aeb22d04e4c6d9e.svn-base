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
import com.millicom.rm.entity.business.Location;
import com.millicom.rm.interfaces.manager.business.IManagerLocationRemote;

/**
 * @author stefanini
 * 
 */
@Stateless(mappedName = "managerLocationBean")
public class ManagerLocationBean extends ManagerPersistence<Location> implements IManagerLocationRemote{

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerLocationBean.class);
	
	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;


	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {		
		return em;
	}


	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerLocationRemote#existName(com.millicom.rm.entity.business.Location)
	 */
	@Override
	public Boolean existName(Location location) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT location ");
		query.append("FROM Location location ");
		query.append("WHERE location.name = :LOCATION_NAME ");
		query.append("AND location.status = :STATUS ");

		if (location.getId() != null) {
			query.append("AND location.id <> :LOCATION_ID ");
		}

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("LOCATION_NAME", location.getName());
		params.put("STATUS", EnumStatus.ACTIVE);

		if (location.getId() != null) {
			params.put("LOCATION_ID", location.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params) != null;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the location existName(" + location + ")", ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerLocationRemote#existLocation(com.millicom.rm.entity.business.Location)
	 */
	@Override
	public Boolean existLocation(Location location) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT location ");
		query.append("FROM Location location ");
		query.append("WHERE location.name = :LOCATION_NAME ");
		query.append("AND location.area.id = :AREA_ID ");
		query.append("AND location.region.id = :REGION_ID ");
		query.append("AND location.district.id = :DISTRICT_ID ");
		query.append("AND location.city = :LOCATION_CITY ");
		query.append("AND location.street = :LOCATION_STREET ");
		query.append("AND location.node.id = :NODE_ID ");
		query.append("AND location.status = :STATUS ");
		

		if (location.getId() != null) {
			query.append("AND location.id <> :LOCATION_ID ");
		}

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("LOCATION_NAME", location.getName());
		params.put("AREA_ID", location.getArea().getId());
		params.put("REGION_ID", location.getRegion().getId());
		params.put("DISTRICT_ID", location.getDistrict().getId());
		params.put("LOCATION_CITY", location.getCity());
		params.put("LOCATION_STREET", location.getStreet());
		params.put("NODE_ID", location.getNode().getId());
		params.put("STATUS", EnumStatus.ACTIVE);

		if (location.getId() != null) {
			params.put("LOCATION_ID", location.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params) != null;
		} catch (BasePersistenceException ex) {
			logger.error("Error validating if the location exist existLocation(" + location + ")", ex);
			throw ex;
		}
	}
	

}
