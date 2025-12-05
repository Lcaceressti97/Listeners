package com.millicom.rm.ejb.manager.business;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.SupervisorProvider;
import com.millicom.rm.interfaces.manager.business.IManagerSupervisorProviderRemote;

/**
 * @author stefanini
 * 
 */
@Stateless(mappedName = "managerSupervisorProviderBean")
public class ManagerSupervisorProviderBean extends ManagerPersistence<SupervisorProvider> implements
		IManagerSupervisorProviderRemote {
	
	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerSupervisorProviderBean.class);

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

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerSupervisorProviderRemote#getAllProviders()
	 */
	@Override
	@SuppressWarnings("unchecked")
	public List<SupervisorProvider> getAllProviders() throws BasePersistenceException {
		List<SupervisorProvider> result = new ArrayList<SupervisorProvider>();
		List<Object[]> nativeResult = new ArrayList<Object[]>();
		
		StringBuilder query = new StringBuilder()
			.append(" SELECT rsp.id, rsp.supervisor_id, p.id, p.name ")
			.append(" FROM (SELECT p2.* FROM rm_provider p2 where p2.status = 'ACTIVE') p ")
			.append(" FULL OUTER JOIN (SELECT rsp2.* FROM rm_relation_sup_pro rsp2 WHERE rsp2.status = 'ACTIVE') rsp on p.id = rsp.provider_id ")
			.append(" WHERE (p.supervisor != 1 OR p.supervisor IS NULL) ")
			.append(" ORDER BY rsp.supervisor_id ");
		
		nativeResult = (List<Object[]>) em.createNativeQuery(query.toString()).getResultList();
		
		ListIterator<Object[]> i = nativeResult.listIterator();
		Object[] next;
		while(i.hasNext() && (next = i.next()) != null){
			Long id = next[0] != null ? ((BigDecimal) next[0]).longValue() : null;
			Long idSupervisor = next[1] != null ? ((BigDecimal) next[1]).longValue() : -1L;
			Long idProvider = ((BigDecimal) next[2]).longValue();
			String nameProvider = String.valueOf(next[3]);
			
			result.add(
					new SupervisorProvider(
							id,
							new Provider(idSupervisor),
							new Provider(idProvider, nameProvider)
						)
					);
		}
		
		return result;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerSupervisorProviderRemote#getSupervisorProvider(com.millicom.rm.entity.business.Provider, com.millicom.rm.entity.business.Provider)
	 */
	@Override
	public SupervisorProvider getSupervisorProvider(Provider supervisor, Provider provider) throws BasePersistenceException {
		String query = "SELECT sp FROM SupervisorProvider sp "
				+ " WHERE sp.supervisor = :SUPERVISOR AND sp.provider = :PROVIDER AND sp.status = :STATUS";
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("SUPERVISOR", supervisor);
		params.put("PROVIDER", provider);
		params.put("STATUS", EnumStatus.ACTIVE);
		
		return getElement(EnumQueryType.QUERY_JPQL, query, params);
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerSupervisorProviderRemote#getSupervisor(com.millicom.rm.entity.business.Provider)
	 */
	@Override
	public SupervisorProvider getSupervisor(Provider provider) throws BasePersistenceException {
		SupervisorProvider result = null;
		
		String query = "SELECT sp FROM SupervisorProvider sp "
				+ " WHERE sp.provider = :PROVIDER AND sp.status = :STATUS";
		
		Query q = em.createQuery(query)
				.setParameter("PROVIDER", provider)
				.setParameter("STATUS", EnumStatus.ACTIVE);
		
		try{
			result = (SupervisorProvider) q.getSingleResult();
		} catch (NoResultException nrex) {
			logger.error("Error, not result", nrex);
			return null;
		} catch (NonUniqueResultException nurex) {
			logger.warn("It found more than one record with the criteria provided.", nurex);
			throw new BasePersistenceException("Inconsistent data: More than one relationship with supervisor "
					+ ReflectionUtil.getTypeSuperClass(this) + ".", nurex);
		} catch (Exception ex) {
			logger.error("Error: "+ex.getMessage()+"'", ex);
			throw new BasePersistenceException("Unable to perform the query on the entity "
					+ ReflectionUtil.getTypeSuperClass(this) + ".", ex);
		}
		
		return result;
	}

}
