
package com.huawei.bme.cbsinterface.bcservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.bme.cbsinterface.cbscommon.RequestHeader;


/**
 * <p>Clase Java para anonymous complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RequestHeader" type="{http://www.huawei.com/bme/cbsinterface/cbscommon}RequestHeader"/>
 *         &lt;element name="BatchChangeMemberStatusRequest" type="{http://www.huawei.com/bme/cbsinterface/bcservices}BatchChangeMemberStatusRequest"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "requestHeader",
    "batchChangeMemberStatusRequest"
})
@XmlRootElement(name = "BatchChangeMemberStatusRequestMsg")
public class BatchChangeMemberStatusRequestMsg {

    @XmlElement(name = "RequestHeader", namespace = "", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "BatchChangeMemberStatusRequest", namespace = "", required = true)
    protected BatchChangeMemberStatusRequest batchChangeMemberStatusRequest;

    /**
     * Obtiene el valor de la propiedad requestHeader.
     * 
     * @return
     *     possible object is
     *     {@link RequestHeader }
     *     
     */
    public RequestHeader getRequestHeader() {
        return requestHeader;
    }

    /**
     * Define el valor de la propiedad requestHeader.
     * 
     * @param value
     *     allowed object is
     *     {@link RequestHeader }
     *     
     */
    public void setRequestHeader(RequestHeader value) {
        this.requestHeader = value;
    }

    /**
     * Obtiene el valor de la propiedad batchChangeMemberStatusRequest.
     * 
     * @return
     *     possible object is
     *     {@link BatchChangeMemberStatusRequest }
     *     
     */
    public BatchChangeMemberStatusRequest getBatchChangeMemberStatusRequest() {
        return batchChangeMemberStatusRequest;
    }

    /**
     * Define el valor de la propiedad batchChangeMemberStatusRequest.
     * 
     * @param value
     *     allowed object is
     *     {@link BatchChangeMemberStatusRequest }
     *     
     */
    public void setBatchChangeMemberStatusRequest(BatchChangeMemberStatusRequest value) {
        this.batchChangeMemberStatusRequest = value;
    }

}
