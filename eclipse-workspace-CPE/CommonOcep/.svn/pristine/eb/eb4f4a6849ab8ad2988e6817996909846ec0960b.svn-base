package hn.com.tigo.ne.as400.configuration;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.ne.common.jms.EventPriority;

/**
 * OcepConfig.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 2/04/2018 11:13:08 AM 2018
 */
public class OcepConfig implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine queueConfigList. */
	private List<QueueConfig> queueConfigList;

	/** Attribute that determine eventPriority. */
	private List<EventPriority> eventPriority;

	/**
	 * Instantiates a new ocep config.
	 */
	public OcepConfig() {
	}

	/**
	 * Gets the event priority.
	 *
	 * @return the event priority
	 */
	public List<EventPriority> getEventPriority() {
		return eventPriority;
	}

	/**
	 * Sets the event priority.
	 *
	 * @param eventPriority
	 *            the new event priority
	 */
	public void setEventPriority(List<EventPriority> eventPriority) {
		this.eventPriority = eventPriority;
	}

	/**
	 * Gets the queue config list.
	 *
	 * @return the queue config list
	 */
	public List<QueueConfig> getQueueConfigList() {
		if (queueConfigList == null) {
			queueConfigList = new ArrayList<>();
		}
		return queueConfigList;
	}

	/**
	 * Sets the queue config list.
	 *
	 * @param queueConfigList
	 *            the new queue config list
	 */
	public void setQueueConfigList(List<QueueConfig> queueConfigList) {
		this.queueConfigList = queueConfigList;
	}

}
