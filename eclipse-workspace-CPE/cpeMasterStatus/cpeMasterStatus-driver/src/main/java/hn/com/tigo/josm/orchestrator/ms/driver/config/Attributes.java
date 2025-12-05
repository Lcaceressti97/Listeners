package hn.com.tigo.josm.orchestrator.ms.driver.config;

import java.io.Serializable;
import java.util.Date;

/**
 * This class is a DTO and has the necessary attributes for the creation of subscriber profiles.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 19/06/2018 04:05:06 PM 2018
 */
public class Attributes implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine name. */
	private String name;

	/** Attribute that determine value. */
	private String value;

	/** Attribute that determine registerDate. */
	private Date registerDate;

	/** Attribute that determine comments. */
	private String comments;

	/** Attribute that determine profileType. */
	private String profileType;

	/** Attribute that determine transactionId. */
	private String transactionId;

	/**
	 * Instantiates a new attributes.
	 */
	public Attributes() {
	}

	/**
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name.
	 *
	 * @param name
	 *            the new name
	 */
	public void setName(String name) {
		this.name = name;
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
