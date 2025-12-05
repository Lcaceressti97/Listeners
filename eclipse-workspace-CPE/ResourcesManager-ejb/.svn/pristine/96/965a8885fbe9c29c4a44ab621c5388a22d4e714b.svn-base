package com.millicom.rm.ejb.manager.security;

import java.util.HashMap;
import java.util.List;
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
import com.millicom.rm.entity.security.Password;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.manager.security.IManagerPasswordRemote;

/**
 * 
 * @author gquinones
 *
 */
@Stateless(mappedName = "managerPasswordBean")
public class ManagerPasswordBean extends ManagerPersistence<Password> implements IManagerPasswordRemote{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@PersistenceContext(unitName ="RESOURCES_MANAGER")
	private EntityManager entityManager;
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	public EntityManager getEntityManager() {
		return entityManager;
	}

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerPasswordBean.class);
			
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerPasswordRemote#isCurrentPassword(java.lang.String, com.millicom.rm.entity.security.User)
	 */
	@Override
	public Boolean isCurrentPassword(String currentPassword, User user) throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();	
		query.append("SELECT pws ");
		query.append("FROM Password pws ");
		query.append("WHERE pws.status = :STATUS ");
		query.append("AND pws.user.id = :USER_ID ");
		query.append("AND pws.password = :PASSWORD ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("USER_ID", user.getId());
		params.put("PASSWORD", currentPassword);
		
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params)!= null;
		} catch (BasePersistenceException e) {
			logger.error("Error getting password of the user "+user.getUsername(), e);
			throw e;
		}		
	}
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerPasswordRemote#getPasswordsByUser(com.millicom.rm.entity.security.User)
	 */
	@Override
	public List<Password> getPasswordsByUser(User user) throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();		
		query.append("SELECT pws ");
		query.append("FROM Password pws ");
		query.append("WHERE pws.user.id = :USER_ID ");
		query.append("AND pws.status = :STATUS ");
		query.append("ORDER BY pws.dateCreation DESC ");
		
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("USER_ID", user.getId());
		params.put("STATUS", EnumStatus.ACTIVE);
		
		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException e) {
			logger.error("Error getting list password of the user "+user.getUsername(), e);
			throw e;
		}
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerPasswordRemote#getPasswordsByUser(com.millicom.rm.entity.security.User)
	 */
	@Override
	public Boolean hasPassword(User user) throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();		
		query.append("SELECT pws ");
		query.append("FROM Password pws ");
		query.append("WHERE pws.user.id = :USER_ID ");
		query.append("AND pws.status = :STATUS ");		
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("USER_ID", user.getId());
		params.put("STATUS", EnumStatus.ACTIVE);
		
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
		} catch (BasePersistenceException e) {
			logger.error("Error getting password of the user "+user.getUsername(), e);
			throw e;
		}
	}
}
