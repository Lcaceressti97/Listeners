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
import com.millicom.rm.entity.business.NonAvailabilityType;
import com.millicom.rm.interfaces.manager.business.IManagerNonAvailabilityTypeRemote;

/**
 * Session Bean implementation class ManagerNonAvailabilityTypeBean
 * 
 * @author stefanini
 */
@Stateless(mappedName = "managerNonAvailabilityTypeBean")
public class ManagerNonAvailabilityTypeBean extends
		ManagerPersistence<NonAvailabilityType> implements
		IManagerNonAvailabilityTypeRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerNonAvailabilityTypeBean.class);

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
	public ManagerNonAvailabilityTypeBean() {
		
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerNonAvailabilityTypeRemote
	 * #getNonAvailabiltyTytpeByKey(java.lang.Long)
	 */
	@Override
	public NonAvailabilityType getNonAvailabiltyTypeByKey(
			Long nonAvailabilityKey) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT nonAvailabilityType ");
		query.append("FROM NonAvailabilityType nonAvailabilityType ");
		query.append("WHERE nonAvailabilityType.key = :KEY ");
		query.append("AND nonAvailabilityType.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("KEY", nonAvailabilityKey);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the NonAvailabilityType with key "
					+ nonAvailabilityKey, ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerNonAvailabilityTypeRemote
	 * #getNonAvailabiltyTypeByName(java.lang.String)
	 */
	@Override
	public NonAvailabilityType getNonAvailabiltyTypeByName(String name)
			throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT nonAvailabilityType ");
		query.append("FROM NonAvailabilityType nonAvailabilityType ");
		query.append("WHERE nonAvailabilityType.name = :NAME ");
		query.append("AND nonAvailabilityType.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", name);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the NonAvailabilityType with name "
					+ name, ex);
			throw ex;
		} catch (Exception ex) {
			logger.error("Error getting the NonAvailabilityType with name "
					+ name, ex);
			throw new BasePersistenceException(
					"Error getting the NonAvailabilityType with name " + name,
					ex);
		}
	}

}
