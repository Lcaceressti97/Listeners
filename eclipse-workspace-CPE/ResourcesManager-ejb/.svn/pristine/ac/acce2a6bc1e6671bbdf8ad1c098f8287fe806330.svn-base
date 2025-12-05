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
import com.millicom.rm.entity.security.ActionMenu;
import com.millicom.rm.interfaces.manager.security.IManagerActionMenuRemote;

/**
 * 
 * @author stefanini
 *
 */
@Stateless(mappedName = "managerActionMenuBean")
public class ManagerActionMenuBean extends ManagerPersistence<ActionMenu> implements IManagerActionMenuRemote{
	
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
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerActionMenuBean.class);

	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.security.IManagerActionMenuRemote#getActionsMenu()
	 */
	@Override
	public List<ActionMenu> getActionsNotAssigned() throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT action ");
		query.append("FROM ActionMenu action ");
		query.append("WHERE NOT EXISTS");
		query.append("	(SELECT menu.action");
		query.append("	FROM Menu menu");
		query.append("	WHERE action.id = menu.action.id");
		query.append("	AND menu.status = :STATUS) ");
		query.append("AND action.status = :STATUS ");
		query.append("ORDER BY action.name ASC ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the list of actions of menu", e);
			throw e;
		}		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}

}
