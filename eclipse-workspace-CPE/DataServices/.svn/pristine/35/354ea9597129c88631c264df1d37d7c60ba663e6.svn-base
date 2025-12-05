package hn.com.tigo.josm.jdbc.entities;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.Date;
import java.util.List;

/**
 * The persistent class for the SUBSCRIPTION_PROFILE database table.
 *
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 22/02/2016 11:25:14 AM 2016
 */
public class SubscriptionProfile  extends EntityBase<SubscriptionProfile>  implements Serializable {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The expire date. */
	private Date expireDate;

	/** The last execute date. */
	private Date lastExecuteDate;

	/** The product description. */
	private String productDescription;

	/** The product family. */
	private String productFamily;

	/** The product family product family. */
	private String productFamilyProductFamily;

	/** The product name. */
	private String productName;
	
	/** The rental period. */
	private String rentalPeriod;

	/** The subscriber. */
	private String subscriber;

	/**
	 * Instantiates a new subscription profile.
	 */
	public SubscriptionProfile() {
	}

	/**
	 * Instantiates a new subscription profile.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public SubscriptionProfile(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	/**
	 * Gets the expire date.
	 *
	 * @return the expire date
	 */
	public Date getExpireDate() {
		return this.expireDate;
	}

	/**
	 * Sets the expire date.
	 *
	 * @param expireDate the new expire date
	 */
	public void setExpireDate(final Date expireDate) {
		this.expireDate = expireDate;
	}

	/**
	 * Gets the last execute date.
	 *
	 * @return the last execute date
	 */
	public Date getLastExecuteDate() {
		return this.lastExecuteDate;
	}

	/**
	 * Sets the last execute date.
	 *
	 * @param lastExecuteDate the new last execute date
	 */
	public void setLastExecuteDate(final Date lastExecuteDate) {
		this.lastExecuteDate = lastExecuteDate;
	}

	/**
	 * Gets the product description.
	 *
	 * @return the product description
	 */
	public String getProductDescription() {
		return this.productDescription;
	}

	/**
	 * Sets the product description.
	 *
	 * @param productDescription the new product description
	 */
	public void setProductDescription(final String productDescription) {
		this.productDescription = productDescription;
	}

	/**
	 * Gets the product family.
	 *
	 * @return the product family
	 */
	public String getProductFamily() {
		return this.productFamily;
	}

	/**
	 * Sets the product family.
	 *
	 * @param productFamily the new product family
	 */
	public void setProductFamily(final String productFamily) {
		this.productFamily = productFamily;
	}

	/**
	 * Gets the product family product family.
	 *
	 * @return the product family product family
	 */
	public String getProductFamilyProductFamily() {
		return this.productFamilyProductFamily;
	}

	/**
	 * Sets the product family product family.
	 *
	 * @param productFamilyProductFamily the new product family product family
	 */
	public void setProductFamilyProductFamily(final String productFamilyProductFamily) {
		this.productFamilyProductFamily = productFamilyProductFamily;
	}

	/**
	 * Gets the product name.
	 *
	 * @return the product name
	 */
	public String getProductName() {
		return this.productName;
	}

	/**
	 * Sets the product name.
	 *
	 * @param productName the new product name
	 */
	public void setProductName(final String productName) {
		this.productName = productName;
	}

	/**
	 * Gets the rental period.
	 *
	 * @return the rental period
	 */
	public String getRentalPeriod() {
		return this.rentalPeriod;
	}

	/**
	 * Sets the rental period.
	 *
	 * @param rentalPeriod the new rental period
	 */
	public void setRentalPeriod(final String rentalPeriod) {
		this.rentalPeriod = rentalPeriod;
	}

	/**
	 * Gets the subscriber.
	 *
	 * @return the subscriber
	 */
	public String getSubscriber() {
		return this.subscriber;
	}

	/**
	 * Sets the subscriber.
	 *
	 * @param subscriber the new subscriber
	 */
	public void setSubscriber(final String subscriber) {
		this.subscriber = subscriber;
	}



	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<SubscriptionProfile> fillList(final ResultSet resultSet) throws PersistenceException {
		return null;
	}

}
