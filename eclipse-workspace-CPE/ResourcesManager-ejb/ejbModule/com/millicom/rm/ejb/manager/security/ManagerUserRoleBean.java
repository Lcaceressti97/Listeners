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
import com.millicom.rm.entity.security.Role;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.entity.security.UserRole;
import com.millicom.rm.interfaces.manager.security.IManagerUserRoleRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "managerUserRoleBean")
public class ManagerUserRoleBean extends ManagerPersistence<UserRole> implements IManagerUserRoleRemote{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@PersistenceContext(unitName ="RESOURCES_MANAGER")
	private EntityManager entityManager;
	
	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerUserRoleBean.class);
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}
	
	/**
	 * @param user
	 * @param role
	 * @return
	 * @throws BasePersistenceException
	 */
	public UserRole getUserRole(User user, Role role) throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT ur ");
		query.append("FROM UserRole ur ");
		query.append("WHERE ur.status = :STATUS ");
		query.append("AND ur.user.id = :USER_ID ");
		query.append("AND ur.role.id = :ROLE_ID ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("USER_ID", user.getId());
		params.put("ROLE_ID", role.getId());

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the roles by user and role "+user.getUsername() +"-"+role.getName(), e);
			throw e;
		}		
	}
}
