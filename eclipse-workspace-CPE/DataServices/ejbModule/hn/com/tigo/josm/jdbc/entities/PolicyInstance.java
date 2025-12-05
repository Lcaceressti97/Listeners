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
 * The persistent class for the POLICY_INSTANCE database table.
 * 
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 22/02/2016 11:15:44 AM 2016
 */
public class PolicyInstance extends EntityBase<PolicyInstance> implements Serializable {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The policy instance id. */
	private long policyInstanceId;

	/** The name. */
	private String name;

	/** The policy id. */
	private long  idpolicy;
	
	/** the policy name. */
	private String namePolicy;
	
	/**
	 * Instantiates a new policy instance.
	 */
	public PolicyInstance() {
	}

	/**
	 * Instantiates a new policy instance.
	 * 
	 * @param sessionBase
	 *            the session base
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public PolicyInstance(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}
	
	/**
	 * @return the idpolicy
	 */
	public long getIdpolicy() {
		return idpolicy;
	}
	
	

	/**
	 * @param idpolicy the idpolicy to set
	 */
	public void setIdpolicy(final long idpolicy) {
		this.idpolicy = idpolicy;
	}

	/**
	 * Gets the name of the policy.
	 * @return the namePolicy
	 */
	public String getNamePolicy() {
		return namePolicy;
	}

	/**
	 * Sets the name of the policy.
	 * @param namePolicy the namePolicy to set
	 */
	public void setNamePolicy(final String namePolicy) {
		this.namePolicy = namePolicy;
	}	

	/**
	 * Gets the policy instance id.
	 * 
	 * @return the policy instance id
	 */
	public long getPolicyInstanceId() {
		return this.policyInstanceId;
	}

	/**
	 * Sets the policy instance id.
	 * 
	 * @param policyInstanceId
	 *            the new policy instance id
	 */
	public void setPolicyInstanceId(final long policyInstanceId) {
		this.policyInstanceId = policyInstanceId;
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



	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<PolicyInstance> fillList(final ResultSet resultSet) throws PersistenceException {

		final List<PolicyInstance> result = new ArrayList<PolicyInstance>();

		try {
			while (resultSet.next()) {
				final PolicyInstance policyInstance = new PolicyInstance();
				policyInstance.setPolicyInstanceId(resultSet.getLong("POLICY_INSTANCE_ID"));
				policyInstance.setName(resultSet.getString("NAME"));
				policyInstance.setIdpolicy(resultSet.getLong("POLICY_ID"));
				policyInstance.setNamePolicy(resultSet.getString("POLICY_NAME"));
				result.add(policyInstance);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}

}
