/**
 * 
 */
package com.millicom.rm.ejb.manager.business;

import java.util.HashMap;
import java.util.List;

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
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.interfaces.manager.business.IManagerDistrictRemote;

/**
 * @author stefanini
 * 
 */
@Stateless(mappedName = "managerDistrictBean")
public class ManagerDistrictBean extends ManagerPersistence<District> implements IManagerDistrictRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerDistrictBean.class);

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
	 * @see com.millicom.rm.interfaces.manager.business.IManagerDistrictRemote#
	 * getDistrictByRegion(com.millicom.rm.entity.business.Region)
	 */
	@Override
	public List<District> getDistrictByRegion(Region region) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT district ");
		query.append("FROM District district ");
		query.append("WHERE district.regionParent.id ");
		query.append("= :REGION_PARENT ");
		query.append("AND district.status = :STATUS ");
		query.append("ORDER BY district.name");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("REGION_PARENT", region.getId());
		params.put("STATUS", EnumStatus.ACTIVE);

		try {

			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);

		} catch (BasePersistenceException ex) {
			logger.error("Error getting the districts getDistrictByRegion()", ex);
			throw ex;
		}
	}
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerCountryRemote#getCountryByKey(java.lang.Long)
	 */
	@Override
	public District getDistrictByName(String name)throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT district ");
		query.append("FROM District district ");
		query.append("WHERE district.name = :NAME ");
		query.append("AND district.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", name);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the district with name "+name,
					ex);
			throw ex;
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.manager.business.IManagerDistrictRemote#
	 * getDistrictByArea(com.millicom.rm.entity.business.Area)
	 */
	@Override
	public List<District> getDistrictByArea(Area area)
			throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT district ");
		query.append("FROM District district ");
		query.append("WHERE district.regionParent.areaParent.id ");
		query.append("= :AREA_PARENT ");
		query.append("AND district.status = :STATUS ");
		query.append("ORDER BY district.name");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("AREA_PARENT", area.getId());
		params.put("STATUS", EnumStatus.ACTIVE);

		try {

			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);

		} catch (BasePersistenceException ex) {
			logger.error("Error getting the districts getDistrictByArea()", ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerDistrictRemote#getDistrictByKey(java.lang.Long)
	 */
	@Override
	public District getDistrictByKey(Long districtKey) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT district ");
		query.append("FROM District district ");
		query.append("WHERE district.key = :KEY ");
		query.append("AND district.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("KEY", districtKey);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the district with key "+districtKey,
					ex);
			throw ex;
		}
	}

}
