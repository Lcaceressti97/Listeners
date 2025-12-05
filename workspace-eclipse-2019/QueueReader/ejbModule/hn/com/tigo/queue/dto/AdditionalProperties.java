package hn.com.tigo.queue.dto;

import java.util.List;

/**
 * AdditionalProperties.
 *
 * @author Yuny Rene Rodriguez Perez {@literal<mailto: yrodriguez@hightech-corp.com />}
 * @version  1.0.0
 * @since 08-26-2022 03:36:45 PM 2022
 */
public class AdditionalProperties {

	/** The queue properties. */
	private List<QueueProperties> queueProperties;

	/**
	 * Sets the queue properties.
	 *
	 * @param queueProperties the new queue properties
	 */
	public void setQueueProperties(List<QueueProperties> queueProperties) {
		this.queueProperties = queueProperties;
	}

	/**
	 * Gets the queue properties.
	 *
	 * @return the queue properties
	 */
	public List<QueueProperties> getQueueProperties() {
		return this.queueProperties;
	}
}
