package hn.com.tigo.ne.as400.configuration;

import java.util.List;

/**
 * ExclusionEvents.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 
 * @see 
 * @since 10-09-2018 11:21:30 AM 2018
 */
public class ExclusionEvents {

	/** Attribute that determine event. */
	private List<EventsAgent> event;

	/**
	 * Instantiates a new exclusion events.
	 */
	public ExclusionEvents() {

	}

	/**
	 * Gets the event.
	 *
	 * @return the event
	 */
	public List<EventsAgent> getEvent() {
		return event;
	}

	/**
	 * Sets the event.
	 *
	 * @param event the new event
	 */
	public void setEvent(List<EventsAgent> event) {
		this.event = event;
	}

	

}
