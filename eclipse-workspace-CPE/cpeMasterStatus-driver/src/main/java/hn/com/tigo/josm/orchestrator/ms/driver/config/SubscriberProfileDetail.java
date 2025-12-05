package hn.com.tigo.josm.orchestrator.ms.driver.config;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * SubscriberProfileDetail.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 5/06/2018 03:38:03 PM 2018
 */
public class SubscriberProfileDetail implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine subscriber. */
	private long subscriber;

	/** Attribute that determine profileType. */
	private String profileType;

	/** Attribute that determine profile. */
	private String profile;

	/** Attribute that determine attributes. */
	private List<Attribute> attributes;

	/**
	 * Instantiates a new subscriber profile detail.
	 */
	public SubscriberProfileDetail() {
		this.attributes = new ArrayList<>();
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
	 * Gets the attributes.
	 *
	 * @return the attributes
	 */
	public List<Attribute> getAttributes() {
		return attributes;
	}

	/**
	 * Sets the attributes.
	 *
	 * @param attributes
	 *            the new attributes
	 */
	public void setAttributes(List<Attribute> attributes) {
		this.attributes = attributes;
	}

}
