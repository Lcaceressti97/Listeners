/**
 * 
 */
package com.millicom.rm.ejb.manager.business;

import java.util.ArrayList;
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
import com.millicom.rm.entity.business.ContractType;
import com.millicom.rm.interfaces.manager.business.IManagerContractTypeRemote;

/**
 * @author stefanini
 * 
 */
@Stateless(mappedName = "managerContractTypeBean")
public class ManagerContractTypeBean extends ManagerPersistence<ContractType>
		implements IManagerContractTypeRemote {
	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerContractTypeBean.class);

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
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerContractTypeRemote
	 * #getContractTypeByKey(java.lang.Long)
	 */
	@Override
	public ContractType getContractTypeByKey(Long contractType)
			throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT contractType ");
		query.append("FROM ContractType contractType ");
		query.append("WHERE contractType.key = :KEY ");
		query.append("AND contractType.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("KEY", contractType);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the contractType with key "
					+ contractType, ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerContractTypeRemote
	 * #getContractTypeByName(java.lang.String)
	 */
	@Override
	public ContractType getContractTypeByName(String name)
			throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT contractType ");
		query.append("FROM ContractType contractType ");
		query.append("WHERE contractType.name = :NAME ");
		query.append("AND contractType.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", name);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the contractType with name " + name, ex);
			throw ex;
		} catch (Exception ex) {
			logger.error("Error getting the contractType with name " + name, ex);
			throw new BasePersistenceException(
					"Error getting the contractType with name " + name, ex);
		}
	}
	
	public List<ContractType> getContractTypeById(){
		List<ContractType> contractTypeClient = em.createQuery("select ct from ContractType ct order by ct.id desc").getResultList();
		if (contractTypeClient != null && !contractTypeClient.isEmpty()) {
			return contractTypeClient;
		} else {
			return new ArrayList<ContractType>();
		}
	}
	
	public void editContractType(ContractType selectedContractType) {
		em.merge(selectedContractType);
	}
}
