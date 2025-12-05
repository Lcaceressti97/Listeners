package com.millicom.rm.ejb.manager.security;

import java.util.HashMap;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.manager.security.IManagerUserRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "managerUserBean")
public class ManagerUserBean extends ManagerPersistence<User> implements
		IManagerUserRemote {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerUserBean.class);

	/**
	 * em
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
	 * @param username
	 * @return
	 * @throws BasePersistenceException
	 */
	@Override
	public User getUser(String username) throws BasePersistenceException {

		StringBuilder query = new StringBuilder();

		query.append("SELECT user ");
		query.append("FROM User user ");
		query.append("WHERE user.username = :USERNAME ");
		query.append("AND user.status = :STATUS ");

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("USERNAME", username);
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException e) {
			logger.error("Error getting the user getUser(" + username + ")"
					+ username, e);
			throw e;
		}

	}

	/**
	 * @param username
	 * @param passoword
	 * @return
	 * @throws BasePersistenceException
	 */
	@Override
	public Boolean existUsername(String username)
			throws BasePersistenceException {

		StringBuilder query = new StringBuilder();

		query.append("SELECT user ");
		query.append("FROM User user ");
		query.append("WHERE user.username = :USERNAME ");
		query.append("AND user.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("USERNAME", username);
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params) != null;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the user existUsername(" + username
					+ ")", ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.security.managers.IManagerUserRemote#existUser
	 * (java.lang.Long, java.lang.String)
	 */
	@Override
	public Boolean existUser(Long idUser, String password)
			throws BasePersistenceException {

		StringBuilder query = new StringBuilder();

		query.append("SELECT psw ");
		query.append("FROM Password psw ");
		query.append("WHERE psw.user.id = :ID_USER ");
		query.append("AND psw.password = :PASSWORD ");
		query.append("AND psw.status = :STATUS ");
		query.append("AND psw.user.status = :STATUS ");
		query.append("ORDER BY psw.dateCreation DESC ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("ID_USER", idUser);
		params.put("PASSWORD", password);
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return singleResult(EnumQueryType.QUERY_JPQL, query.toString(),
					params) != null;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the user existUser(" + idUser
					+ ", password)", ex);
			throw ex;
		}
	}

	/**
	 * @param user
	 * @return
	 * @throws Exception
	 */
	@Override
	public Boolean existEmailUser(User user) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT user ");
		query.append("FROM User user ");
		query.append("WHERE user.email = :EMAIL_USER ");
		query.append("AND user.status = :STATUS ");

		if (user.getId() != null) {
			query.append("AND user.id <> :ID_USER ");
		}

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("EMAIL_USER", user.getEmail());
		params.put("STATUS", EnumStatus.ACTIVE);

		if (user.getId() != null) {
			params.put("ID_USER", user.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params) != null;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the user existEmailUser(" + user + ")",
					ex);
			throw ex;
		}
	}
}
