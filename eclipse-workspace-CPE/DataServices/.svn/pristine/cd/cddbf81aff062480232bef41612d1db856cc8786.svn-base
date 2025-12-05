/**
 * ProductPolicyInstance.java
 * JOSM-jpa
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.jdbc.entities;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.io.Serializable;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * The persistent class for the PRODUCT_POLICY_INSTANCE database table.
 * 
 * @author Harold Castillo
 * @version 1.0
 * @since 26/01/2015 11:27:29 AM 2015
 */
public class ProductPolicyInstance extends EntityBase<ProductPolicyInstance> implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine productPolicyInstanceId. */
	private long productPolicyInstanceId;

	/** Attribute that determine endDateTime. */
	private Timestamp endDateTime;

	/** Attribute that determine priority. */
	private String priority;

	/** Attribute that determine startDateTime. */
	private Timestamp startDateTime;

	/** The order type. */
	private String orderType;

	/** The error code. */
	private int errorCode;
	
	/** The product id. */
	private long productId;
	
	/** The product name. */
	private String productName;
	
	/** the policy instance id. */
	private long policyInstanceId;
	
	/** the policy instance name. */
	private String policyInstanceName;

	
	/**
	 * Instantiates a new product policy instance.
	 */
	public ProductPolicyInstance() {
	}
	
	/**
	 * Instantiates a new product policy instance.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public ProductPolicyInstance(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	/**
	 * Gets the product policy instance id.
	 * 
	 * @return the product policy instance id
	 */
	public long getProductPolicyInstanceId() {
		return this.productPolicyInstanceId;
	}

	/**
	 * Sets the product policy instance id.
	 * 
	 * @param productPolicyInstanceId
	 *            the new product policy instance id
	 */
	public void setProductPolicyInstanceId(final long productPolicyInstanceId) {
		this.productPolicyInstanceId = productPolicyInstanceId;
	}

	/**
	 * Gets the end date time.
	 * 
	 * @return the end date time
	 */
	public Timestamp getEndDateTime() {
		return this.endDateTime;
	}

	/**
	 * Sets the end date time.
	 * 
	 * @param endDateTime
	 *            the new end date time
	 */
	public void setEndDateTime(final Timestamp endDateTime) {
		this.endDateTime = endDateTime;
	}

	/**
	 * Gets the priority.
	 * 
	 * @return the priority
	 */
	public String getPriority() {
		return this.priority;
	}

	/**
	 * Sets the priority.
	 * 
	 * @param priority
	 *            the new priority
	 */
	public void setPriority(final String priority) {
		this.priority = priority;
	}

	/**
	 * Gets the start date time.
	 * 
	 * @return the start date time
	 */
	public Timestamp getStartDateTime() {
		return this.startDateTime;
	}

	/**
	 * Sets the start date time.
	 * 
	 * @param startDateTime
	 *            the new start date time
	 */
	public void setStartDateTime(final Timestamp startDateTime) {
		this.startDateTime = startDateTime;
	}

	/**
	 * Gets the order type.
	 * 
	 * @return the orderType
	 */
	public String getOrderType() {
		return orderType;
	}

	/**
	 * Sets the order type.
	 * 
	 * @param orderType
	 *            the orderType to set
	 */
	public void setOrderType(final String orderType) {
		this.orderType = orderType;
	}

	/**
	 * Gets the error code.
	 * 
	 * @return the error code
	 */
	public int getErrorCode() {
		return errorCode;
	}

	/**
	 * Sets the error code.
	 * 
	 * @param errorCode
	 *            the new error code
	 */
	public void setErrorCode(final int errorCode) {
		this.errorCode = errorCode;
	}

	/**
	 * Gets the product id.
	 * @return the productId
	 */
	public long getProductId() {
		return productId;
	}

	/**
	 * Sets the product id.
	 * @param productId the productId to set
	 */
	public void setProductId(final long productId) {
		this.productId = productId;
	}

	/**
	 * Gets the product name.
	 * @return the productName
	 */
	public String getProductName() {
		return productName;
	}

	/**
	 * Sets the product name.
	 * @param productName the productName to set
	 */
	public void setProductName(final String productName) {
		this.productName = productName;
	}

	/**
	 * @return the policyInstanceId
	 */
	public long getPolicyInstanceId() {
		return policyInstanceId;
	}

	/**
	 * @param policyInstanceId the policyInstanceId to set
	 */
	public void setPolicyInstanceId(final long policyInstanceId) {
		this.policyInstanceId = policyInstanceId;
	}

	/**
	 * Gets the policy instance name.
	 * @return the policyInstanceName
	 */
	public String getPolicyInstanceName() {
		return policyInstanceName;
	}

	/**
	 * Sets the policy instance name.
	 * @param policyInstanceName the policyInstanceName to set
	 */
	public void setPolicyInstanceName(final String policyInstanceName) {
		this.policyInstanceName = policyInstanceName;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<ProductPolicyInstance> fillList(final ResultSet resultSet) throws PersistenceException {
		final List<ProductPolicyInstance> result = new ArrayList<ProductPolicyInstance>();

		try {
			while (resultSet.next()) {
				final ProductPolicyInstance productPolicyInstance = new ProductPolicyInstance();
				productPolicyInstance.setProductPolicyInstanceId(resultSet.getLong("PRODUCT_POLICY_INSTANCE_ID"));
				productPolicyInstance.setProductId(resultSet.getLong("PRODUCT_ID"));
				productPolicyInstance.setProductName(resultSet.getString("PRODUCT_NAME"));
				productPolicyInstance.setPolicyInstanceId(resultSet.getLong("POLICY_INSTANCE_ID"));
				productPolicyInstance.setPolicyInstanceName(resultSet.getString("POLICY_INSTANCE_NAME"));
				productPolicyInstance.setStartDateTime(resultSet.getTimestamp("START_DATE_TIME"));
				productPolicyInstance.setEndDateTime(resultSet.getTimestamp("END_DATE_TIME"));
				productPolicyInstance.setPriority(resultSet.getString("PRIORITY"));
				productPolicyInstance.setOrderType(resultSet.getString("ORDER_TYPE"));
				result.add(productPolicyInstance);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}
	
	


}