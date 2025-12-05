/**
 * PluginData.java
 * Common
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.jdbc.entities;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * PluginData.
 * 
 * Class type data transfer object, for the project Gateway Plugin.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 26/01/2015 14:44:09 2015
 */
public class PluginData extends EntityBase<PluginData> {

	/** The Constant SELECT_STATEMENT. */
	public static final String SELECT_STATEMENT = "SELECT pi.POLICY_INSTANCE_ID,p.POLICY_ID,pi.NAME as INSTANCE_NAME,p.NAME as POLICY_NAME ,p.JNDI,p.ALLORNOT FROM PRODUCT_POLICY_INSTANCE ppi  LEFT JOIN POLICY_INSTANCE pi ON ppi.POLICY_INSTANCE_ID = pi.POLICY_INSTANCE_ID LEFT JOIN POLICY p ON pi.POLICY_ID = p.POLICY_ID WHERE ppi.PRODUCT_ID = ? AND CURRENT_TIMESTAMP BETWEEN ppi.START_DATE_TIME AND ppi.END_DATE_TIME AND (ppi.ORDER_TYPE IS NULL OR ppi.ORDER_TYPE = ? ) ORDER BY ppi.PRIORITY asc"; 

	/** Attribute that determine instanceId. */
	private Long instanceId;
	
	/** Attribute that determine instanceName. */
	private String instanceName;

	/** Attribute that determine policyId. */
	private Long policyId;

	/** Attribute that determine policyName. */
	private String policyName;

	/** Attribute that determine jndi. */
	private String jndi;
	
	/** The all or nothing. */
	private int allOrNothing ; 
	
	
	/**
	 * Instantiates a new plugin data.
	 */
	public PluginData(){
		
		
	}
	
	/**
	 * Instantiates a new product.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public PluginData(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}



	/**
	 * Instantiates a new plugin data.
	 *
	 * @param instanceId the instance id
	 * @param instanceName            the instance name
	 * @param policyId the policy id
	 * @param policyName            the policy name
	 * @param jndi            the jndi
	 * @param allOrNothing the all or nothing
	 */
	public PluginData(final long instanceId, final String instanceName, final long policyId, final String policyName, final String jndi,final int allOrNothing) {
		super();
		this.instanceId = instanceId;
		this.instanceName = instanceName;
		this.policyId = policyId;
		this.policyName = policyName;
		this.jndi = jndi;
		this.allOrNothing = allOrNothing; 
	}

	/**
	 * Gets the instance name.
	 *
	 * @return the instanceName
	 */
	public String getInstanceName() {
		return instanceName;
	}

	/**
	 * Sets the instance name.
	 *
	 * @param instanceName
	 *            the instanceName to set
	 */
	public void setInstanceName(final String instanceName) {
		this.instanceName = instanceName;
	}
	
	/**
	 * Gets the policy id.
	 *
	 * @return the policyId
	 */
	public Long getPolicyId() {
		return policyId;
	}

	/**
	 * Sets the policy id.
	 *
	 * @param policyId            the policyId to set
	 */
	public void setPolicyId(final Long policyId) {
		this.policyId = policyId;
	}

	/**
	 * Gets the policy name.
	 *
	 * @return the policyName
	 */
	public String getPolicyName() {
		return policyName;
	}

	/**
	 * Sets the policy name.
	 *
	 * @param policyName
	 *            the policyName to set
	 */
	public void setPolicyName(final String policyName) {
		this.policyName = policyName;
	}

	/**
	 * Gets the jndi.
	 *
	 * @return the jndi
	 */
	public String getJndi() {
		return jndi;
	}

	/**
	 * Sets the jndi.
	 *
	 * @param jndi
	 *            the jndi to set
	 */
	public void setJndi(final String jndi) {
		this.jndi = jndi;
	}

	/**
	 * Gets the instance id.
	 *
	 * @return the instance id
	 */
	public Long getInstanceId() {
		return instanceId;
	}

	/**
	 * Sets the instance id.
	 *
	 * @param instanceId the new instance id
	 */
	public void setInstanceId(final Long instanceId) {
		this.instanceId = instanceId;
	}

	/**
	 * Gets the all or nothing.
	 *
	 * @return the all or nothing
	 */
	public int getAllOrNothing() {
		return allOrNothing;
	}

	/**
	 * Sets the all or nothing.
	 *
	 * @param allOrNothing the new all or nothing
	 */
	public void setAllOrNothing(final int allOrNothing) {
		this.allOrNothing = allOrNothing;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<PluginData> fillList(final ResultSet resultSet) throws PersistenceException {
		final ArrayList<PluginData> result = new ArrayList<PluginData>();

		try {
			while (resultSet.next()) {
				final PluginData pluginData = new PluginData();
				pluginData.setInstanceId(resultSet.getLong("POLICY_INSTANCE_ID"));
				pluginData.setInstanceName(resultSet.getString("INSTANCE_NAME"));
				pluginData.setPolicyId(resultSet.getLong("POLICY_ID"));
				pluginData.setPolicyName(resultSet.getString("POLICY_NAME"));
				pluginData.setJndi(resultSet.getString("JNDI"));
				pluginData.setAllOrNothing(resultSet.getInt("ALLORNOT"));
				result.add(pluginData);
				}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}



}
