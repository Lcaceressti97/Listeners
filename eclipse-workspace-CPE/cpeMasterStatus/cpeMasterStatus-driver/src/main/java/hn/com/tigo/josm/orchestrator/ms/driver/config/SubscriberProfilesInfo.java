package hn.com.tigo.josm.orchestrator.ms.driver.config;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * This class has the attributes of subscriber profile information: subscriber, state, type, profiles.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 7/06/2018 04:11:45 PM 2018
 */
public class SubscriberProfilesInfo implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine subscriber. */
	private long subscriber;

	/** Attribute that determine state. */
	private int state;

	/** Attribute that determine type. */
	private String type;

	/** Attribute that determine profiles. */
	private List<String> profiles;

	/**
	 * Instantiates a new subscriber profiles info.
	 */
	public SubscriberProfilesInfo() {
		this.profiles = new ArrayList<>();
	}

	/**
	 * Gets the subscriber.
	 *
	 * @return the subscriber
	 */
	public long getSubscriber() {
		return subscriber;
	}

	/**
	 * Sets the subscriber.
	 *
	 * @param subscriber
	 *            the new subscriber
	 */
	public void setSubscriber(long subscriber) {
		this.subscriber = subscriber;
	}

	/**
	 * Gets the state.
	 *
	 * @return the state
	 */
	public int getState() {
		return state;
	}

	/**
	 * Sets the state.
	 *
	 * @param state
	 *            the new state
	 */
	public void setState(int state) {
		this.state = state;
	}

	/**
	 * Gets the type.
	 *
	 * @return the type
	 */
	public String getType() {
		return type;
	}

	/**
	 * Sets the type.
	 *
	 * @param type
	 *            the new type
	 */
	public void setType(String type) {
		this.type = type;
	}

	/**
	 * Gets the profiles.
	 *
	 * @return the profiles
	 */
	public List<String> getProfiles() {
		return profiles;
	}

	/**
	 * Sets the profiles.
	 *
	 * @param profiles
	 *            the new profiles
	 */
	public void setProfiles(List<String> profiles) {
		this.profiles = profiles;
	}

}
