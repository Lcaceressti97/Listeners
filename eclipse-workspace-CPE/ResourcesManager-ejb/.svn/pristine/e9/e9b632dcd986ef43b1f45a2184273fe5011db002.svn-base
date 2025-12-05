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
import com.millicom.rm.entity.business.MCContractType;
import com.millicom.rm.interfaces.manager.business.IManagerMCContractTypeRemote;

/**
 * @author stefanini
 * 
 */
@Stateless(mappedName = "managerMCContractTypeBean")
public class ManagerMCContractTypeBean extends ManagerPersistence<MCContractType> implements
		IManagerMCContractTypeRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerMCContractTypeBean.class);

	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerMCContractTypeRemote
	 * #getMCContractTypeByName(java.lang.String)
	 */
	@Override
	public MCContractType getMCContractTypeByName(String name) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT mct ");
		query.append("FROM MCContractType mct ");
		query.append("WHERE mct.name = :NAME ");
		query.append("AND mct.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", name);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the closingReason with name " + name, ex);
			throw ex;
		}
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerMCContractTypeRemote#existMCContractType(com.millicom.rm.entity.business.MCContractType)
	 */
	public Boolean existMCContractType(MCContractType contractType) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT mct ");
		query.append("FROM MCContractType mct ");
		query.append("WHERE mct.name = :NAME ");
		query.append("AND mct.status = :STATUS ");

		if (contractType.getId() != null) {
			query.append("AND mct.id <> :CONTRACT_TYPE_ID ");
		}

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", contractType.getName());
		params.put("STATUS", EnumStatus.ACTIVE);

		if (contractType.getId() != null) {
			params.put("CONTRACT_TYPE_ID", contractType.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the contractType with name " + contractType.getName(), ex);
			throw ex;
		}
	}
}
