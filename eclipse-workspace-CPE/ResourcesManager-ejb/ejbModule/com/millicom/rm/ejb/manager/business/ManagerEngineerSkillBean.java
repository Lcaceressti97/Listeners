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
import com.millicom.rm.entity.business.EngineerSkill;
import com.millicom.rm.interfaces.manager.business.IManagerEngineerSkillRemote;

/**
 * Session Bean implementation class ManagerEngineerSkillBean
 * 
 * @author stefanini
 */
@Stateless(mappedName = "managerEngineerSkillBean")
public class ManagerEngineerSkillBean extends ManagerPersistence<EngineerSkill>
		implements IManagerEngineerSkillRemote {
	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerEngineerSkillBean.class);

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
	public ManagerEngineerSkillBean() {
		super();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.business.managers.IManagerEngineerSkillRemote
	 * #getEngineerSkillByEngineerId(java.lang.Long)
	 */
	@Override
	public List<EngineerSkill> getEngineerSkillByEngineerId(Long id)
			throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT engineerSkill ");
		query.append("FROM EngineerSkill engineerSkill ");
		query.append("WHERE engineerSkill.engineer.id = :ID_ENGINEER ");
		query.append("AND engineerSkill.status = :STATUS ");
		query.append("AND engineerSkill.engineer.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("ID_ENGINEER", id);
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException ex) {
			logger.error(
					"Error getting the engineer's skills getEngineerSkillByEngineerId("
							+ id + ")", ex);
			throw ex;
		}
	}

	@Override
	public void deleteEngineerSkillByEngineerId(Long id) {

		StringBuilder query = new StringBuilder();

		query.append("DELETE FROM EngineerSkill  engineerSkill ");
		query.append("WHERE engineerSkill.engineer.id = :ID_ENGINEER ");
		
		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("ID_ENGINEER", id);
		
			
	}

}
