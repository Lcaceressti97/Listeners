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
import com.millicom.rm.entity.security.Role;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.manager.security.IManagerRoleRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "managerRoleBean")
public class ManagerRoleBean extends ManagerPersistence<Role> implements IManagerRoleRemote{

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
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerRoleBean.class);
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}
	
	/**
	 * @param role
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existRole(Role role) throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT role ");
		query.append("FROM Role role ");
		query.append("WHERE role.status = :STATUS ");
		query.append("AND role.name = :NAME ");
		
		if (role.getId() != null) {
			query.append("AND role.id <> :ROLE_ID ");
		}
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("NAME", role.getName());
		
		if (role.getId() != null) {
			params.put("ROLE_ID", role.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the role "+role.getName(), e);
			throw e;
		}		
	}
	
	/**
	 * @param user
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<Role> getRolesByUser(User user) throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT ur.role ");
		query.append("FROM UserRole ur ");
		query.append("WHERE ur.status = :STATUS ");
		query.append("AND ur.user.id = :USER_ID ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("USER_ID", user.getId());

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the roles by user "+user.getUsername(), e);
			throw e;
		}		
	}

}
