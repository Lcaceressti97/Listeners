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
import com.millicom.rm.entity.business.EngineerDistrict;
import com.millicom.rm.interfaces.manager.business.IManagerEngineerDistrictRemote;

/**
 * Session Bean implementation class ManagerEngineerDistrictBean
 * 
 * @author stefanini
 */
@Stateless(mappedName = "managerEngineerDistrictBean")
public class ManagerEngineerDistrictBean extends
		ManagerPersistence<EngineerDistrict> implements
		IManagerEngineerDistrictRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerEngineerDistrictBean.class);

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
	public ManagerEngineerDistrictBean() {
		super();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.business.managers.IManagerEngineerDistrictRemote
	 * #getEngineerDistrictsByEngineerId(java.lang.Long)
	 */
	@Override
	public List<EngineerDistrict> getEngineerDistrictsByEngineerId(Long id)
			throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT engineerDistrict ");
		query.append("FROM EngineerDistrict engineerDistrict ");
		query.append("WHERE engineerDistrict.engineer.id = :ID_ENGINEER ");
		query.append("AND engineerDistrict.status = :STATUS ");
		query.append("AND engineerDistrict.engineer.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("ID_ENGINEER", id);
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException ex) {
			logger.error(
					"Error getting the engineer's districts getEngineerDistrictsByEngineerId("
							+ id + ")", ex);
			throw ex;
		}
	}

}
