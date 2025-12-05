/**
 * 
 */
package com.millicom.rm.api.dto;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 * @author aportiz@stefanini.com
 *
 */
@XmlRootElement
@XmlType(propOrder = { "taskTypeName", "services" })
public class TaskDurationTimeRequestDTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String taskTypeName;

	private MCServiceList services;

	/**
	 * @return the taskType
	 */
	@XmlElement(required = true)
	public String getTaskTypeName() {
		return taskTypeName;
	}

	/**
	 * @param taskType
	 *            the taskType to set
	 */
	public void setTaskTypeName(String taskTypeName) {
		this.taskTypeName = taskTypeName;
	}

	/**
	 * @return the services
	 */
	public MCServiceList getServices() {
		return services;
	}

	/**
	 * @param services
	 *            the services to set
	 */
	public void setServices(MCServiceList services) {
		this.services = services;
	}
}
