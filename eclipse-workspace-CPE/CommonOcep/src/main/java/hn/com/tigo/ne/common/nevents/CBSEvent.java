package hn.com.tigo.ne.common.nevents;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.ne.common.utils.AdittionalParams;

/**
 * CBSEvent.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 9/07/2018 02:54:49 PM 2018
 */
public class CBSEvent implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine subscriberNumber. */
	private String subscriberNumber;

	/** Attribute that determine primaryOfferingName. */
	private String primaryOfferingName;

	/** Attribute that determine notificationType. */
	private String notificationType;

	/** Attribute that determine coreBalance. */
	private double coreBalance;

	/** Attribute that determine adittionalParams. */
	private final List<AdittionalParams> adittionalParams;

	/**
	 * Instantiates a new CBS event.
	 */
	public CBSEvent() {
		this.adittionalParams = new ArrayList<>();
	}

	/**
	 * Gets the subscriber number.
	 *
	 * @return the subscriber number
	 */
	public String getSubscriberNumber() {
		return subscriberNumber;
	}

	/**
	 * Sets the subscriber number.
	 *
	 * @param subscriberNumber
	 *            the new subscriber number
	 */
	public void setSubscriberNumber(String subscriberNumber) {
		this.subscriberNumber = subscriberNumber;
	}

	/**
	 * Gets the primary offering name.
	 *
	 * @return the primary offering name
	 */
	public String getPrimaryOfferingName() {
		return primaryOfferingName;
	}

	/**
	 * Sets the primary offering name.
	 *
	 * @param primaryOfferingName
	 *            the new primary offering name
	 */
	public void setPrimaryOfferingName(String primaryOfferingName) {
		this.primaryOfferingName = primaryOfferingName;
	}

	/**
	 * Gets the notification type.
	 *
	 * @return the notification type
	 */
	public String getNotificationType() {
		return notificationType;
	}

	/**
	 * Sets the notification type.
	 *
	 * @param notificationType
	 *            the new notification type
	 */
	public void setNotificationType(String notificationType) {
		this.notificationType = notificationType;
	}

	/**
	 * Gets the core balance.
	 *
	 * @return the core balance
	 */
	public double getCoreBalance() {
		return coreBalance;
	}

	/**
	 * Sets the core balance.
	 *
	 * @param coreBalance
	 *            the new core balance
	 */
	public void setCoreBalance(double coreBalance) {
		this.coreBalance = coreBalance;
	}

	/**
	 * Gets the adittional params.
	 *
	 * @return the adittional params
	 */
	public List<AdittionalParams> getAdittionalParams() {
		return adittionalParams;
	}

}
