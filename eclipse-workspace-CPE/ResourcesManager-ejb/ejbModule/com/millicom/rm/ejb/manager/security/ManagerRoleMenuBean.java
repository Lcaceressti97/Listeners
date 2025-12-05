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
import com.millicom.rm.entity.security.Menu;
import com.millicom.rm.entity.security.Role;
import com.millicom.rm.entity.security.RoleMenu;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.manager.security.IManagerRoleMenuRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "managerRoleMenuBean")
public class ManagerRoleMenuBean extends ManagerPersistence<RoleMenu> implements IManagerRoleMenuRemote{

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
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerRoleMenuBean.class);
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerRoleMenuRemote#getRoleMenu(com.millicom.rm.entity.security.Role, com.millicom.rm.entity.security.Menu)
	 */
	@Override
	public RoleMenu getRoleMenu(Role role, Menu menu) throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT rm ");
		query.append("FROM RoleMenu rm ");
		query.append("WHERE rm.status = :STATUS ");
		query.append("AND rm.role.id = :ROLE_ID ");
		query.append("AND rm.menu.id = :MENU_ID ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("ROLE_ID", role.getId());
		params.put("MENU_ID", menu.getId());

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the roles by role and menu "+role.getName() +"-"+menu.getName(), e);
			throw e;
		}		
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerRoleMenuRemote#getRoleMenu(com.millicom.rm.entity.security.Role, com.millicom.rm.entity.security.Menu)
	 */
	@Override
	public List<RoleMenu> getRoleMenuByUser(User user) throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT distinct rm ");
		query.append("FROM RoleMenu rm ");
		query.append("WHERE rm.role.id IN");
		query.append(" (SELECT ur.role.id ");
		query.append(" FROM UserRole ur ");
		query.append(" WHERE ur.user.id = :USER_ID ");
		query.append(" AND ur.status = :STATUS) ");
		query.append("AND rm.status = :STATUS ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("USER_ID", user.getId());

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the menus by user "+user.getUsername(), e);
			throw e;
		}		
	}

}
