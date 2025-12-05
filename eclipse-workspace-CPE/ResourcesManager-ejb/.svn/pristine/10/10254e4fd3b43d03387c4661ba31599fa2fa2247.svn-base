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
import com.millicom.rm.interfaces.manager.security.IManagerMenuRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "managerMenuBean")
public class ManagerMenuBean extends ManagerPersistence<Menu> implements IManagerMenuRemote {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerMenuBean.class);
	
	/**
	 * 
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager entityManager;

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerMenuRemote#existName(java.lang.String)
	 */
	@Override
	public Boolean existMenu(Menu menu) throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT menu ");
		query.append("FROM Menu menu ");
		query.append("WHERE menu.status = :STATUS ");
		query.append("AND menu.name = :NAME ");
		
		if (menu.getId() != null) {
			query.append("AND menu.id <> :MENU_ID ");
		}
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("NAME", menu.getName());
		
		if (menu.getId() != null) {
			params.put("MENU_ID", menu.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the menu "+menu.getName(), e);
			throw e;
		}		
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerMenuRemote#getMenus()
	 */
	@Override
	public List<Menu> getMenus() throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT menu ");
		query.append("FROM Menu menu ");
		query.append("WHERE menu.status = :STATUS ");
		query.append("ORDER BY menu.name ASC ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the list of menus", e);
			throw e;
		}		
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerMenuRemote#getParentMenu()
	 */
	@Override
	public List<Menu> getParentMenu() throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT menu ");
		query.append("FROM Menu menu ");
		query.append("WHERE menu.action = null ");
		query.append("ORDER BY menu.name ASC ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the list of parent menus", e);
			throw e;
		}		
	}
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerMenuRemote#getMenusByRole(com.millicom.rm.entity.security.Role)
	 */
	@Override
	public List<Menu> getMenusByRole(Role role)throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT rm.menu ");
		query.append("FROM RoleMenu rm ");
		query.append("WHERE rm.status = :STATUS ");
		query.append("AND rm.role.id = :ROLE_ID ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("ROLE_ID", role.getId());

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the roles by role "+role.getName(), e);
			throw e;
		}	
		
	}
}
