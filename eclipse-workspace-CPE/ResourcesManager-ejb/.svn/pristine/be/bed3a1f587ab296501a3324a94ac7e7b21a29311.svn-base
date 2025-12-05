package com.millicom.rm.ejb.manager.sync;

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
import com.millicom.rm.ejb.manager.security.ManagerMenuBean;
import com.millicom.rm.entity.sync.ServiceParamSync;
import com.millicom.rm.interfaces.manager.sync.IManagerServiceParamSyncRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "managerServiceParamSyncBean")
public class ManagerServiceParamSyncBean extends ManagerPersistence<ServiceParamSync> implements IManagerServiceParamSyncRemote {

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
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.sync.IManagerServiceParamSyncRemote#getParamsByServiceSync(java.lang.Long)
	 */
	@Override
	public List<ServiceParamSync> getListServiceParamsSync(Long idServiceSync) throws BasePersistenceException {
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT sps ");
		query.append("FROM ServiceParamSync sps ");
		query.append("WHERE sps.status = :STATUS ");
		query.append("AND sps.serviceSync.id = :ID_SERVICE_SYNC ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("ID_SERVICE_SYNC", idServiceSync);

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the list of service params", e);
			throw e;
		}		
	}
}
