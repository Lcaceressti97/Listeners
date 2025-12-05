package hn.com.tigo.ne.as400.configuration;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * As400AgentConfiguration.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 22/03/2018 03:30:54 PM 2018
 */
public class As400AgentConfiguration implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine retry. */
	private int retries;

	/** Attribute that determine event. */
	private List<EventAgent> events;

	/**
	 * Instantiates a new as 400 agent configuration.
	 */
	public As400AgentConfiguration() {
	}

	/**
	 * Gets the events.
	 *
	 * @return the events
	 */
	public List<EventAgent> getEvents() {
		if (events == null) {
			events = new ArrayList<>();
		}
		return events;
	}

	/**
	 * Sets the events.
	 *
	 * @param events
	 *            the new events
	 */
	public void setEvents(List<EventAgent> events) {
		this.events = events;
	}

	/**
	 * Gets the retries.
	 *
	 * @return the retries
	 */
	public int getRetries() {
		return retries;
	}

	/**
	 * Sets the retries.
	 *
	 * @param retries
	 *            the new retries
	 */
	public void setRetries(int retries) {
		this.retries = retries;
	}

}
