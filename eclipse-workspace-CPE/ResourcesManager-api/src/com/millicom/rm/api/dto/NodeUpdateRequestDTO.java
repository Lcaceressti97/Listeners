/**
 * 
 */
package com.millicom.rm.api.dto;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 * @author aportiz@stefanini.com
 *
 */
@XmlRootElement(name = "updateNode", namespace = "http://rm.ws.node.schema")
@XmlType(propOrder = { "nodeName", "resolutionTime", "operativeState", "cause", "eventResponsible" })
public class NodeUpdateRequestDTO implements Serializable {

	private static final long serialVersionUID = 1L;
	private String nodeName;
	private String resolutionTime;
	private String operativeState;
	private String cause;
	private String eventResponsible;

	/**
	 * @return the nodeName
	 */
	public String getNodeName() {
		return nodeName;
	}

	/**
	 * @param nodeName
	 *            the nodeName to set
	 */
	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	/**
	 * @return the resolutionTime
	 */
	public String getResolutionTime() {
		return resolutionTime;
	}

	/**
	 * @param resolutionTime
	 *            the resolutionTime to set
	 */
	public void setResolutionTime(String resolutionTime) {
		this.resolutionTime = resolutionTime;
	}

	/**
	 * @return the operativeState
	 */
	public String getOperativeState() {
		return operativeState;
	}

	/**
	 * @param operativeState
	 *            the operativeState to set
	 */
	public void setOperativeState(String operativeState) {
		this.operativeState = operativeState;
	}

	/**
	 * @return the cause
	 */
	public String getCause() {
		return cause;
	}

	/**
	 * @param cause
	 *            the cause to set
	 */
	public void setCause(String cause) {
		this.cause = cause;
	}

	/**
	 * @return the eventResponsible
	 */
	public String getEventResponsible() {
		return eventResponsible;
	}

	/**
	 * @param eventResponsible
	 *            the eventResponsible to set
	 */
	public void setEventResponsible(String eventResponsible) {
		this.eventResponsible = eventResponsible;
	}

}
