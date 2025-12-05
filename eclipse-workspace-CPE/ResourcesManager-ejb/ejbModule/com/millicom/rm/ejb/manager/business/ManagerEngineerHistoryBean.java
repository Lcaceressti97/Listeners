package com.millicom.rm.ejb.manager.business;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.web.DataQueryPage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.entity.business.EngineerHistory;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.manager.business.IEngineerHistoryRemote;

/**
 * @author jdsoto@stefanini.com
 *
 */

@Stateless(mappedName = "ManagerEngineerHistoryBean")
public class ManagerEngineerHistoryBean extends ManagerPersistence<EngineerHistory> implements IEngineerHistoryRemote {

	/**
	 * 
	 */

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerEngineerBean.class);

	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	EntityManager em;

	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	@Override
    public EngineerHistory insertEngineerHistory(EngineerHistory engineerHistory) {

		em.persist(engineerHistory);
       	
       	return engineerHistory;
       	
       	
    }

	@Override
	public void updateEngineerHistory(EngineerHistory engineerHistory) {
		em.merge(engineerHistory);
	}

	@Override
	public void deleteEngineerHistory(EngineerHistory engineerHistory) {
		Long engineerHistoryId = engineerHistory.getId();
		EngineerHistory engineerHis = em.find(EngineerHistory.class, engineerHistoryId);
		em.remove(engineerHis);

	}

	@Override
	public List<EngineerHistory> getEnginnerHistoryData(Engineer engineer) {
		List<EngineerHistory> engineerHistoryD = em
				.createQuery("select r from EngineerHistory r where r.engineerId = :engineerId order by r.id desc")
				.setParameter("engineerId", engineer).getResultList();
		if (engineerHistoryD != null && !engineerHistoryD.isEmpty()) {
			return engineerHistoryD;
		} else {
			return new ArrayList<EngineerHistory>();
		}

	}

	public User getUser(String username) {
		return (User) em.createQuery("select u from User u where u.username = :username")
				.setParameter("username", username).getSingleResult();

	}

	@Override
	public DataQueryPage<EngineerHistory> getDataPage(Map<String, Object> queryParams, List<String> restrictions,
			List<DataSortField> sortFields, Integer firstResult, Integer pageSize, Boolean allRecords) {

		return super.getDataPage(queryParams, restrictions, sortFields, firstResult, pageSize, allRecords);
	}
}
