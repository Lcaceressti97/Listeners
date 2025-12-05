package com.millicom.rm.ejb.manager.audit;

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
import com.millicom.rm.entity.audit.ClassConfigAudit;
import com.millicom.rm.entity.audit.ConfigurationAudit;
import com.millicom.rm.interfaces.manager.audit.IManagerConfigAuditRemote;

/**
 * 
 * @author gquinones
 *
 */
@Stateless(mappedName = "managerConfigAuditBean")
public class ManagerConfigAuditBean extends ManagerPersistence<ConfigurationAudit> implements IManagerConfigAuditRemote{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
     * 
     */
    private static final RMLogger logger = RMLoggerFactory.getLogger(ManagerConfigAuditBean.class);

	/**
	 * 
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
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.audit.IManagerConfigAuditRemote#isEnableAudit(com.millicom.rm.entity.audit.ClassConfigAudit)
	 */
	public Boolean isEnableAudit(ClassConfigAudit classConfigAudit) throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT ca ");
		query.append("FROM  ConfigurationAudit ca ");
		query.append("WHERE ca.status = :STATUS ");
		query.append("AND ca.entity.id = :CLASS_CONFIG_ID ");
		query.append("AND ca.enableAudit = :ENABLE_AUDIT ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("CLASS_CONFIG_ID", classConfigAudit.getId());
		params.put("ENABLE_AUDIT", Boolean.TRUE);

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the configuration audit of the entity: "+classConfigAudit.getClassEntity(), e);
			throw e;
		}		
	}

}
