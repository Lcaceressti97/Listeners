package com.millicom.rm.ejb.manager.business;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.NodeEventHistory;
import com.millicom.rm.interfaces.manager.business.IManagerNodeEventHistoryRemote;

@Stateless(mappedName = "managerEventNodeHistory")
public class ManagerEventNodeHistory extends ManagerPersistence<NodeEventHistory> implements IManagerNodeEventHistoryRemote{

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerEventNodeHistory.class);

	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	
	@Override
	public List<NodeEventHistory> getNodeEventHistoryListById(Long id) throws BasePersistenceException {
		
		StringBuilder query = new StringBuilder();

		query.append("SELECT neh ");
		query.append("FROM NodeEventHistory neh, Node n ");
		query.append("WHERE n.id = neh.node.id ");
		query.append("AND neh.node.id = :NODE_ID ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NODE_ID", id);
		
	try {
			System.out.println(query.toString());
			List<NodeEventHistory> nehList = getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
			return nehList;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the event history list with node id " + id, ex);
			throw ex;
		}
	}

}
