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
@XmlType(propOrder = { "externalRefId", "serviceName", "status", "additionalData" })
public class MCServiceDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String externalRefId;

    private String serviceName;

    private String status;

    private String additionalData;

    public MCServiceDTO() {

    }

    public MCServiceDTO(String externalRefId, String serviceName) {
	this.externalRefId = externalRefId;
	this.serviceName = serviceName;
    }

    /**
     * @return the externalRefId
     */
    @XmlElement(required = true)
    public String getExternalRefId() {
	return externalRefId;
    }

    /**
     * @param externalRefId
     *            the externalRefId to set
     */
    public void setExternalRefId(String externalRefId) {
	this.externalRefId = externalRefId;
    }

    /**
     * @return the serviceName
     */
    public String getServiceName() {
	return serviceName;
    }

    /**
     * @param serviceName
     *            the serviceName to set
     */
    public void setServiceName(String serviceName) {
	this.serviceName = serviceName;
    }

    /**
     * @return the status
     */
    public String getStatus() {
	return status;
    }

    /**
     * @param status
     *            the status to set
     */
    public void setStatus(String status) {
	this.status = status;
    }

    /**
     * @return the additionalData
     */
    public String getAdditionalData() {
	return additionalData;
    }

    /**
     * @param additionalData
     *            the additionalData to set
     */
    public void setAdditionalData(String additionalData) {
	this.additionalData = additionalData;
    }

}
