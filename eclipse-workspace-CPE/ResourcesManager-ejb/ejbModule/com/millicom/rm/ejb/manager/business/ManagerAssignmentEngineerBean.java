package com.millicom.rm.ejb.manager.business;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.Assignment;
import com.millicom.rm.entity.business.AssignmentEngineer;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.interfaces.manager.business.IManagerAssignmentEngineerRemote;

/**
 * Session Bean implementation class ManagerAssignmentEngineerBean
 */
@Stateless(mappedName = "managerAssignmentEngineerBean")
public class ManagerAssignmentEngineerBean extends
		ManagerPersistence<AssignmentEngineer> implements
		IManagerAssignmentEngineerRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerAssignmentEngineerBean.class);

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

	/**
	 * Default constructor.
	 */
	public ManagerAssignmentEngineerBean() {
		
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerAssignmentEngineerRemote
	 * #getAssignmentsByEngineer(java.util.List)
	 */
	@Override
	public List<Assignment> getAssignmentsByEngineer(List<Long> engineersId)
			throws BasePersistenceException {

		List<Assignment> assigments = new ArrayList<Assignment>();

		for (Long engineerId : engineersId) {
			List<Assignment> assigmentEngineers = getAssignmentsByEngineer(engineerId);
			if (assigmentEngineers != null && !assigmentEngineers.isEmpty()) {
				assigments.addAll(assigmentEngineers);
			}
		}

		return assigments;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerAssignmentEngineerRemote
	 * #getAssignmentsByEngineer(java.lang.Long)
	 */
	@Override
	public List<Assignment> getAssignmentsByEngineer(Long engineerId)
			throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT assignmentEngineer ");
		query.append("FROM AssignmentEngineer assignmentEngineer ");
		query.append("WHERE assignmentEngineer.engineer.id ");
		query.append("= :ENGINEER_ID ");
		query.append("AND assignmentEngineer.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("ENGINEER_ID", engineerId);
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			List<AssignmentEngineer> assignmentEngineers = getList(
					EnumQueryType.QUERY_JPQL, query.toString(), params);
			return getAssigmentsOfEngineer(assignmentEngineers);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the engineersby its provider", ex);
			throw ex;
		}

	}

	/**
	 * Gets the assignments of the engineer
	 * 
	 * @param assignmentEngineers
	 * @return
	 */
	private List<Assignment> getAssigmentsOfEngineer(
			List<AssignmentEngineer> assignmentEngineers) {

		if (assignmentEngineers != null && !assignmentEngineers.isEmpty()) {
			List<Assignment> assignments = new ArrayList<Assignment>();

			for (AssignmentEngineer ae : assignmentEngineers) {
				assignments.add(ae.getAssignment());
			}

			return assignments;
			
		} 
		
		return new ArrayList<Assignment>();
		

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerAssignmentEngineerRemote
	 * #getAssignmentsByEngineers(java.util.List)
	 */
	@Override
	public List<Assignment> getAssignmentsByEngineers(List<Engineer> engineers) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();
		
		List<Long> engineersId = getEngineersId(engineers);

		query.append("SELECT assignmentEngineer ");
		query.append("FROM AssignmentEngineer assignmentEngineer ");
		query.append("WHERE assignmentEngineer.engineer.id ");
		query.append("IN :ENGINEERS_ID ");
		query.append("AND assignmentEngineer.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("ENGINEERS_ID", engineersId);
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			List<AssignmentEngineer> assignmentEngineers = getList(
					EnumQueryType.QUERY_JPQL, query.toString(), params);
			return getAssigmentsOfEngineer(assignmentEngineers);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the engineersby its provider", ex);
			throw ex;
		}
	}

	private List<Long> getEngineersId(List<Engineer> engineers) {
		List<Long> engineersId = new ArrayList<Long>();
		for(Engineer eng : engineers){
			engineersId.add(eng.getId());
		}
		return engineersId;
	}

}
