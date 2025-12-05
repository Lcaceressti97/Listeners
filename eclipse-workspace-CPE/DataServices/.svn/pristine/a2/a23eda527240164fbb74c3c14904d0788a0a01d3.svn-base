package hn.com.tigo.josm.jdbc.entities;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;



/**
 * The persistent class for the POLICY database table.
 * 
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 05-18-2015 09:23:59 AM 2015
 */
public class Policy extends EntityBase<Policy> implements Serializable {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The policy id. */
	private long policyId;

	/** The jndi. */
	private String jndi;

	/** The name. */
	private String name;

	/** The oll or nothing. */
	private int allOrNothing;

	/** The policy instances. */
	private List<PolicyInstance> policyInstances;

	/**
	 * Instantiates a new policy.
	 */
	public Policy() {
	}

	/**
	 * Instantiates a new policy.
	 * 
	 * @param sessionBase
	 *            the session base
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public Policy(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	/**
	 * Gets the policy id.
	 * 
	 * @return the policy id
	 */
	public long getPolicyId() {
		return this.policyId;
	}

	/**
	 * Sets the policy id.
	 * 
	 * @param policyId
	 *            the new policy id
	 */
	public void setPolicyId(final long policyId) {
		this.policyId = policyId;
	}

	/**
	 * Gets the jndi.
	 * 
	 * @return the jndi
	 */
	public String getJndi() {
		return this.jndi;
	}

	/**
	 * Sets the jndi.
	 * 
	 * @param jndi
	 *            the new jndi
	 */
	public void setJndi(final String jndi) {
		this.jndi = jndi;
	}

	/**
	 * Gets the name.
	 * 
	 * @return the name
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * Sets the name.
	 * 
	 * @param name
	 *            the new name
	 */
	public void setName(final String name) {
		this.name = name;
	}

	/**
	 * Gets the policy instances.
	 * 
	 * @return the policy instances
	 */
	public List<PolicyInstance> getPolicyInstances() {
		return this.policyInstances;
	}

	/**
	 * Sets the policy instances.
	 * 
	 * @param policyInstances
	 *            the new policy instances
	 */
	public void setPolicyInstances(final List<PolicyInstance> policyInstances) {
		this.policyInstances = policyInstances;
	}


	/**
	 * Gets the oll or nothing.
	 * 
	 * @return the oll or nothing
	 */
	public int getOllOrNothing() {
		return allOrNothing;
	}

	/**
	 * Sets the oll or nothing.
	 * 
	 * @param ollOrNothing
	 *            the new oll or nothing
	 */
	public void setOllOrNothing(final int ollOrNothing) {
		this.allOrNothing = ollOrNothing;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<Policy> fillList(final ResultSet resultSet) throws PersistenceException {
		
		final List<Policy> result = new ArrayList<Policy>();

		try {
			while (resultSet.next()) {
				final Policy policy = new Policy();
				policy.setPolicyId(resultSet.getLong("POLICY_ID"));
				policy.setName(resultSet.getString("NAME"));
				policy.setJndi(resultSet.getString("JNDI"));				
				policy.setOllOrNothing(resultSet.getInt("ALLORNOT"));
				result.add(policy);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}

}
