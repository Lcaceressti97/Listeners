package hn.com.tigo.josm.orchestrator.ms.driver.entities;

import java.io.Serializable;
import java.util.Date;

import com.datastax.driver.mapping.annotations.Column;
import com.datastax.driver.mapping.annotations.Table;

import hn.com.tigo.cpe.cassandra.common.ConnectionManager;
import hn.com.tigo.cpe.cassandra.dao.EntityBase;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;

/**
 * This class has the attributes for the subscriber profile unique table in the database.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 16/07/2018 09:21:32 AM 2018
 */
@Table(keyspace = MasterStatusConstants.KEY_SPACE, name = MasterStatusConstants.TABLE_SUBSCRIBER_PROFILE_UNIQUE)
public class SubscriberProfileUniqueEntity extends EntityBase<SubscriberProfileUniqueEntity> implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine subscriberNumber. */
	@Column(name = "subscriber_number")
	private long subscriberNumber;

	/** Attribute that determine registerDate. */
	@Column(name = "register_date")
	private Date registerDate;

	/** Attribute that determine profileType. */
	@Column(name = "profile_type")
	private String profileType;

	/** Attribute that determine profile. */
	@Column(name = "profile")
	private String profile;

	/** Attribute that determine attribute. */
	@Column(name = "attribute")
	private String attribute;

	/** Attribute that determine value. */
	@Column(name = "value")
	private String value;

	/** Attribute that determine comments. */
	@Column(name = "comments")
	private String comments;

	/** Attribute that determine transactionId. */
	@Column(name = "transaction_id")
	private String transactionId;

	/**
	 * Instantiates a new subscriber profile unique entity.
	 */
	public SubscriberProfileUniqueEntity() {
		super();
	}

	/**
	 * Instantiates a new subscriber profile unique entity.
	 *
	 * @param connectionManager
	 *            the connection manager
	 */
	public SubscriberProfileUniqueEntity(final ConnectionManager connectionManager) {
		super(connectionManager, SubscriberProfileUniqueEntity.class);
	}

	/**
	 * Gets the subscriber number.
	 *
	 * @return the subscriber number
	 */
	public long getSubscriberNumber() {
		return subscriberNumber;
	}

	/**
	 * Sets the subscriber number.
	 *
	 * @param subscriberNumber
	 *            the new subscriber number
	 */
	public void setSubscriberNumber(long subscriberNumber) {
		this.subscriberNumber = subscriberNumber;
	}

	/**
	 * Gets the register date.
	 *
	 * @return the register date
	 */
	public Date getRegisterDate() {
		return new Date(this.registerDate.getTime());
	}

	/**
	 * Sets the register date.
	 *
	 * @param registerDate
	 *            the new register date
	 */
	public void setRegisterDate(Date registerDate) {
		this.registerDate = new Date(registerDate.getTime());
	}

	/**
	 * Gets the profile type.
	 *
	 * @return the profile type
	 */
	public String getProfileType() {
		return profileType;
	}

	/**
	 * Sets the profile type.
	 *
	 * @param profileType
	 *            the new profile type
	 */
	public void setProfileType(String profileType) {
		this.profileType = profileType;
	}

	/**
	 * Gets the profile.
	 *
	 * @return the profile
	 */
	public String getProfile() {
		return profile;
	}

	/**
	 * Sets the profile.
	 *
	 * @param profile
	 *            the new profile
	 */
	public void setProfile(String profile) {
		this.profile = profile;
	}

	/**
	 * Gets the attribute.
	 *
	 * @return the attribute
	 */
	public String getAttribute() {
		return attribute;
	}

	/**
	 * Sets the attribute.
	 *
	 * @param attribute
	 *            the new attribute
	 */
	public void setAttribute(String attribute) {
		this.attribute = attribute;
	}

	/**
	 * Gets the value.
	 *
	 * @return the value
	 */
	public String getValue() {
		return value;
	}

	/**
	 * Sets the value.
	 *
	 * @param value
	 *            the new value
	 */
	public void setValue(String value) {
		this.value = value;
	}

	/**
	 * Gets the comments.
	 *
	 * @return the comments
	 */
	public String getComments() {
		return comments;
	}

	/**
	 * Sets the comments.
	 *
	 * @param comments
	 *            the new comments
	 */
	public void setComments(String comments) {
		this.comments = comments;
	}

	/**
	 * Gets the transaction id.
	 *
	 * @return the transaction id
	 */
	public String getTransactionId() {
		return transactionId;
	}

	/**
	 * Sets the transaction id.
	 *
	 * @param transactionId
	 *            the new transaction id
	 */
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

}
