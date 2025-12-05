package com.millicom.rm.ejb.manager.audit;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.audit.ClassConfigAudit;
import com.millicom.rm.interfaces.manager.audit.IManagerClassConfigAuditRemote;

/**
 * 
 * @author gquinones
 *
 */
@Stateless(mappedName = "managerClassConfigAuditBean")
public class ManagerClassConfigAuditBean extends ManagerPersistence<ClassConfigAudit> implements IManagerClassConfigAuditRemote{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	 /**
     * 
     */
    private static final RMLogger logger = RMLoggerFactory.getLogger(ManagerClassConfigAuditBean.class);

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
	 * @see com.millicom.rm.interfaces.manager.audit.IManagerClassConfigAuditRemote#getClassConfigAudit(java.lang.String)
	 */
	public ClassConfigAudit getClassConfigAudit(String className) throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT cca ");
		query.append("FROM  ClassConfigAudit cca ");
		query.append("WHERE cca.status = :STATUS ");
		query.append("AND cca.classEntity = :CLASS_ENTITY ");

		try {
			//TODO optimizar esto con una caché
			return (ClassConfigAudit)em.createQuery(query.toString())
			.setParameter("STATUS", EnumStatus.ACTIVE)
			.setParameter("CLASS_ENTITY", className)
			.setMaxResults(1)
			.getSingleResult();
			
		} catch (NoResultException e) {
			return null;
		}		
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.audit.IManagerClassConfigAuditRemote#getClassConfigAuditAssigned()
	 */
	public List<ClassConfigAudit> getClassConfigAuditAssigned() throws BasePersistenceException {

		StringBuilder query = new StringBuilder();
		query.append("SELECT ca.entity ");
		query.append("FROM ConfigurationAudit ca ");
		query.append("WHERE ca.status = :STATUS ");
		query.append("AND ca.entity.id IS NOT NULL ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		
		try {
			
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException e) {
			logger.error("Error getting the class to audit", e);
			throw e;
		}
	}
	
}
