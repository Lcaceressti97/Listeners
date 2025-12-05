
package com.huawei.bme.cbsinterface.arservices;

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
 *         &lt;element name="ApplyDisputeRequest" type="{http://www.huawei.com/bme/cbsinterface/arservices}ApplyDisputeRequest"/>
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
    "applyDisputeRequest"
})
@XmlRootElement(name = "ApplyDisputeRequestMsg")
public class ApplyDisputeRequestMsg {

    @XmlElement(name = "RequestHeader", namespace = "", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "ApplyDisputeRequest", namespace = "", required = true)
    protected ApplyDisputeRequest applyDisputeRequest;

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
     * Obtiene el valor de la propiedad applyDisputeRequest.
     * 
     * @return
     *     possible object is
     *     {@link ApplyDisputeRequest }
     *     
     */
    public ApplyDisputeRequest getApplyDisputeRequest() {
        return applyDisputeRequest;
    }

    /**
     * Define el valor de la propiedad applyDisputeRequest.
     * 
     * @param value
     *     allowed object is
     *     {@link ApplyDisputeRequest }
     *     
     */
    public void setApplyDisputeRequest(ApplyDisputeRequest value) {
        this.applyDisputeRequest = value;
    }

}
