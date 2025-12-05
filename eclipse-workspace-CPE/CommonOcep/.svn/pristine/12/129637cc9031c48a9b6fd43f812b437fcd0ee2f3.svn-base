package hn.com.tigo.ne.as400.configuration;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.ne.as400.configuration.QueueConfig;

public class OcepQueueConfig implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
	private List<QueueConfig> queueConfigList;

	public OcepQueueConfig() {
	}
	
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
