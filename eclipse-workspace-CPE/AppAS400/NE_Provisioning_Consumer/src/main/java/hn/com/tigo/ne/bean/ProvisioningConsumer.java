package hn.com.tigo.ne.bean;

import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.common.utils.AdittionalParams;

/**
 * This class makes the consume of the OCEP.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version
 * @see
 * @since 09-07-2018 03:39:16 PM 2018
 */
public class ProvisioningConsumer {

	/** Attribute that determine agentName. */
	private final As400Event event;

	/**
	 * Instantiates a new provisioning consumer.
	 *
	 * @param event
	 *            the event
	 */
	public ProvisioningConsumer(As400Event event) {
		this.event = event;
	}

	/**
	 * Priority.
	 *
	 * @return the string
	 */
	public String getPaso() {

		for (AdittionalParams param : this.event.getAdditionalsParams()) {
			if (param.getAttribute().equals("PASO")) {
				return param.getValue();
			}
		}
		return null;
	}

	/**
	 * Sub event.
	 *
	 * @return the string
	 */
	public String getSubEvent() {

		return this.event.getSubevent();
	}

	/**
	 * Event.
	 *
	 * @return the string
	 */
	public String getEvent() {

		return this.event.getEventType();
	}

	/**
	 * Transaction id.
	 *
	 * @return the string
	 */
	public String getTransactionId() {

		return this.event.getTransactionId();
	}

	/**
	 * Gets the subscriber.
	 *
	 * @return the subscriber
	 */
	public String getSubscriber() {

		return this.event.getSubscriber();
	}
}
