package com.millicom.rm.ejb.manager.security;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.security.Permission;
import com.millicom.rm.entity.security.RoleMenu;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.manager.security.IManagerPermissionRemote;

/**
 * Session Bean implementation class ManagerPermissionBean
 * @author gquinones
 */
@Stateless(mappedName = "managerPermissionBean")
public class ManagerPermissionBean extends ManagerPersistence<Permission> implements IManagerPermissionRemote{
	
	/**
	 * Serial version number
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerUserBean.class);

	/**
	 * 
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.persistence.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}
	
	/**
	 * Obtiene el listado de permisos que tiene un usuario en estado activo
	 * 
	 * @param usuario
	 * @return
	 */
	@Override
	public List<Permission> getPermissionsUser(Long idUser){
		
		StringBuilder query = new StringBuilder();
		
		query.append("SELECT permission ");
		query.append("FROM Permission permission ");
		query.append("WHERE permission.user.id = :ID_USER ");
		query.append("AND permission.status = :STATUS ");
		query.append("AND permission.roleMenu.status = :STATUS ");
		query.append("AND permission.roleMenu.menu.status = :STATUS ");
		
		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("ID_USER", idUser);
		params.put("STATUS", EnumStatus.ACTIVE);
		
		try{
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		}catch(Exception ex){
			logger.error("Error getting permission of the user "+idUser, ex);
			return Collections.emptyList();
		}
	}
	
	/**
	 * @param user
	 * @param roleMenu
	 * @return
	 */
	public Permission getPermission(User user, RoleMenu roleMenu){
		
		StringBuilder query = new StringBuilder();
		
		query.append("SELECT permission ");
		query.append("FROM Permission permission ");
		query.append("WHERE permission.user.id = :ID_USER ");
		query.append("AND permission.roleMenu.id = :ROLE_MENU_ID ");
		query.append("AND permission.status = :STATUS ");
		
		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("ID_USER", user.getId());
		params.put("ROLE_MENU_ID", roleMenu.getId());
		params.put("STATUS", EnumStatus.ACTIVE);
		
		try{
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
		}catch(Exception ex){
			logger.error("Error getting permission of the user "+user.getId() +" and role menu "+roleMenu.getId(), ex);
			return null;
		}
	}
}
