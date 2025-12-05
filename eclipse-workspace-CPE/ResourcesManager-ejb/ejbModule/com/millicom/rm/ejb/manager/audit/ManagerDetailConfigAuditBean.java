package com.millicom.rm.ejb.manager.audit;

import java.util.ArrayList;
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
import com.millicom.rm.entity.audit.ClassConfigAudit;
import com.millicom.rm.entity.audit.DetailConfigAudit;
import com.millicom.rm.interfaces.manager.audit.IManagerDetailConfigAuditRemote;

/**
 * 
 * @author gquinones
 *
 */
@Stateless(mappedName = "managerDetailConfigAuditBean")
public class ManagerDetailConfigAuditBean extends ManagerPersistence<DetailConfigAudit> implements
		IManagerDetailConfigAuditRemote {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
     * 
     */
	private static final RMLogger logger = RMLoggerFactory.getLogger(ManagerDetailConfigAuditBean.class);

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

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.audit.IManagerDetailConfigAuditRemote
	 * #getClassConfigAudit(com.millicom.rm.entity.audit.ClassConfigAudit)
	 */
	@Override
	public List<String> getListFieldsAudit(ClassConfigAudit classConfigAudit) throws BasePersistenceException {

		List<String> listFieldsAudit = new ArrayList<String>();

		StringBuilder query = new StringBuilder();
		query.append("SELECT dca.fieldName ");
		query.append("FROM DetailConfigAudit dca ");
		query.append("WHERE dca.configurationAudit.entity.id = :CLASS_CONFIG_ID ");
		query.append("AND dca.configurationAudit.enableAudit = :ENABLE_AUDIT ");
		query.append("AND dca.enableAudit = :ENABLE_AUDIT ");
		query.append("AND dca.status = :STATUS ");
		query.append("ORDER BY dca.fieldName");

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("CLASS_CONFIG_ID", classConfigAudit.getId());
		params.put("ENABLE_AUDIT", Boolean.TRUE);
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			List<Object[]> result = resultList(EnumQueryType.QUERY_JPQL, query.toString(), params);

			for (int i = 0; i < result.size(); i++) {
				listFieldsAudit.add((String) (Object) result.get(i));
			}

			return listFieldsAudit;

		} catch (BasePersistenceException e) {
			logger.error("Error getting the list of fields for the audit of: " + classConfigAudit.getClassEntity(), e);
			throw e;
		}
	}

}
