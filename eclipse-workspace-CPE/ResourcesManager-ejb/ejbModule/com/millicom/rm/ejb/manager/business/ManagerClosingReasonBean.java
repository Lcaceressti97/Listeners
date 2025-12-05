package com.millicom.rm.ejb.manager.business;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumClosingReasonType;
import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.web.DataQueryPage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.ClosingReason;
import com.millicom.rm.entity.business.ClosingReasonType;
import com.millicom.rm.interfaces.manager.business.IManagerClosingReasonRemote;

/**
 * 
 * @author stefanini
 *
 */
@Stateless(mappedName = "managerClosingReasonBean")
public class ManagerClosingReasonBean extends ManagerPersistence<ClosingReason>
		implements IManagerClosingReasonRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerClosingReasonBean.class);

	/**
	 * The em attribute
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
	 * com.millicom.rm.interfaces.business.managers.IManagerClosingReasonRemote
	 * #existName(com.millicom.rm.entity.business.ClosingReason)
	 */
	@Override
	public Boolean existName(ClosingReason closingReason)
			throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT closingReason ");
		query.append("FROM ClosingReason closingReason ");
		query.append("WHERE closingReason.name = :CLOSING_REASON_NAME ");
		query.append("AND closingReason.type.id = :CLOSING_REASON_TYPE ");
		query.append("AND closingReason.status = :STATUS ");

		if (closingReason.getId() != null) {
			query.append("AND closingReason.id <> :CLOSING_REASON_ID ");
		}

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("CLOSING_REASON_NAME", closingReason.getName());
		params.put("CLOSING_REASON_TYPE", closingReason.getType().getId());
		params.put("STATUS", EnumStatus.ACTIVE);

		if (closingReason.getId() != null) {
			params.put("CLOSING_REASON_ID", closingReason.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params) != null;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the closingReason existName(" + closingReason + ")",
					ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerClosingReasonRemote#getClosinReasonByType(com.millicom.rm.api.enums.EnumClosingReasonType)
	 */
	@Override
	public List<ClosingReason> getClosinReasonByType(EnumClosingReasonType type) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT closingReason ");
		query.append("FROM ClosingReason closingReason ");
		query.append("WHERE closingReason.type.id = :TYPE ");
		query.append("AND closingReason.status = :STATUS ");
		query.append("ORDER BY LOWER(closingReason.name) ASC ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("TYPE", type.getType());
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);

		} catch (BasePersistenceException ex) {
			logger.error("Error getting the closing reasons getClosinReasonByType()", ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerClosingReasonRemote
	 * #synchronizeData(com.millicom.rm.entity.business.ClosingReason,
	 * com.millicom.rm.entity.business.ClosingReason)
	 */
	@Override
	public void synchronizeData(ClosingReason newReason, ClosingReason oldReason) {
		
		boolean isSameData = true;
		
		if(oldReason.getRevision() == null || oldReason.getRevision().intValue() != newReason.getRevision().intValue()){
			isSameData = false;
		}
		
		newReason.setDescription(oldReason.getDescription());
		
		if (!newReason.getName().equals(oldReason.getName())) {
			isSameData = false;
		}
		
		if (newReason.getKey().longValue() != oldReason.getKey().longValue()) {
			isSameData = false;
		}
		
		if(newReason.getParentTaskType() != null && oldReason.getParentTaskType() != null){
			if(newReason.getParentTaskType().equals(oldReason.getParentTaskType())){
				isSameData = false;
			}
		}
		
		if((oldReason.getParentTaskType() == null && newReason.getParentTaskType() != null) || 
				(newReason.getParentTaskType() == null && oldReason.getParentTaskType() != null)){
			isSameData = false;
		}
		
		if(!oldReason.getType().equals(newReason.getType())){
			isSameData = false;
		}
		
		if (!isSameData) {
			try {
				newReason.setVersion(oldReason.getVersion());
				update(newReason);
			} catch (BasePersistenceException e) {
				logger.error(
						"Error updating the ClosingReason in the synchronization process",
						e);
			} catch (Exception e) {
				logger.error(
						"Error updating the ClosingReason in the synchronization process",
						e);
			}
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerClosingReasonRemote
	 * #getClosingReasonByName(java.lang.String,
	 * com.millicom.rm.entity.business.ClosingReasonType)
	 */
	@Override
	public ClosingReason getClosingReasonByNameAndType(String name,
			ClosingReasonType type) throws BasePersistenceException {
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT closingReason ");
		query.append("FROM ClosingReason closingReason ");
		query.append("WHERE closingReason.type.id = :TYPE ");
		query.append("AND closingReason.status = :STATUS ");
		query.append("AND closingReason.name = :NAME ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("TYPE", type.getId());
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("NAME", name);

		try {
			
			return (ClosingReason) em.createQuery(query.toString())
			.setParameter("TYPE", type.getId())
			.setParameter("STATUS", EnumStatus.ACTIVE)
			.setParameter("NAME", name)
			.setMaxResults(1)
			.getSingleResult();

		} catch (Exception ex) {
			logger.debug("Error on find '"+name+"' "+type.getId());
			logger.warn("Error getting the closing reasons getClosingReasonByNameAndType()", ex);
			throw new BasePersistenceException("Error getting the closing reasons getClosingReasonByNameAndType()", ex);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#getDataPage(java.util.Map,
	 * java.util.List, java.util.List, java.lang.Integer, java.lang.Integer)
	 */
	@Override
	public DataQueryPage<ClosingReason> getDataPage(Map<String, Object> queryParams, List<String> restrictions,
			List<DataSortField> sortFields, Integer firstResult, Integer pageSize,Boolean fullRecords) {		
		sortFields = new ArrayList<DataSortField>();
		DataSortField dsf = new DataSortField();
		dsf.setName("name");
		dsf.setSortAsc(Boolean.TRUE);
		sortFields.add(dsf);
		DataQueryPage<ClosingReason> registers = super.loadDataPage(queryParams, restrictions, sortFields, firstResult, pageSize,fullRecords); 
		
		
		return registers;
	}
}
