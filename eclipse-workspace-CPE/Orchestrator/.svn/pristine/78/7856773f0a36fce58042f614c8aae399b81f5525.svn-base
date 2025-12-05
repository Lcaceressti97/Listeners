/**
 * GatewayTestHelper.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.test;



import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 * OrchestratorJpaTestHelper.
 *
 * @author Alexis Berrio
 * @version 1.0
 * @since 12/12/2014 10:54:00 AM 2014
 */
@Stateless
public class OrchestratorJpaTestHelper {
	
	/** Attribute that determine em. */
	@PersistenceContext(unitName = "JOSM-jpa")
	private EntityManager em;

	/**
	 * Instantiates a new orchestrator jpa test helper.
	 */
	public OrchestratorJpaTestHelper(){
	}
	
	/**
	 * Merge.
	 *
	 * @param <T>
	 *            the generic type
	 * @param val
	 *            the val
	 * @return the t
	 */
	public <T> T merge(final T val) {
		final T ret = em.merge(val);
		return ret;
	}

	/**
	 * Persist.
	 *
	 * @param <T>
	 *            the generic type
	 * @param val
	 *            the val
	 */
	public <T> void persist(final T val) {
		em.persist(val);
	}

	/**
	 * Removes the.
	 *
	 * @param <T>
	 *            the generic type
	 * @param val
	 *            the val
	 */
	public <T> void remove(final T val) {
		final T ret = em.merge(val);
		em.remove(ret);
	}

	/**
	 * Find.
	 *
	 * @param <T>
	 *            the generic type
	 * @param classType
	 *            the class type
	 * @param id
	 *            the id
	 * @return the t
	 */
	public <T> T find(final Class<T> classType, final Serializable id) {
		return em.find(classType, id);
	}

	/**
	 * Execute native query.
	 *
	 * @param sqlScript
	 *            the sql script
	 */
	public void executeNativeQuery(final String sqlScript) {

		final Query q = em.createNativeQuery("BEGIN " + sqlScript + " END;");
		q.executeUpdate();

	}

	/**
	 * Find by named query.
	 *
	 * @param namedQueryName the named query name
	 * @return the list
	 */
	@SuppressWarnings("rawtypes")
	public List findByNamedQuery(final String namedQueryName) {
		return this.em.createNamedQuery(namedQueryName).getResultList();
	}

	/**
	 * Find by named query.
	 *
	 * @param namedQueryName the named query name
	 * @param parameters the parameters
	 * @return the list
	 */
	@SuppressWarnings("rawtypes")
	public List findByNamedQuery(final String namedQueryName,
			final Map<String, Object> parameters) {
		final Set<Entry<String, Object>> rawParameters = parameters.entrySet();
		final Query query = this.em.createNamedQuery(namedQueryName);
		for (Entry<String, Object> entry : rawParameters) {
			query.setParameter(entry.getKey(), entry.getValue());
		}
		return query.getResultList();
	}

}
