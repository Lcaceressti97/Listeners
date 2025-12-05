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
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.interfaces.manager.business.IManagerRegionRemote;

/**
 * Session Bean implementation class ManagerRegionBean
 * 
 * @author stefanini
 */
@Stateless(mappedName = "managerRegionBean")
public class ManagerRegionBean extends ManagerPersistence<Region> implements IManagerRegionRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerRegionBean.class);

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
	 * Default constructor.
	 */
	public ManagerRegionBean() {

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.business.managers.IManagerRegionRemote#
	 * getRegionByParentArea(com.millicom.rm.entity.business.Area)
	 */
	@Override
	public List<Region> getRegionByParentArea(Area area) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT region ");
		query.append("FROM Region region ");
		query.append("WHERE region.areaParent.id ");
		query.append("= :AREA_PARENT ");
		query.append("AND region.status = :STATUS ");
		query.append("ORDER BY region.name ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("AREA_PARENT", area.getId());
		params.put("STATUS", EnumStatus.ACTIVE);

		try {

			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);

		} catch (BasePersistenceException ex) {
			logger.error("Error getting the regions getRegionByParentArea()", ex);
			throw ex;
		}
	}
	
	
	/**
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	@Override
	public Region getRegionByName(String name)throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT region ");
		query.append("FROM Region region ");
		query.append("WHERE region.name = :NAME ");
		query.append("AND region.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", name);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the region with name "+name,
					ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerRegionRemote#getRegionByKey(java.lang.Long)
	 */
	@Override
	public Region getRegionByKey(Long regionKey)
			throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT region ");
		query.append("FROM Region region ");
		query.append("WHERE region.key = :KEY ");
		query.append("AND region.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("KEY", regionKey);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the region with key "+regionKey,
					ex);
			throw ex;
		}
	}

}
